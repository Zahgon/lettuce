package io.lettuce.core.failover.api;

import java.util.concurrent.*;
import io.lettuce.core.BaseConnectionFuture;
import io.lettuce.core.annotations.Experimental;

/**
 * A {@code MultiDbConnectionFuture} represents the result of an asynchronous multi-database connection initialization.
 * <p>
 * This future wrapper delegates all method calls to the underlying {@link CompletableFuture}.
 *
 * @param <C> Connection type
 * @author Ali Takavci
 * @since 7.4
 */
@Experimental
public class MultiDbConnectionFuture<C extends BaseRedisMultiDbConnection> extends BaseConnectionFuture<C> {

    /**
     * Create a new {@link MultiDbConnectionFuture} wrapping the given delegate future.
     *
     * @param delegate the underlying CompletableFuture
     */
    public MultiDbConnectionFuture(CompletableFuture<C> delegate) {
        super(delegate);
    }

    public static <C extends BaseRedisMultiDbConnection> MultiDbConnectionFuture<C> from(CompletableFuture<C> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <U> CompletionStage<U> wrap(CompletableFuture<U> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
