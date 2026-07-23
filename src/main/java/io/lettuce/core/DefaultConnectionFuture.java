package io.lettuce.core;

import java.net.SocketAddress;
import java.util.concurrent.*;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Default {@link CompletableFuture} implementation. Delegates calls to the decorated {@link CompletableFuture} and provides a
 * {@link SocketAddress}.
 *
 * @since 4.4
 */
class DefaultConnectionFuture<T> extends CompletableFuture<T> implements ConnectionFuture<T> {

    private final CompletableFuture<SocketAddress> remoteAddress;

    private final CompletableFuture<T> delegate;

    public DefaultConnectionFuture(SocketAddress remoteAddress, CompletableFuture<T> delegate) {
        this.remoteAddress = CompletableFuture.completedFuture(remoteAddress);
        this.delegate = delegate;
    }

    public DefaultConnectionFuture(CompletableFuture<SocketAddress> remoteAddress, CompletableFuture<T> delegate) {
        this.remoteAddress = remoteAddress;
        this.delegate = delegate;
    }

    public SocketAddress getRemoteAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <U> DefaultConnectionFuture<U> adopt(CompletableFuture<U> newFuture) {
        return new DefaultConnectionFuture<>(remoteAddress, newFuture);
    }

    @Override
    public boolean isDone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get(long timeout, TimeUnit unit) throws InterruptedException, ExecutionException, TimeoutException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T join() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T getNow(T valueIfAbsent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean complete(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean completeExceptionally(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> thenApply(Function<? super T, ? extends U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> thenApplyAsync(Function<? super T, ? extends U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> thenApplyAsync(Function<? super T, ? extends U> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> thenAccept(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> thenAcceptAsync(Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> thenAcceptAsync(Consumer<? super T> action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> thenRun(Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> thenRunAsync(Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> thenRunAsync(Runnable action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U, V> DefaultConnectionFuture<V> thenCombine(CompletionStage<? extends U> other, BiFunction<? super T, ? super U, ? extends V> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U, V> DefaultConnectionFuture<V> thenCombineAsync(CompletionStage<? extends U> other, BiFunction<? super T, ? super U, ? extends V> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U, V> DefaultConnectionFuture<V> thenCombineAsync(CompletionStage<? extends U> other, BiFunction<? super T, ? super U, ? extends V> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<Void> thenAcceptBoth(CompletionStage<? extends U> other, BiConsumer<? super T, ? super U> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<Void> thenAcceptBothAsync(CompletionStage<? extends U> other, BiConsumer<? super T, ? super U> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<Void> thenAcceptBothAsync(CompletionStage<? extends U> other, BiConsumer<? super T, ? super U> action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> runAfterBoth(CompletionStage<?> other, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> runAfterBothAsync(CompletionStage<?> other, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> runAfterBothAsync(CompletionStage<?> other, Runnable action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> applyToEither(CompletionStage<? extends T> other, Function<? super T, U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> applyToEitherAsync(CompletionStage<? extends T> other, Function<? super T, U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> applyToEitherAsync(CompletionStage<? extends T> other, Function<? super T, U> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> acceptEither(CompletionStage<? extends T> other, Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> acceptEitherAsync(CompletionStage<? extends T> other, Consumer<? super T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> acceptEitherAsync(CompletionStage<? extends T> other, Consumer<? super T> action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> runAfterEither(CompletionStage<?> other, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> runAfterEitherAsync(CompletionStage<?> other, Runnable action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<Void> runAfterEitherAsync(CompletionStage<?> other, Runnable action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> thenCompose(Function<? super T, ? extends CompletionStage<U>> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> ConnectionFuture<U> thenCompose(BiFunction<? super T, ? super Throwable, ? extends CompletionStage<U>> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> thenComposeAsync(Function<? super T, ? extends CompletionStage<U>> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> thenComposeAsync(Function<? super T, ? extends CompletionStage<U>> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<T> whenComplete(BiConsumer<? super T, ? super Throwable> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<T> whenCompleteAsync(BiConsumer<? super T, ? super Throwable> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<T> whenCompleteAsync(BiConsumer<? super T, ? super Throwable> action, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> handle(BiFunction<? super T, Throwable, ? extends U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> handleAsync(BiFunction<? super T, Throwable, ? extends U> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> DefaultConnectionFuture<U> handleAsync(BiFunction<? super T, Throwable, ? extends U> fn, Executor executor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<T> toCompletableFuture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultConnectionFuture<T> exceptionally(Function<Throwable, ? extends T> fn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean cancel(boolean mayInterruptIfRunning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCancelled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCompletedExceptionally() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void obtrudeValue(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void obtrudeException(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumberOfDependents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
