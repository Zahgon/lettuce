package io.lettuce.core.support;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.internal.Futures;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Bounded asynchronous object pool. This object pool allows pre-warming with {@link BoundedPoolConfig#getMinIdle() idle}
 * objects upon construction. The pool is stateful and requires {@link #closeAsync() cleanup} once it's no longer in use.
 * <p>
 * Object pool bounds are maintained on a best-effort basis as bounds are maintained upon object request whereas the actual
 * object creation might finish at a later time. You might see temporarily slight differences in object usage vs. pool count due
 * to asynchronous processing vs. protecting the pool from exceed its bounds.
 *
 * @author Mark Paluch
 * @since 5.1
 * @see BoundedPoolConfig
 * @see AsyncObjectFactory
 */
public class BoundedAsyncPool<T> extends BasePool implements AsyncPool<T> {

    private static final CompletableFuture<Void> COMPLETED = CompletableFuture.completedFuture(null);

    private static final IllegalStateException POOL_SHUTDOWN = unknownStackTrace(new IllegalStateException("AsyncPool is closed"), BoundedAsyncPool.class, "acquire()");

    private static final NoSuchElementException POOL_EXHAUSTED = unknownStackTrace(new NoSuchElementException("Pool exhausted"), BoundedAsyncPool.class, "acquire()");

    private static final IllegalStateException NOT_PART_OF_POOL = unknownStackTrace(new IllegalStateException("Returned object not currently part of this pool"), BoundedAsyncPool.class, "release()");

    public static final CompletableFuture<Object> COMPLETED_FUTURE = CompletableFuture.completedFuture(null);

    private final int maxTotal;

    private final int maxIdle;

    private final int minIdle;

    private final AsyncObjectFactory<T> factory;

    private final Queue<T> cache;

    private final Queue<T> all;

    private final AtomicInteger objectCount = new AtomicInteger();

    private final AtomicInteger objectsInCreationCount = new AtomicInteger();

    private final AtomicInteger idleCount = new AtomicInteger();

    private final CompletableFuture<Void> closeFuture = new CompletableFuture<>();

    private volatile State state = State.ACTIVE;

    /**
     * Create a new {@link BoundedAsyncPool} given {@link BasePoolConfig} and {@link AsyncObjectFactory}. The factory creates
     * idle objects upon construction and requires {@link #closeAsync() termination} once it's no longer in use.
     * <p>
     * Please note that pre-initialization cannot be awaited when using this constructor. Please use
     * {@link #create(AsyncObjectFactory, BoundedPoolConfig)} instead.
     *
     * @param factory must not be {@code null}.
     * @param poolConfig must not be {@code null}.
     */
    public BoundedAsyncPool(AsyncObjectFactory<T> factory, BoundedPoolConfig poolConfig) {
        this(factory, poolConfig, true);
    }

    /**
     * Create a new {@link BoundedAsyncPool} given {@link BasePoolConfig} and {@link AsyncObjectFactory}.
     *
     * @param factory must not be {@code null}.
     * @param poolConfig must not be {@code null}.
     * @param createIdle whether to pre-initialize the pool.
     * @since 5.3.2
     */
    BoundedAsyncPool(AsyncObjectFactory<T> factory, BoundedPoolConfig poolConfig, boolean createIdle) {
        super(poolConfig);
        LettuceAssert.notNull(factory, "AsyncObjectFactory must not be null");
        this.maxTotal = poolConfig.getMaxTotal();
        this.maxIdle = poolConfig.getMaxIdle();
        this.minIdle = poolConfig.getMinIdle();
        this.factory = factory;
        this.cache = new ConcurrentLinkedQueue<>();
        this.all = new ConcurrentLinkedQueue<>();
        if (createIdle) {
            createIdle();
        }
    }

    public static <T> CompletionStage<BoundedAsyncPool<T>> create(AsyncObjectFactory<T> factory, BoundedPoolConfig poolConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("rawtypes")
    CompletableFuture<Void> createIdle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long getAvailableCapacity() {
        return getActualMaxTotal() - (getCreationInProgress() + getObjectCount());
    }

    @Override
    public CompletableFuture<T> acquire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void acquire0(T object, CompletableFuture<T> res) {
        if (object != null) {
            idleCount.decrementAndGet();
            if (isTestOnAcquire()) {
                factory.validate(object).whenComplete((state, throwable) -> {
                    if (!isPoolActive()) {
                        res.completeExceptionally(POOL_SHUTDOWN);
                        return;
                    }
                    if (state != null && state) {
                        completeAcquire(res, object);
                        return;
                    }
                    destroy0(object).whenComplete((aVoid, th) -> makeObject0(res));
                });
                return;
            }
            if (isPoolActive()) {
                completeAcquire(res, object);
            } else {
                res.completeExceptionally(POOL_SHUTDOWN);
            }
            createIdle();
            return;
        }
        long objects = (long) (getObjectCount() + getCreationInProgress());
        if ((long) getActualMaxTotal() >= (objects + 1)) {
            makeObject0(res);
            return;
        }
        res.completeExceptionally(POOL_EXHAUSTED);
    }

    private void makeObject0(CompletableFuture<T> res) {
        long total = getObjectCount();
        long creations = objectsInCreationCount.incrementAndGet();
        if (((long) getActualMaxTotal()) < total + creations) {
            res.completeExceptionally(POOL_EXHAUSTED);
            objectsInCreationCount.decrementAndGet();
            return;
        }
        factory.create().whenComplete((o, t) -> {
            if (t != null) {
                objectsInCreationCount.decrementAndGet();
                res.completeExceptionally(new IllegalStateException("Cannot allocate object", t));
                return;
            }
            if (isTestOnCreate()) {
                factory.validate(o).whenComplete((state, throwable) -> {
                    try {
                        if (isPoolActive() && state != null && state) {
                            objectCount.incrementAndGet();
                            all.add(o);
                            completeAcquire(res, o);
                            return;
                        }
                        if (!isPoolActive()) {
                            rejectPoolClosed(res, o);
                            return;
                        }
                        factory.destroy(o).whenComplete((v, th) -> res.completeExceptionally(new IllegalStateException("Cannot allocate object: Validation failed", throwable)));
                    } catch (Exception e) {
                        factory.destroy(o).whenComplete((v, th) -> res.completeExceptionally(new IllegalStateException("Cannot allocate object: Validation failed", throwable)));
                    } finally {
                        objectsInCreationCount.decrementAndGet();
                    }
                });
                return;
            }
            try {
                if (isPoolActive()) {
                    objectCount.incrementAndGet();
                    all.add(o);
                    completeAcquire(res, o);
                } else {
                    rejectPoolClosed(res, o);
                }
            } catch (Exception e) {
                objectCount.decrementAndGet();
                all.remove(o);
                factory.destroy(o).whenComplete((v, th) -> res.completeExceptionally(e));
            } finally {
                objectsInCreationCount.decrementAndGet();
            }
        });
    }

    private void completeAcquire(CompletableFuture<T> res, T o) {
        if (res.isCancelled()) {
            return0(o);
        } else {
            res.complete(o);
        }
    }

    private void rejectPoolClosed(CompletableFuture<T> res, T o) {
        factory.destroy(o);
        res.completeExceptionally(POOL_SHUTDOWN);
    }

    @Override
    public CompletableFuture<Void> release(T object) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CompletableFuture<Void> return0(T object) {
        int idleCount = this.idleCount.incrementAndGet();
        if (idleCount > getActualMaxIdle()) {
            this.idleCount.decrementAndGet();
            return destroy0(object);
        }
        cache.add(object);
        return COMPLETED;
    }

    private CompletableFuture<Void> destroy0(T object) {
        objectCount.decrementAndGet();
        all.remove(object);
        return factory.destroy(object);
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> clearAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> closeAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getActualMaxTotal() {
        return maxOrActual(maxTotal);
    }

    public int getMaxIdle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getActualMaxIdle() {
        return maxOrActual(maxIdle);
    }

    public int getMinIdle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIdle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getObjectCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getCreationInProgress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isPoolActive() {
        return this.state == State.ACTIVE;
    }

    private static int maxOrActual(int count) {
        return count > -1 ? count : Integer.MAX_VALUE;
    }

    enum State {

        ACTIVE, TERMINATING, TERMINATED
    }
}
