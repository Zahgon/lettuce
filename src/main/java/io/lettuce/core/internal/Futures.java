package io.lettuce.core.internal;

import java.time.Duration;
import java.util.Collection;
import java.util.concurrent.*;
import io.lettuce.core.RedisFuture;
import io.netty.channel.ChannelFuture;

/**
 * Utility methods for {@link java.util.concurrent.Future} handling. This class is part of the internal API and may change
 * without further notice.
 *
 * @author Mark Paluch
 * @author jinkshower
 * @since 5.1
 */
public abstract class Futures {

    private Futures() {
        // no instances allowed
    }

    @SuppressWarnings({ "rawtypes" })
    public static CompletableFuture<Void> allOf(Collection<? extends CompletionStage<?>> stages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> CompletableFuture<T> failed(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> CompletionStage<V> toCompletionStage(io.netty.util.concurrent.Future<V> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> void adapt(io.netty.util.concurrent.Future<V> source, CompletableFuture<V> target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean await(Duration timeout, Future<?> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean await(long timeout, TimeUnit unit, Future<?> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean awaitAll(Duration timeout, Future<?>... futures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean awaitAll(long timeout, TimeUnit unit, Future<?>... futures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T awaitOrCancel(RedisFuture<T> cmd, long timeout, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
