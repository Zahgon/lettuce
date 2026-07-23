package io.lettuce.core.dynamic.domain;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import io.lettuce.core.dynamic.annotation.Command;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Timeout value object to represent a timeout value with its {@link TimeUnit}.
 *
 * @author Mark Paluch
 * @since 5.0
 * @see Command
 */
public class Timeout {

    private final Duration timeout;

    private Timeout(Duration timeout) {
        LettuceAssert.notNull(timeout, "Timeout must not be null");
        LettuceAssert.isTrue(!timeout.isNegative(), "Timeout must be greater or equal to zero");
        this.timeout = timeout;
    }

    public static Timeout create(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Timeout create(long timeout, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
