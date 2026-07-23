package io.lettuce.core;

import static io.lettuce.core.protocol.CommandKeyword.*;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.ProtocolKeyword;

/**
 * Argument list builder for the ZMPOP <a href="https://redis.io/commands/zmpop">ZMPOP</a> and
 * <a href="https://redis.io/commands/bzmpop">BZMPOP</a> command starting. {@link ZPopArgs} is a mutable object and instances
 * should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 6.3
 */
public class ZPopArgs implements CompositeArgument {

    private ProtocolKeyword modifier;

    /**
     * Builder entry points for {@link ScanArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static ZPopArgs min() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ZPopArgs max() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ZPopArgs min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZPopArgs max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
