package io.lettuce.core;

import static io.lettuce.core.protocol.CommandKeyword.*;
import io.lettuce.core.protocol.CommandArgs;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/geoadd">GEOADD</a> command starting from Redis 6.2.
 * Static import the methods from {@link Builder} and call the methods: {@code xx()} or {@code nx()} .
 * <p>
 * {@link GeoAddArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 6.1
 */
public class GeoAddArgs implements CompositeArgument {

    private boolean nx = false;

    private boolean xx = false;

    private boolean ch = false;

    /**
     * Builder entry points for {@link ScanArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static GeoAddArgs nx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GeoAddArgs xx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GeoAddArgs ch() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public GeoAddArgs nx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoAddArgs xx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoAddArgs ch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
