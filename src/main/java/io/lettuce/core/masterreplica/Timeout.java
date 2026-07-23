package io.lettuce.core.masterreplica;

import java.util.concurrent.TimeUnit;

/**
 * Value object to represent a timeout.
 *
 * @author Mark Paluch
 * @since 4.2
 */
class Timeout {

    private final long expiresMs;

    public Timeout(long timeout, TimeUnit timeUnit) {
        this.expiresMs = System.currentTimeMillis() + timeUnit.toMillis(timeout);
    }

    public boolean isExpired() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long remaining() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
