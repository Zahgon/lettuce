package io.lettuce.core;

import java.time.Duration;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import io.lettuce.core.internal.Futures;

/**
 * Utility to {@link #awaitAll(long, TimeUnit, Future[])} futures until they are done and to synchronize future execution using
 * {@link #awaitOrCancel(RedisFuture, long, TimeUnit)}.
 *
 * @author Mark Paluch
 * @since 3.0
 */
public class LettuceFutures {

    private LettuceFutures() {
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
