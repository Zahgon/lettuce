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
package io.lettuce.core.protocol;

import static io.lettuce.core.protocol.CommandHandler.*;
import static io.lettuce.core.protocol.MaintenanceAwareConnectionWatchdog.REBIND_ATTRIBUTE;
import java.io.IOException;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.ConnectionEvents;
import io.lettuce.core.RedisChannelWriter;
import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.RedisException;
import io.lettuce.core.api.push.PushListener;
import io.lettuce.core.internal.Futures;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceFactories;
import io.lettuce.core.resource.ClientResources;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.handler.codec.EncoderException;
import io.netty.util.Recycler;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.logging.InternalLogLevel;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Default {@link Endpoint} implementation.
 *
 * @author Mark Paluch
 */
public class DefaultEndpoint implements RedisChannelWriter, Endpoint, PushHandler {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultEndpoint.class);

    private static final AtomicLong ENDPOINT_COUNTER = new AtomicLong();

    private static final AtomicIntegerFieldUpdater<DefaultEndpoint> QUEUE_SIZE = AtomicIntegerFieldUpdater.newUpdater(DefaultEndpoint.class, "queueSize");

    private static final AtomicIntegerFieldUpdater<DefaultEndpoint> STATUS = AtomicIntegerFieldUpdater.newUpdater(DefaultEndpoint.class, "status");

    private static final int ST_OPEN = 0;

    private static final int ST_CLOSED = 1;

    protected volatile Channel channel;

    private final Reliability reliability;

    private final Predicate<RedisCommand<?, ?, ?>> replayFilter;

    private final ClientOptions clientOptions;

    private final ClientResources clientResources;

    private final Queue<RedisCommand<?, ?, ?>> disconnectedBuffer;

    private final Queue<RedisCommand<?, ?, ?>> commandBuffer;

    private final boolean boundedQueues;

    private final boolean rejectCommandsWhileDisconnected;

    private final long endpointId = ENDPOINT_COUNTER.incrementAndGet();

    private final List<PushListener> pushListeners = new CopyOnWriteArrayList<>();

    private final SharedLock sharedLock = new SharedLock();

    private final boolean debugEnabled = logger.isDebugEnabled();

    private final CompletableFuture<Void> closeFuture = new CompletableFuture<>();

    private String logPrefix;

    private boolean autoFlushCommands = true;

    private boolean inActivation = false;

    private ConnectionWatchdog connectionWatchdog;

    private ConnectionFacade connectionFacade;

    private volatile Throwable connectionError;

    // access via QUEUE_SIZE
    @SuppressWarnings("unused")
    private volatile int queueSize = 0;

    // access via STATUS
    @SuppressWarnings("unused")
    private volatile int status = ST_OPEN;

    private final String cachedEndpointId;

    /**
     * Create a new {@link DefaultEndpoint}.
     *
     * @param clientOptions client options for this connection, must not be {@code null}.
     * @param clientResources client resources for this connection, must not be {@code null}.
     */
    public DefaultEndpoint(ClientOptions clientOptions, ClientResources clientResources) {
        LettuceAssert.notNull(clientOptions, "ClientOptions must not be null");
        LettuceAssert.notNull(clientOptions, "ClientResources must not be null");
        this.clientOptions = clientOptions;
        this.clientResources = clientResources;
        this.reliability = clientOptions.isAutoReconnect() ? Reliability.AT_LEAST_ONCE : Reliability.AT_MOST_ONCE;
        this.replayFilter = clientOptions.getReplayFilter();
        this.disconnectedBuffer = LettuceFactories.newConcurrentQueue(clientOptions.getRequestQueueSize());
        this.commandBuffer = LettuceFactories.newConcurrentQueue(clientOptions.getRequestQueueSize());
        this.boundedQueues = clientOptions.getRequestQueueSize() != Integer.MAX_VALUE;
        this.rejectCommandsWhileDisconnected = isRejectCommand(clientOptions);
        this.cachedEndpointId = "0x" + Long.toHexString(endpointId);
    }

    @Override
    public void setConnectionFacade(ConnectionFacade connectionFacade) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClientResources getClientResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAutoFlushCommands(boolean autoFlush) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(PushListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(PushListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PushListener> getPushListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V, T> RedisCommand<K, V, T> write(RedisCommand<K, V, T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <K, V> Collection<RedisCommand<K, V, ?>> write(Collection<? extends RedisCommand<K, V, ?>> commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <K, V, T> RedisCommand<K, V, T> processActivationCommand(RedisCommand<K, V, T> command) {
        if (!ActivationCommand.isActivationCommand(command)) {
            return new ActivationCommand<>(command);
        }
        return command;
    }

    private <K, V> Collection<RedisCommand<K, V, ?>> processActivationCommands(Collection<? extends RedisCommand<K, V, ?>> commands) {
        Collection<RedisCommand<K, V, ?>> commandsToReturn = new ArrayList<>(commands.size());
        for (RedisCommand<K, V, ?> command : commands) {
            if (!ActivationCommand.isActivationCommand(command)) {
                command = new ActivationCommand<>(command);
            }
            commandsToReturn.add(command);
        }
        return commandsToReturn;
    }

    private RedisException validateWrite(int commands) {
        if (isClosed()) {
            return new RedisException("Connection is closed");
        }
        final boolean connected = isConnected(this.channel);
        if (usesBoundedQueues()) {
            if (QUEUE_SIZE.get(this) + commands > clientOptions.getRequestQueueSize()) {
                return new RedisException("Request queue size exceeded: " + clientOptions.getRequestQueueSize() + ". Commands are not accepted until the queue size drops.");
            }
            if (!connected && disconnectedBuffer.size() + commands > clientOptions.getRequestQueueSize()) {
                return new RedisException("Request queue size exceeded: " + clientOptions.getRequestQueueSize() + ". Commands are not accepted until the queue size drops.");
            }
            if (connected && commandBuffer.size() + commands > clientOptions.getRequestQueueSize()) {
                return new RedisException("Command buffer size exceeded: " + clientOptions.getRequestQueueSize() + ". Commands are not accepted until the queue size drops.");
            }
        }
        if (!connected && rejectCommandsWhileDisconnected) {
            return new RedisException("Currently not connected. Commands are rejected.");
        }
        return null;
    }

    private boolean usesBoundedQueues() {
        return boundedQueues;
    }

    private void writeToBuffer(Iterable<? extends RedisCommand<?, ?, ?>> commands) {
        for (RedisCommand<?, ?, ?> command : commands) {
            writeToBuffer(command);
        }
    }

    private void writeToDisconnectedBuffer(Collection<? extends RedisCommand<?, ?, ?>> commands) {
        for (RedisCommand<?, ?, ?> command : commands) {
            writeToDisconnectedBuffer(command);
        }
    }

    private void writeToDisconnectedBuffer(RedisCommand<?, ?, ?> command) {
        if (connectionError != null) {
            if (debugEnabled) {
                logger.debug("{} writeToDisconnectedBuffer() Completing command {} due to connection error", logPrefix(), command);
            }
            command.completeExceptionally(connectionError);
            return;
        }
        if (replayFilter.test(command)) {
            if (debugEnabled) {
                logger.debug("{} writeToDisconnectedBuffer() Filtering out command {}", logPrefix(), command);
            }
            return;
        }
        if (debugEnabled) {
            logger.debug("{} writeToDisconnectedBuffer() buffering (disconnected) command {}", logPrefix(), command);
        }
        disconnectedBuffer.add(command);
    }

    protected <C extends RedisCommand<?, ?, T>, T> void writeToBuffer(C command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeToChannelAndFlush(Channel channel, RedisCommand<?, ?, ?> command) {
        QUEUE_SIZE.incrementAndGet(this);
        ChannelFuture channelFuture = channelWriteAndFlush(channel, command);
        if (reliability == Reliability.AT_MOST_ONCE) {
            // cancel on exceptions and remove from queue, because there is no housekeeping
            channelFuture.addListener(AtMostOnceWriteListener.newInstance(this, command));
        }
        if (reliability == Reliability.AT_LEAST_ONCE) {
            // commands are ok to stay within the queue, reconnect will retrigger them
            channelFuture.addListener(RetryListener.newInstance(this, command));
        }
    }

    private void writeToChannelAndFlush(Channel channel, Collection<? extends RedisCommand<?, ?, ?>> commands) {
        QUEUE_SIZE.addAndGet(this, commands.size());
        if (reliability == Reliability.AT_MOST_ONCE) {
            // cancel on exceptions and remove from queue, because there is no housekeeping
            for (RedisCommand<?, ?, ?> command : commands) {
                channelWrite(channel, command).addListener(AtMostOnceWriteListener.newInstance(this, command));
            }
        }
        if (reliability == Reliability.AT_LEAST_ONCE) {
            // commands are ok to stay within the queue, reconnect will retrigger them
            for (RedisCommand<?, ?, ?> command : commands) {
                channelWrite(channel, command).addListener(RetryListener.newInstance(this, command));
            }
        }
        channelFlush(channel);
    }

    private void channelFlush(Channel channel) {
        if (debugEnabled) {
            logger.debug("{} write() channelFlush", logPrefix());
        }
        channel.flush();
    }

    private ChannelFuture channelWrite(Channel channel, RedisCommand<?, ?, ?> command) {
        if (debugEnabled) {
            logger.debug("{} write() channelWrite command {}", logPrefix(), command);
        }
        return channel.write(command);
    }

    private ChannelFuture channelWriteAndFlush(Channel channel, RedisCommand<?, ?, ?> command) {
        if (debugEnabled) {
            logger.debug("{} write() writeAndFlush command {}", logPrefix(), command);
        }
        return channel.writeAndFlush(command);
    }

    @Override
    public void notifyChannelActive(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyChannelInactive(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyException(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerConnectionWatchdog(ConnectionWatchdog connectionWatchdog) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public void flushCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void flushCommands(Channel channel, Queue<RedisCommand<?, ?, ?>> queue) {
        if (debugEnabled) {
            logger.debug("{} flushCommands()", logPrefix());
        }
        if (isConnected(channel)) {
            List<RedisCommand<?, ?, ?>> commands = sharedLock.doExclusive(() -> {
                if (queue.isEmpty()) {
                    return Collections.emptyList();
                }
                return drainCommands(queue);
            });
            if (debugEnabled) {
                logger.debug("{} flushCommands() Flushing {} commands", logPrefix(), commands.size());
            }
            if (!commands.isEmpty()) {
                writeToChannelAndFlush(channel, commands);
            }
        }
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> closeAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void disconnect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Channel getOpenChannel() {
        Channel channel = this.channel;
        if (channel != null) /* && channel.isOpen() is this deliberately omitted? */
        {
            return channel;
        }
        return null;
    }

    public void initialState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyDrainQueuedCommands(HasQueuedCommands queuedCommands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> T doExclusive(Supplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<RedisCommand<?, ?, ?>> drainCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Drain commands from a queue and return only active commands.
     *
     * @param source the source queue.
     * @return List of commands.
     */
    private static List<RedisCommand<?, ?, ?>> drainCommands(Queue<? extends RedisCommand<?, ?, ?>> source) {
        List<RedisCommand<?, ?, ?>> target = new ArrayList<>(source.size());
        RedisCommand<?, ?, ?> cmd;
        while ((cmd = source.poll()) != null) {
            if (!cmd.isDone() && !ActivationCommand.isActivationCommand(cmd)) {
                target.add(cmd);
            }
        }
        drainCommands(source, target);
        return target;
    }

    /**
     * Drain commands from a queue and return only active commands.
     *
     * @param source the source queue.
     */
    private static void drainCommands(Queue<? extends RedisCommand<?, ?, ?>> source, Collection<RedisCommand<?, ?, ?>> target) {
        RedisCommand<?, ?, ?> cmd;
        while ((cmd = source.poll()) != null) {
            if (!cmd.isDone() && !ActivationCommand.isActivationCommand(cmd)) {
                target.add(cmd);
            }
        }
    }

    private void cancelBufferedCommands(String message) {
        cancelCommands(message, doExclusive(this::drainCommands), RedisCommand::cancel);
    }

    private void cancelCommands(String message, Iterable<? extends RedisCommand<?, ?, ?>> toCancel, Consumer<RedisCommand<?, ?, ?>> commandConsumer) {
        for (RedisCommand<?, ?, ?> cmd : toCancel) {
            if (cmd.getOutput() != null) {
                cmd.getOutput().setError(message);
            }
            commandConsumer.accept(cmd);
        }
    }

    private boolean isConnected(Channel channel) {
        if (channel == null || !channel.isActive()) {
            return false;
        }
        if (channel.hasAttr(REBIND_ATTRIBUTE)) {
            return channel.attr(REBIND_ATTRIBUTE).get() != RebindState.STARTED;
        }
        return true;
    }

    protected String logPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ProtocolVersion getProtocolVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isRejectCommand(ClientOptions clientOptions) {
        switch(clientOptions.getDisconnectedBehavior()) {
            case REJECT_COMMANDS:
                return true;
            case ACCEPT_COMMANDS:
                return false;
            default:
            case DEFAULT:
                if (!clientOptions.isAutoReconnect()) {
                    return true;
                }
                return false;
        }
    }

    static class ListenerSupport {

        Collection<? extends RedisCommand<?, ?, ?>> sentCommands;

        RedisCommand<?, ?, ?> sentCommand;

        DefaultEndpoint endpoint;

        void dequeue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void complete(Throwable t) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class AtMostOnceWriteListener extends ListenerSupport implements ChannelFutureListener {

        private static final Recycler<AtMostOnceWriteListener> RECYCLER = new Recycler<AtMostOnceWriteListener>() {

            @Override
            protected AtMostOnceWriteListener newObject(Handle<AtMostOnceWriteListener> handle) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };

        private final Recycler.Handle<AtMostOnceWriteListener> handle;

        AtMostOnceWriteListener(Recycler.Handle<AtMostOnceWriteListener> handle) {
            this.handle = handle;
        }

        static AtMostOnceWriteListener newInstance(DefaultEndpoint endpoint, RedisCommand<?, ?, ?> command) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static AtMostOnceWriteListener newInstance(DefaultEndpoint endpoint, Collection<? extends RedisCommand<?, ?, ?>> commands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void operationComplete(ChannelFuture future) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void recycle() {
            this.endpoint = null;
            this.sentCommand = null;
            this.sentCommands = null;
            handle.recycle(this);
        }
    }

    /**
     * A generic future listener which retries unsuccessful writes.
     */
    static class RetryListener extends ListenerSupport implements GenericFutureListener<Future<Void>> {

        private static final Recycler<RetryListener> RECYCLER = new Recycler<RetryListener>() {

            @Override
            protected RetryListener newObject(Handle<RetryListener> handle) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };

        private final Recycler.Handle<RetryListener> handle;

        RetryListener(Recycler.Handle<RetryListener> handle) {
            this.handle = handle;
        }

        static RetryListener newInstance(DefaultEndpoint endpoint, RedisCommand<?, ?, ?> command) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static RetryListener newInstance(DefaultEndpoint endpoint, Collection<? extends RedisCommand<?, ?, ?>> commands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        public void operationComplete(Future<Void> future) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void doComplete(Future<Void> future) {
            Throwable cause = future.cause();
            boolean success = future.isSuccess();
            dequeue();
            if (success) {
                return;
            }
            if (cause instanceof EncoderException || cause instanceof Error || cause.getCause() instanceof Error) {
                complete(cause);
                return;
            }
            Channel channel = endpoint.channel;
            // Capture values before recycler clears these.
            RedisCommand<?, ?, ?> sentCommand = this.sentCommand;
            Collection<? extends RedisCommand<?, ?, ?>> sentCommands = this.sentCommands;
            potentiallyRequeueCommands(channel, sentCommand, sentCommands);
            if (!(cause instanceof ClosedChannelException)) {
                String message = "Unexpected exception during request: {}";
                InternalLogLevel logLevel = InternalLogLevel.WARN;
                if (cause instanceof IOException && SUPPRESS_IO_EXCEPTION_MESSAGES.contains(cause.getMessage())) {
                    logLevel = InternalLogLevel.DEBUG;
                }
                logger.log(logLevel, message, cause.toString(), cause);
            }
        }

        /**
         * Requeue command/commands
         *
         * @param channel
         * @param sentCommand
         * @param sentCommands
         */
        private void potentiallyRequeueCommands(Channel channel, RedisCommand<?, ?, ?> sentCommand, Collection<? extends RedisCommand<?, ?, ?>> sentCommands) {
            // do not requeue commands that are done
            if (sentCommand != null && sentCommand.isDone()) {
                return;
            }
            // do not requeue commands that are to be filtered out
            if (this.endpoint.replayFilter.test(sentCommand)) {
                return;
            }
            if (sentCommands != null && sentCommands.stream().allMatch(RedisCommand::isDone)) {
                return;
            }
            if (channel != null) {
                DefaultEndpoint endpoint = this.endpoint;
                channel.eventLoop().submit(() -> {
                    requeueCommands(sentCommand, sentCommands, endpoint);
                });
            } else {
                requeueCommands(sentCommand, sentCommands, endpoint);
            }
        }

        @SuppressWarnings({ "unchecked", "rawtypes" })
        private void requeueCommands(RedisCommand<?, ?, ?> sentCommand, Collection<? extends RedisCommand<?, ?, ?>> sentCommands, DefaultEndpoint endpoint) {
            if (sentCommand != null) {
                try {
                    endpoint.write(sentCommand);
                } catch (Exception e) {
                    sentCommand.completeExceptionally(e);
                }
            } else {
                try {
                    endpoint.write((Collection) sentCommands);
                } catch (Exception e) {
                    for (RedisCommand<?, ?, ?> command : sentCommands) {
                        command.completeExceptionally(e);
                    }
                }
            }
        }

        private void recycle() {
            this.endpoint = null;
            this.sentCommand = null;
            this.sentCommands = null;
            handle.recycle(this);
        }
    }

    private enum Reliability {

        AT_MOST_ONCE, AT_LEAST_ONCE
    }

    static class Lazy<T> implements Supplier<T> {

        private static final Lazy<?> EMPTY = new Lazy<>(() -> null, null, true);

        static final String UNRESOLVED = "[Unresolved]";

        private final Supplier<? extends T> supplier;

        private T value;

        private volatile boolean resolved;

        /**
         * Creates a new {@link Lazy} instance for the given supplier.
         *
         * @param supplier
         */
        private Lazy(Supplier<? extends T> supplier) {
            this(supplier, null, false);
        }

        /**
         * Creates a new {@link Lazy} for the given {@link Supplier}, value and whether it has been resolved or not.
         *
         * @param supplier must not be {@literal null}.
         * @param value can be {@literal null}.
         * @param resolved whether the value handed into the constructor represents a resolved value.
         */
        private Lazy(Supplier<? extends T> supplier, T value, boolean resolved) {
            this.supplier = supplier;
            this.value = value;
            this.resolved = resolved;
        }

        public static <T> Lazy<T> of(Supplier<? extends T> supplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        public static <T> Lazy<T> empty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T getNullable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
