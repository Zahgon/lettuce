package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/lpos">LPOS</a> command. Static import the methods from
 * {@link Builder} and call the methods: {@code maxlen(…)} .
 * <p>
 * {@link LPosArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 5.3.2
 */
public class LPosArgs implements CompositeArgument {

    private Long rank;

    private Long maxlen;

    /**
     * Builder entry points for {@link LPosArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static LPosArgs empty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static LPosArgs maxlen(long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static LPosArgs rank(long rank) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public LPosArgs maxlen(long maxlen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LPosArgs rank(long rank) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
