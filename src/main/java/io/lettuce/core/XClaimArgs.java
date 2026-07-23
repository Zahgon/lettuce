package io.lettuce.core;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.TemporalAccessor;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.CommandType;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/xclaim">XCLAIM</a> command. Static import the methods
 * from {@link XClaimArgs.Builder} and call the methods: {@code minIdleTime(…)} .
 * <p>
 * {@link XClaimArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 5.1
 */
public class XClaimArgs implements CompositeArgument {

    long minIdleTime;

    private Long idle;

    private Long time;

    private Long retrycount;

    private boolean force;

    private boolean justid;

    /**
     * Builder entry points for {@link XAddArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static XClaimArgs justid() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XClaimArgs minIdleTime(long milliseconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XClaimArgs minIdleTime(Duration minIdleTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public XClaimArgs justid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XClaimArgs minIdleTime(long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XClaimArgs minIdleTime(Duration minIdleTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XClaimArgs idle(long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XClaimArgs idle(Duration idleTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XClaimArgs time(long millisecondsUnixTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XClaimArgs time(TemporalAccessor timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XClaimArgs retryCount(long retrycount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XClaimArgs force() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XClaimArgs force(boolean force) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
