package io.lettuce.core;

import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandType;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/getex">GETEX</a> command starting from Redis 6.2.
 * Static import the methods from {@link Builder} and chain the method calls: {@code ex(10).nx()}.
 * <p>
 * {@link GetExArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 6.1
 */
public class GetExArgs implements CompositeArgument {

    private Long ex;

    private Long exAt;

    private Long px;

    private Long pxAt;

    private boolean persist = false;

    /**
     * Builder entry points for {@link GetExArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static GetExArgs ex(long timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs ex(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs exAt(long timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs exAt(Date timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs exAt(Instant timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs px(long timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs px(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs pxAt(long timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs pxAt(Date timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs pxAt(Instant timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GetExArgs persist() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public GetExArgs ex(long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs ex(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs exAt(long timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs exAt(Date timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs exAt(Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs px(long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs px(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs pxAt(long timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs pxAt(Date timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs pxAt(Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GetExArgs persist() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
