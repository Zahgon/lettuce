package io.lettuce.core.failover;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.failover.api.DatabaseConfig;
import io.lettuce.core.failover.api.ImmutableRedisURI;
import io.lettuce.core.failover.api.MultiDbConnectionFuture;
import io.lettuce.core.failover.api.MultiDbOptions;
import io.lettuce.core.failover.api.StatefulRedisMultiDbConnection;
import io.lettuce.core.failover.api.StatefulRedisMultiDbPubSubConnection;
import io.lettuce.core.internal.Exceptions;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.DefaultEndpoint;
import io.lettuce.core.pubsub.PubSubEndpoint;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import io.lettuce.core.resource.ClientResources;

/**
 * Failover-aware client that composes multiple standalone Redis endpoints and returns a single Stateful connection wrapper
 * which can switch the active endpoint without requiring users to recreate command objects.
 *
 * <p>
 * Standalone-only POC. Not for Sentinel/Cluster.
 * </p>
 *
 * @author Ali Takavci
 * @since 7.4
 */
class MultiDbClientImpl extends RedisClient implements MultiDbClient {

    private static final RedisURI EMPTY_URI = new ImmutableRedisURI(new RedisURI());

    private final Map<RedisURI, DatabaseConfig> databaseConfigMap;

    private final ThreadLocal<ClientOptions> localClientOptions = new ThreadLocal<>();

    private final MultiDbOptions multiDbOptions;

    MultiDbClientImpl(Collection<DatabaseConfig> databaseConfigs, MultiDbOptions multiDbOptions) {
        this(null, databaseConfigs, multiDbOptions);
    }

    MultiDbClientImpl(ClientResources clientResources, Collection<DatabaseConfig> databaseConfigs, MultiDbOptions multiDbOptions) {
        super(clientResources, EMPTY_URI);
        LettuceAssert.notNull(databaseConfigs, "DatabaseConfigs must not be null");
        LettuceAssert.noNullElements(databaseConfigs, "DatabaseConfigs must not contain null elements");
        LettuceAssert.notEmpty(databaseConfigs.toArray(), "DatabaseConfigs must not be empty");
        this.databaseConfigMap = new ConcurrentHashMap<>(databaseConfigs.size());
        for (DatabaseConfig config : databaseConfigs) {
            LettuceAssert.notNull(config.getRedisURI(), "RedisURI must not be null");
            this.databaseConfigMap.put(config.getRedisURI(), config);
        }
        LettuceAssert.notNull(multiDbOptions, "MultiDbOptions must not be null");
        this.multiDbOptions = multiDbOptions;
    }

    @Override
    public Collection<RedisURI> getRedisURIs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClientOptions getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setOptions(ClientOptions clientOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void resetOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MultiDbOptions getMultiDbOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StatefulRedisMultiDbConnection<String, String> connect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> StatefulRedisMultiDbConnection<K, V> connect(RedisCodec<K, V> codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MultiDbConnectionFuture<StatefulRedisMultiDbConnection<String, String>> connectAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> MultiDbConnectionFuture<StatefulRedisMultiDbConnection<K, V>> connectAsync(RedisCodec<K, V> codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <K, V> MultiDbAsyncConnectionBuilder<K, V> createConnectionBuilder(RedisCodec<K, V> codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StatefulRedisMultiDbPubSubConnection<String, String> connectPubSub() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> StatefulRedisMultiDbPubSubConnection<K, V> connectPubSub(RedisCodec<K, V> codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MultiDbConnectionFuture<StatefulRedisMultiDbPubSubConnection<String, String>> connectPubSubAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> MultiDbConnectionFuture<StatefulRedisMultiDbPubSubConnection<K, V>> connectPubSubAsync(RedisCodec<K, V> codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <K, V> MultiDbAsyncPubSubConnectionBuilder<K, V> createPubSubConnectionBuilder(RedisCodec<K, V> codec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected DefaultEndpoint createEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <K, V> PubSubEndpoint<K, V> createPubSubEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
