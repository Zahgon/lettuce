package io.lettuce.core.failover;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import io.lettuce.core.RedisFuture;
import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.failover.api.MultiDbOptions;
import io.lettuce.core.failover.api.StatefulRedisMultiDbPubSubConnection;
import io.lettuce.core.failover.event.SwitchReason;
import io.lettuce.core.failover.health.HealthStatusManager;
import io.lettuce.core.pubsub.PubSubEndpoint;
import io.lettuce.core.pubsub.RedisPubSubAsyncCommandsImpl;
import io.lettuce.core.pubsub.RedisPubSubListener;
import io.lettuce.core.pubsub.RedisPubSubReactiveCommandsImpl;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import io.lettuce.core.pubsub.api.async.RedisPubSubAsyncCommands;
import io.lettuce.core.pubsub.api.reactive.RedisPubSubReactiveCommands;
import io.lettuce.core.pubsub.api.sync.RedisPubSubCommands;
import io.lettuce.core.resource.ClientResources;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * @author Ali Takavci
 * @since 7.4
 */
@Experimental
class StatefulRedisMultiDbPubSubConnectionImpl<K, V> extends StatefulRedisMultiDbConnectionImpl<StatefulRedisPubSubConnection<K, V>, K, V> implements StatefulRedisMultiDbPubSubConnection<K, V> {

    private final Set<RedisPubSubListener<K, V>> pubSubListeners = ConcurrentHashMap.newKeySet();

    /**
     * Create a new multi-database PubSub connection with an initial database.
     * <p>
     * This constructor is used when an initial healthy database is available at construction time.
     *
     * @param initialDatabase the initial database to use
     * @param connections the map of database connections
     * @param resources the client resources
     * @param codec the Redis codec
     * @param connectionFactory the connection factory for creating new database connections
     * @param healthStatusManager the health status manager
     * @param completion the async completion handler for database initialization
     * @param multiDbOptions the multi-database configuration
     */
    public StatefulRedisMultiDbPubSubConnectionImpl(RedisDatabaseImpl<StatefulRedisPubSubConnection<K, V>> initialDatabase, Map<RedisURI, RedisDatabaseImpl<StatefulRedisPubSubConnection<K, V>>> connections, ClientResources resources, RedisCodec<K, V> codec, DatabaseFactory<StatefulRedisPubSubConnection<K, V>, K, V> connectionFactory, HealthStatusManager healthStatusManager, RedisDatabaseDeferredCompletion<StatefulRedisPubSubConnection<K, V>> completion, MultiDbOptions multiDbOptions) {
        super(initialDatabase, connections, resources, codec, connectionFactory, healthStatusManager, completion, multiDbOptions);
    }

    @Override
    public void addListener(RedisPubSubListener<K, V> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(RedisPubSubListener<K, V> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public RedisPubSubAsyncCommands<K, V> async() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected RedisPubSubAsyncCommandsImpl<K, V> newRedisAsyncCommandsImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisPubSubCommands<K, V> sync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected RedisPubSubCommands<K, V> newRedisSyncCommandsImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public RedisPubSubReactiveCommands<K, V> reactive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected RedisPubSubReactiveCommandsImpl<K, V> newRedisReactiveCommandsImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void doOnSwitch(RedisDatabaseImpl<StatefulRedisPubSubConnection<K, V>> fromDb, RedisDatabaseImpl<StatefulRedisPubSubConnection<K, V>> toDb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public void moveSubscriptions(RedisDatabaseImpl<StatefulRedisPubSubConnection<K, V>> fromDb, RedisDatabaseImpl<StatefulRedisPubSubConnection<K, V>> toDb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void moveSubscriptions(K[] channels, Function<K[], RedisFuture<Void>> subscribeFunc, Function<K[], RedisFuture<Void>> unsubscribeFunc) {
        // Re-subscribe to new endpoint
        RedisFuture<Void> subscribeFuture = subscribeFunc.apply(channels);
        handlePubSubCommandError(subscribeFuture, "Re-subscribe failed: ");
        // Unsubscribe from old endpoint on best effort basis
        RedisFuture<Void> unsubscribeFuture = unsubscribeFunc.apply(channels);
        handlePubSubCommandError(unsubscribeFuture, "Unsubscribe from old endpoint failed (best effort): ");
    }

    private void handlePubSubCommandError(RedisFuture<Void> future, String message) {
        future.exceptionally(throwable -> {
            InternalLoggerFactory.getInstance(getClass()).warn(message + future.getError());
            return null;
        });
    }

    @SuppressWarnings("unchecked")
    private <T> T[] toArray(Collection<T> c) {
        Class<T> cls = (Class<T>) c.iterator().next().getClass();
        T[] array = (T[]) Array.newInstance(cls, c.size());
        return c.toArray(array);
    }
}
