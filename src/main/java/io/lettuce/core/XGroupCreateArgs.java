package io.lettuce.core;

import io.lettuce.core.protocol.CommandArgs;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/xgroup">XGROUP</a> CREATE command. Static import the
 * methods from {@link Builder} and call the methods: {@code mkstream(…)} .
 * <p/>
 * {@link XGroupCreateArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 5.2
 */
public class XGroupCreateArgs implements CompositeArgument {

    private boolean mkstream;

    private Long entriesRead;

    /**
     * Builder entry points for {@link XGroupCreateArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static XGroupCreateArgs mkstream() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XGroupCreateArgs mkstream(boolean mkstream) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XGroupCreateArgs entriesRead(long entriesRead) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public XGroupCreateArgs mkstream(boolean mkstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XGroupCreateArgs entriesRead(long entriesRead) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
