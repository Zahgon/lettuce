package io.lettuce.core;

import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/expire">EXPIRE</a> commands (PEXPIRE, EXPIREAT,
 * PEXPIREAT). Static import the methods from {@link ExpireArgs.Builder} and call the methods: {@code xx(…)} {@code gt(…)}.
 *
 * {@link ExpireArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 6.2
 */
public class ExpireArgs implements CompositeArgument {

    private boolean nx;

    private boolean xx;

    private boolean gt;

    private boolean lt;

    /**
     * Builder entry points for {@link ExpireArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static ExpireArgs nx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ExpireArgs xx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ExpireArgs gt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ExpireArgs lt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ExpireArgs nx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExpireArgs xx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExpireArgs gt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExpireArgs lt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
