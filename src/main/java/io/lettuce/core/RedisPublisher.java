/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 *
 * This file contains contributions from third-party contributors
 * licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.lettuce.core;

import java.util.Collection;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.util.context.Context;
import io.lettuce.core.api.StatefulConnection;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.internal.ExceptionFactory;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.output.StreamingOutput;
import io.lettuce.core.protocol.CommandWrapper;
import io.lettuce.core.protocol.DemandAware;
import io.lettuce.core.protocol.RedisCommand;
import io.netty.util.Recycler;
import io.netty.util.concurrent.ImmediateEventExecutor;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Reactive command {@link Publisher} using ReactiveStreams.
 *
 * This publisher handles command execution and response propagation to a {@link Subscriber}. Collections can be dissolved into
 * individual elements instead of emitting collections. This publisher allows multiple subscriptions if it's backed by a
 * {@link Supplier command supplier}.
 * <p>
 * When using streaming outputs ({@link io.lettuce.core.output.CommandOutput} that implement {@link StreamingOutput}) elements
 * are emitted as they are decoded. Otherwise, results are processed at command completion.
 *
 * @author Mark Paluch
 * @author Tihomir Mateev
 * @since 5.0
 */
class RedisPublisher<K, V, T> implements Publisher<T> {

    private static final InternalLogger LOG = InternalLoggerFactory.getInstance(RedisPublisher.class);

    private final boolean traceEnabled = LOG.isTraceEnabled();

    private final Supplier<? extends RedisCommand<K, V, T>> commandSupplier;

    private final AtomicReference<RedisCommand<K, V, T>> ref;

    private final StatefulConnection<K, V> connection;

    private final boolean dissolve;

    private final Executor executor;

    /**
     * Creates a new {@link RedisPublisher} for a static command.
     *
     * @param staticCommand static command, must not be {@code null}.
     * @param connection the connection, must not be {@code null}.
     * @param dissolve dissolve collections into particular elements.
     * @param publishOn executor to use for publishOn signals.
     */
    public RedisPublisher(RedisCommand<K, V, T> staticCommand, StatefulConnection<K, V> connection, boolean dissolve, Executor publishOn) {
        this(() -> staticCommand, connection, dissolve, publishOn);
    }

    /**
     * Creates a new {@link RedisPublisher} for a command supplier.
     *
     * @param commandSupplier command supplier, must not be {@code null}.
     * @param connection the connection, must not be {@code null}.
     * @param dissolve dissolve collections into particular elements.
     * @param publishOn executor to use for publishOn signals.
     */
    public RedisPublisher(Supplier<RedisCommand<K, V, T>> commandSupplier, StatefulConnection<K, V> connection, boolean dissolve, Executor publishOn) {
        LettuceAssert.notNull(commandSupplier, "CommandSupplier must not be null");
        LettuceAssert.notNull(connection, "StatefulConnection must not be null");
        LettuceAssert.notNull(publishOn, "Executor must not be null");
        this.commandSupplier = commandSupplier;
        this.connection = connection;
        this.dissolve = dissolve;
        this.executor = publishOn;
        this.ref = new AtomicReference<>(commandSupplier.get());
    }

    @Override
    public void subscribe(Subscriber<? super T> subscriber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implementation of {@link Subscription}. This subscription can receive demand for data signals with {@link #request(long)}
     * . It maintains a {@link State} to react on pull signals like demand for data or push signals as soon as data is
     * available. Subscription behavior and state transitions are kept inside the {@link State}.
     *
     * @param <T> data element type
     */
    static class RedisSubscription<T> extends StreamingOutput.Subscriber<T> implements Subscription {

        static final InternalLogger LOG = InternalLoggerFactory.getInstance(RedisPublisher.class);

        static final int ST_PROGRESS = 0;

        static final int ST_COMPLETED = 1;

        @SuppressWarnings({ "rawtypes", "unchecked" })
        static final AtomicLongFieldUpdater<RedisSubscription> DEMAND = AtomicLongFieldUpdater.newUpdater(RedisSubscription.class, "demand");

        @SuppressWarnings({ "rawtypes", "unchecked" })
        static final AtomicReferenceFieldUpdater<RedisSubscription, State> STATE = AtomicReferenceFieldUpdater.newUpdater(RedisSubscription.class, State.class, "state");

        @SuppressWarnings({ "rawtypes", "unchecked" })
        static final AtomicReferenceFieldUpdater<RedisSubscription, CommandDispatch> COMMAND_DISPATCH = AtomicReferenceFieldUpdater.newUpdater(RedisSubscription.class, CommandDispatch.class, "commandDispatch");

        private final SubscriptionCommand<?, ?, T> subscriptionCommand;

        private final boolean traceEnabled = LOG.isTraceEnabled();

        final Queue<T> data = Operators.newQueue();

        final StatefulConnection<?, ?> connection;

        final RedisCommand<?, ?, T> command;

        final boolean dissolve;

        private final Executor executor;

        // accessed via AtomicLongFieldUpdater
        @SuppressWarnings("unused")
        volatile long demand;

        @SuppressWarnings("unused")
        volatile State state = State.UNSUBSCRIBED;

        @SuppressWarnings("unused")
        volatile CommandDispatch commandDispatch = CommandDispatch.UNDISPATCHED;

        volatile boolean allDataRead = false;

        volatile RedisSubscriber<? super T> subscriber;

        @SuppressWarnings("unchecked")
        RedisSubscription(StatefulConnection<?, ?> connection, RedisCommand<?, ?, T> command, boolean dissolve, Executor executor) {
            LettuceAssert.notNull(connection, "Connection must not be null");
            LettuceAssert.notNull(command, "RedisCommand must not be null");
            LettuceAssert.notNull(executor, "Executor must not be null");
            this.connection = connection;
            this.command = command;
            this.dissolve = dissolve;
            this.executor = executor;
            if (command.getOutput() instanceof StreamingOutput<?>) {
                StreamingOutput<T> streamingOutput = (StreamingOutput<T>) command.getOutput();
                if (connection instanceof StatefulRedisConnection<?, ?> && ((StatefulRedisConnection) connection).isMulti()) {
                    streamingOutput.setSubscriber(new CompositeSubscriber<>(this, streamingOutput.getSubscriber()));
                } else {
                    streamingOutput.setSubscriber(this);
                }
            }
            this.subscriptionCommand = new SubscriptionCommand<>(command, this, dissolve);
        }

        void subscribe(Subscriber<? super T> subscriber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void request(long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public final void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void onDataAvailable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void onAllDataRead() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        final void onError(Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected T read() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean hasDemand() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private long getDemand() {
            return DEMAND.get(this);
        }

        boolean changeState(State oldState, State newState) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean afterRead() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean complete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void checkCommandDispatch() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings({ "unchecked", "rawtypes" })
        void dispatchCommand() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void checkOnDataAvailable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void potentiallyReadMore() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void readAndPublish() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        RedisPublisher.State state() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a state for command dispatch of the {@link Subscription}. The following figure indicates the two different
     * states that exist, and the relationships between them.
     *
     * <pre>
     *   UNDISPATCHED
     *        |
     *        v
     *   DISPATCHED
     * </pre>
     *
     * Refer to the individual states for more information.
     */
    private enum CommandDispatch {

        /**
         * Initial state. Will respond to {@link #dispatch(RedisSubscription)} by changing the state to {@link #DISPATCHED} and
         * dispatch the command.
         */
        UNDISPATCHED {

            @Override
            void dispatch(RedisSubscription<?> redisSubscription) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        DISPATCHED;

        void dispatch(RedisSubscription<?> redisSubscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a state for the {@link Subscription} to be in. The following figure indicates the four different states that
     * exist, and the relationships between them.
     *
     * <pre>
     *       UNSUBSCRIBED
     *        |
     *        v
     * NO_DEMAND -------------------> DEMAND
     *    |    ^                      ^    |
     *    |    |                      |    |
     *    |    --------- READING <-----    |
     *    |                 |              |
     *    |                 v              |
     *    ------------> COMPLETED <---------
     * </pre>
     *
     * Refer to the individual states for more information.
     */
    enum State {

        /**
         * The initial unsubscribed state. Will respond to {@link #subscribe(RedisSubscription, Subscriber)} by changing state
         * to {@link #NO_DEMAND}.
         */
        UNSUBSCRIBED {

            @SuppressWarnings("unchecked")
            @Override
            void subscribe(RedisSubscription<?> subscription, Subscriber<?> subscriber) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * State that gets entered when there is no demand. Responds to {@link #request(RedisSubscription, long)}
         * (RedisPublisher, long)} by increasing the demand, changing state to {@link #DEMAND} and will check whether there is
         * data available for reading.
         */
        NO_DEMAND {

            @Override
            void request(RedisSubscription<?> subscription, long n) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * State that gets entered when there is demand. Responds to {@link #onDataAvailable(RedisSubscription)} by reading the
         * available data. The state will be changed to {@link #NO_DEMAND} if there is no demand.
         */
        DEMAND {

            @Override
            void onDataAvailable(RedisSubscription<?> subscription) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            void request(RedisSubscription<?> subscription, long n) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            /**
             * @param subscription
             * @return {@code true} if the {@code read()} call was able to perform a read and whether this method should be
             *         called again to emit remaining data.
             */
            private boolean read(RedisSubscription<?> subscription) {
                State state = subscription.state();
                // concurrency/entry guard
                if (state == NO_DEMAND || state == DEMAND) {
                    if (!subscription.changeState(state, READING)) {
                        return false;
                    }
                } else {
                    return false;
                }
                subscription.readAndPublish();
                if (subscription.allDataRead && subscription.data.isEmpty()) {
                    state.onAllDataRead(subscription);
                    return false;
                }
                // concurrency/leave guard
                subscription.afterRead();
                if (subscription.allDataRead || !subscription.data.isEmpty()) {
                    return true;
                }
                return false;
            }
        }
        ,
        READING {

            @Override
            void request(RedisSubscription<?> subscription, long n) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * The terminal completed state. Does not respond to any events.
         */
        COMPLETED {

            @Override
            void request(RedisSubscription<?> subscription, long n) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            void cancel(RedisSubscription<?> subscription) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            void onAllDataRead(RedisSubscription<?> subscription) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            void onError(RedisSubscription<?> subscription, Throwable t) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        void subscribe(RedisSubscription<?> subscription, Subscriber<?> subscriber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void request(RedisSubscription<?> subscription, long n) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void cancel(RedisSubscription<?> subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void readData(RedisSubscription<?> subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onDataAvailable(RedisSubscription<?> subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onAllDataRead(RedisSubscription<?> subscription) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void onError(RedisSubscription<?> subscription, Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Command that emits it data after completion to a {@link RedisSubscription}.
     *
     * @param <K> key type
     * @param <V> value type
     * @param <T> response type
     */
    static class SubscriptionCommand<K, V, T> extends CommandWrapper<K, V, T> implements DemandAware.Sink {

        private final boolean dissolve;

        private final RedisSubscription<T> subscription;

        private volatile DemandAware.Source source;

        public SubscriptionCommand(RedisCommand<K, V, T> command, RedisSubscription<T> subscription, boolean dissolve) {
            super(command);
            this.subscription = subscription;
            this.dissolve = dissolve;
        }

        @Override
        public boolean hasDemand() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings({ "unchecked", "CastCanBeRemovedNarrowingVariableType" })
        protected void doOnComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setSource(DemandAware.Source source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void removeSource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void doOnError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void onError(Throwable throwable) {
            subscription.onError(throwable);
        }
    }

    /**
     * Composite {@link io.lettuce.core.output.StreamingOutput.Subscriber} that can notify multiple nested subscribers.
     *
     * @param <T> element type
     */
    private static class CompositeSubscriber<T> extends StreamingOutput.Subscriber<T> {

        private final StreamingOutput.Subscriber<T> first;

        private final StreamingOutput.Subscriber<T> second;

        public CompositeSubscriber(StreamingOutput.Subscriber<T> first, StreamingOutput.Subscriber<T> second) {
            this.first = first;
            this.second = second;
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(Collection<T> outputTarget, T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Lettuce-specific interface.
     *
     * @param <T>
     */
    interface RedisSubscriber<T> extends CoreSubscriber<T> {

        @SuppressWarnings({ "unchecked", "rawtypes" })
        static <T> RedisSubscriber<T> create(Subscriber<?> delegate, Executor executor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * {@link RedisSubscriber} using immediate signal dispatch by calling directly {@link Subscriber} method.
     *
     * @param <T>
     */
    static class ImmediateSubscriber<T> implements RedisSubscriber<T> {

        private final CoreSubscriber<T> delegate;

        public ImmediateSubscriber(Subscriber<T> delegate) {
            this.delegate = (CoreSubscriber) reactor.core.publisher.Operators.toCoreSubscriber(delegate);
        }

        @Override
        public Context currentContext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onSubscribe(Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * {@link RedisSubscriber} dispatching subscriber signals on a {@link Executor}.
     *
     * @param <T>
     */
    static class PublishOnSubscriber<T> implements RedisSubscriber<T> {

        private final CoreSubscriber<T> delegate;

        private final Executor executor;

        public PublishOnSubscriber(Subscriber<T> delegate, Executor executor) {
            this.delegate = (CoreSubscriber) reactor.core.publisher.Operators.toCoreSubscriber(delegate);
            this.executor = executor;
        }

        @Override
        public Context currentContext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onSubscribe(Subscription s) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onNext(T t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onError(Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * OnNext {@link Runnable}. This listener is pooled and must be {@link #recycle() recycled after usage}.
     */
    static class OnNext implements Runnable {

        private static final Recycler<OnNext> RECYCLER = new Recycler<OnNext>() {

            @Override
            protected OnNext newObject(Handle<OnNext> handle) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };

        private final Recycler.Handle<OnNext> handle;

        private Object signal;

        private Subscriber<Object> subscriber;

        OnNext(Recycler.Handle<OnNext> handle) {
            this.handle = handle;
        }

        static OnNext newInstance(Object signal, Subscriber<?> subscriber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void recycle() {
            this.signal = null;
            this.subscriber = null;
            handle.recycle(this);
        }
    }

    /**
     * OnComplete {@link Runnable}. This listener is pooled and must be {@link #recycle() recycled after usage}.
     */
    static class OnComplete implements Runnable {

        private static final Recycler<OnComplete> RECYCLER = new Recycler<OnComplete>() {

            @Override
            protected OnComplete newObject(Handle<OnComplete> handle) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };

        private final Recycler.Handle<OnComplete> handle;

        private Throwable signal;

        private Subscriber<?> subscriber;

        OnComplete(Recycler.Handle<OnComplete> handle) {
            this.handle = handle;
        }

        static OnComplete newInstance(Throwable signal, Subscriber<?> subscriber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static OnComplete newInstance(Subscriber<?> subscriber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void run() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void recycle() {
            this.signal = null;
            this.subscriber = null;
            handle.recycle(this);
        }
    }
}
