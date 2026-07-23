package io.lettuce.core;

import io.lettuce.core.GeoArgs.Sort;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/georadius">GEORADIUS</a> command to store
 * {@literal GEORADIUS} results or {@literal GEORADIUS} distances in a sorted set.
 * <p>
 * {@link GeoRadiusStoreArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 */
public class GeoRadiusStoreArgs<K> implements CompositeArgument {

    private K storeKey;

    private K storeDistKey;

    private Long count;

    private Sort sort = Sort.none;

    /**
     * Builder entry points for {@link GeoRadiusStoreArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static <K> GeoRadiusStoreArgs store(K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> GeoRadiusStoreArgs withStoreDist(K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> GeoRadiusStoreArgs count(long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public GeoRadiusStoreArgs withStore(K storeKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoRadiusStoreArgs withStoreDist(K storeKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoRadiusStoreArgs withCount(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoRadiusStoreArgs asc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoRadiusStoreArgs desc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K getStoreKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K getStoreDistKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoRadiusStoreArgs sort(Sort sort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
