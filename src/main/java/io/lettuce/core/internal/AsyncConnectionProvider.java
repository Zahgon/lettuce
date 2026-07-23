package io.lettuce.core.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Non-blocking provider for connection objects. This connection provider is typed with a connection type and connection key
 * type.
 * <p>
 * {@link #getConnection(Object)} Connection requests} are synchronized with a shared {@link Sync synchronzer object} per
 * {@code ConnectionKey}. Multiple threads requesting a connection for the same {@code ConnectionKey} share the same
 * synchronizer and are not required to wait until a previous asynchronous connection is established but participate in existing
 * connection initializations. Shared synchronization leads to a fair synchronization amongst multiple threads waiting to obtain
 * a connection.
 *
 * @author Mark Paluch
 * @param <T> connection type.
 * @param <K> connection key type.
 * @param <F> type of the {@link CompletionStage} handle of the connection progress.
 * @since 5.1
 */
public class AsyncConnectionProvider<K, T extends AsyncCloseable, F extends CompletionStage<T>> {

    private final Function<K, F> connectionFactory;

    private final Map<K, Sync<K, T, F>> connections = new ConcurrentHashMap<>();

    private volatile boolean closed;

    /**
     * Create a new {@link AsyncConnectionProvider}.
     *
     * @param connectionFactory must not be {@code null}.
     */
    @SuppressWarnings("unchecked")
    public AsyncConnectionProvider(Function<? extends K, ? extends F> connectionFactory) {
        LettuceAssert.notNull(connectionFactory, "AsyncConnectionProvider must not be null");
        this.connectionFactory = (Function<K, F>) connectionFactory;
    }

    public F getConnection(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtain a connection to a target given the connection {@code key}.
     *
     * @param key the connection {@code key}.
     * @return
     */
    private Sync<K, T, F> getSynchronizer(K key) {
        if (closed) {
            throw new IllegalStateException("ConnectionProvider is already closed");
        }
        Sync<K, T, F> sync = connections.get(key);
        if (sync != null) {
            return sync;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        sync = connections.computeIfAbsent(key, connectionKey -> {
            Sync<K, T, F> createdSync = new Sync<>(key, connectionFactory.apply(key));
            if (closed) {
                createdSync.cancel();
            }
            return createdSync;
        });
        if (atomicBoolean.compareAndSet(false, true)) {
            sync.getConnection().whenComplete((c, t) -> {
                if (t != null) {
                    connections.remove(key);
                }
            });
        }
        return sync;
    }

    public void register(K key, T connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public int getConnectionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public CompletableFuture<Void> close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forEach(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forEach(BiConsumer<? super K, ? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Sync<K, T extends AsyncCloseable, F extends CompletionStage<T>> {

        private static final int PHASE_IN_PROGRESS = 0;

        private static final int PHASE_COMPLETE = 1;

        private static final int PHASE_FAILED = 2;

        private static final int PHASE_CANCELED = 3;

        @SuppressWarnings({ "rawtypes", "unchecked" })
        private static final AtomicIntegerFieldUpdater<Sync> PHASE = AtomicIntegerFieldUpdater.newUpdater(Sync.class, "phase");

        // Updated with AtomicIntegerFieldUpdater
        @SuppressWarnings("unused")
        private volatile int phase = PHASE_IN_PROGRESS;

        private volatile T connection;

        private final K key;

        private final F future;

        @SuppressWarnings("unchecked")
        public Sync(K key, F future) {
            this.key = key;
            this.future = (F) future.whenComplete((connection, throwable) -> {
                if (throwable != null) {
                    if (throwable instanceof CancellationException) {
                        PHASE.compareAndSet(this, PHASE_IN_PROGRESS, PHASE_CANCELED);
                    }
                    PHASE.compareAndSet(this, PHASE_IN_PROGRESS, PHASE_FAILED);
                }
                if (PHASE.compareAndSet(this, PHASE_IN_PROGRESS, PHASE_COMPLETE)) {
                    if (connection != null) {
                        Sync.this.connection = connection;
                    }
                }
            });
        }

        @SuppressWarnings("unchecked")
        public Sync(K key, T value) {
            this.key = key;
            this.connection = value;
            this.future = (F) CompletableFuture.completedFuture(value);
            PHASE.set(this, PHASE_COMPLETE);
        }

        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public F getConnection() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void doWithConnection(Consumer<? super T> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void doWithConnection(BiConsumer<? super K, ? super T> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean isComplete() {
            return PHASE.get(this) == PHASE_COMPLETE;
        }
    }
}
