package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.ProtocolKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/georadius">GEORADIUS</a> and
 * <a href="https://redis.io/commands/georadiusbymember">GEORADIUSBYMEMBER</a> commands.
 * <p>
 * {@link GeoArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 */
public class GeoArgs implements CompositeArgument {

    private boolean withdistance;

    private boolean withcoordinates;

    private boolean withhash;

    private Long count;

    private boolean any;

    private Sort sort = Sort.none;

    /**
     * Builder entry points for {@link GeoArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static GeoArgs distance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GeoArgs coordinates() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GeoArgs hash() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GeoArgs full() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static GeoArgs count(long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public GeoArgs withDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoArgs withCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoArgs withHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoArgs withCount(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoArgs withCount(long count, boolean any) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithHash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoArgs asc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoArgs desc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoArgs sort(Sort sort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sort order.
     */
    public enum Sort {

        /**
         * ascending.
         */
        asc,
        /**
         * descending.
         */
        desc,
        /**
         * no sort order.
         */
        none
    }

    /**
     * Supported geo unit.
     */
    public enum Unit implements ProtocolKeyword {

        /**
         * meter.
         */
        m,
        /**
         * kilometer.
         */
        km,
        /**
         * feet.
         */
        ft,
        /**
         * mile.
         */
        mi;

        private final byte[] asBytes;

        Unit() {
            asBytes = name().getBytes();
        }

        @Override
        public byte[] getBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
