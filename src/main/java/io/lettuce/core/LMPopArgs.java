package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.ProtocolKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/blmpop">BLMPOP</a> and
 * <a href="https://redis.io/commands/lpop">LPOP</a> commands. Static import the methods from {@link Builder} and chain the
 * method calls: {@code left().count(…)}.
 *
 * @author Mark Paluch
 * @since 6.2
 */
public class LMPopArgs implements CompositeArgument {

    private final ProtocolKeyword direction;

    private Long count;

    private LMPopArgs(ProtocolKeyword source, Long count) {
        this.direction = source;
        this.count = count;
    }

    /**
     * Builder entry points for {@link LMPopArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static LMPopArgs left() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static LMPopArgs right() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public LMPopArgs count(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
