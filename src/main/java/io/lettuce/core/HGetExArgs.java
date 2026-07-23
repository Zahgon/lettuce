package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandType;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/getex">HGETEX</a> command starting from Redis 8.0.
 * Static import the methods from {@link Builder} and chain the method calls: {@code ex(10).nx()}.
 * <p>
 * {@link HGetExArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Ivo Gaydajiev
 * @since 6.6
 */
public class HGetExArgs implements CompositeArgument {

    private Long ex;

    private Long exAt;

    private Long px;

    private Long pxAt;

    private boolean persist = false;

    /**
     * Builder entry points for {@link HGetExArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static HGetExArgs ex(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static HGetExArgs exAt(Instant timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static HGetExArgs px(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static HGetExArgs pxAt(Instant timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static HGetExArgs persist() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public HGetExArgs ex(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HGetExArgs exAt(Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HGetExArgs px(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HGetExArgs pxAt(Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HGetExArgs persist() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
