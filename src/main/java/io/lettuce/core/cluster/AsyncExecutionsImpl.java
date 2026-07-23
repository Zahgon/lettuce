package io.lettuce.core.cluster;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collector;
import io.lettuce.core.cluster.api.async.AsyncExecutions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;

/**
 * @author Mark Paluch
 */
class AsyncExecutionsImpl<T> implements AsyncExecutions<T> {

    @SuppressWarnings({ "unchecked", "rawtypes" })
    private static final AtomicReferenceFieldUpdater<AsyncExecutionsImpl<?>, CompletionStage> UPDATER = (AtomicReferenceFieldUpdater) AtomicReferenceFieldUpdater.newUpdater(AsyncExecutionsImpl.class, CompletionStage.class, "publicStage");

    private final Map<RedisClusterNode, CompletableFuture<T>> executions;

    private volatile CompletionStage<List<T>> publicStage;

    @SuppressWarnings("unchecked")
    public AsyncExecutionsImpl(Map<RedisClusterNode, CompletionStage<? extends T>> executions) {
        Map<RedisClusterNode, CompletionStage<? extends T>> map = new HashMap<>(executions);
        this.executions = Collections.unmodifiableMap((Map) map);
    }

    @Override
    public Map<RedisClusterNode, CompletableFuture<T>> asMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<CompletableFuture<T>> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<RedisClusterNode> nodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<T> get(RedisClusterNode redisClusterNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "rawtypes", "unchecked" })
    public CompletableFuture<T>[] futures() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R, A> CompletionStage<R> thenCollect(Collector<? super T, A, R> collector) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    private CompletionStage<List<T>> publicStage() {
        CompletionStage stage = UPDATER.get(this);
        if (stage == null) {
            stage = createPublicStage(this.executions);
            UPDATER.compareAndSet(this, null, stage);
        }
        return stage;
    }

    @SuppressWarnings("rawtypes")
    private CompletableFuture<List<T>> createPublicStage(Map<RedisClusterNode, CompletableFuture<T>> map) {
        return CompletableFuture.allOf(map.values().toArray(new CompletableFuture[0])).thenApply(ignore -> {
            List<T> results = new ArrayList<>(map.size());
            for (CompletionStage<? extends T> value : map.values()) {
                results.add(value.toCompletableFuture().join());
            }
            return results;
        });
    }

    // --------------------------------
    // delegate methods.
    // --------------------------------
    @Override
    public <U> CompletionStage<U> thenApply(Function<? super List<T>, ? extends U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> thenApplyAsync(Function<? super List<T>, ? extends U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> thenApplyAsync(Function<? super List<T>, ? extends U> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> thenAccept(Consumer<? super List<T>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> thenAcceptAsync(Consumer<? super List<T>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> thenAcceptAsync(Consumer<? super List<T>> action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> thenRun(Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> thenRunAsync(Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> thenRunAsync(Runnable action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U, V> CompletionStage<V> thenCombine(CompletionStage<? extends U> other, BiFunction<? super List<T>, ? super U, ? extends V> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U, V> CompletionStage<V> thenCombineAsync(CompletionStage<? extends U> other, BiFunction<? super List<T>, ? super U, ? extends V> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U, V> CompletionStage<V> thenCombineAsync(CompletionStage<? extends U> other, BiFunction<? super List<T>, ? super U, ? extends V> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<Void> thenAcceptBoth(CompletionStage<? extends U> other, BiConsumer<? super List<T>, ? super U> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<Void> thenAcceptBothAsync(CompletionStage<? extends U> other, BiConsumer<? super List<T>, ? super U> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<Void> thenAcceptBothAsync(CompletionStage<? extends U> other, BiConsumer<? super List<T>, ? super U> action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> runAfterBoth(CompletionStage<?> other, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> runAfterBothAsync(CompletionStage<?> other, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> runAfterBothAsync(CompletionStage<?> other, Runnable action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> applyToEither(CompletionStage<? extends List<T>> other, Function<? super List<T>, U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> applyToEitherAsync(CompletionStage<? extends List<T>> other, Function<? super List<T>, U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> applyToEitherAsync(CompletionStage<? extends List<T>> other, Function<? super List<T>, U> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> acceptEither(CompletionStage<? extends List<T>> other, Consumer<? super List<T>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> acceptEitherAsync(CompletionStage<? extends List<T>> other, Consumer<? super List<T>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> acceptEitherAsync(CompletionStage<? extends List<T>> other, Consumer<? super List<T>> action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> runAfterEither(CompletionStage<?> other, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> runAfterEitherAsync(CompletionStage<?> other, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<Void> runAfterEitherAsync(CompletionStage<?> other, Runnable action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> thenCompose(Function<? super List<T>, ? extends CompletionStage<U>> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> thenComposeAsync(Function<? super List<T>, ? extends CompletionStage<U>> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> thenComposeAsync(Function<? super List<T>, ? extends CompletionStage<U>> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<List<T>> exceptionally(Function<Throwable, ? extends List<T>> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<List<T>> whenComplete(BiConsumer<? super List<T>, ? super Throwable> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<List<T>> whenCompleteAsync(BiConsumer<? super List<T>, ? super Throwable> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletionStage<List<T>> whenCompleteAsync(BiConsumer<? super List<T>, ? super Throwable> action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> handle(BiFunction<? super List<T>, Throwable, ? extends U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> handleAsync(BiFunction<? super List<T>, Throwable, ? extends U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> CompletionStage<U> handleAsync(BiFunction<? super List<T>, Throwable, ? extends U> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<List<T>> toCompletableFuture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
