package io.lettuce.core.support.caching;

import java.util.List;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.codec.RedisCodec;

/**
 * Default {@link RedisCache} implementation using {@code GET} and {@code SET} operations to map cache values to top-level keys.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 */
class DefaultRedisCache<K, V> implements RedisCache<K, V> {

    private final StatefulRedisConnection<K, V> connection;

    private final RedisCodec<K, V> codec;

    public DefaultRedisCache(StatefulRedisConnection<K, V> connection, RedisCodec<K, V> codec) {
        this.connection = connection;
        this.codec = codec;
    }

    @Override
    public V get(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void put(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addInvalidationListener(java.util.function.Consumer<? super K> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
