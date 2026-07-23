package io.lettuce.core.failover;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import io.lettuce.core.ConnectionFuture;
import io.lettuce.core.Delegating;
import io.lettuce.core.RedisChannelWriter;
import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.RedisURI;
import io.lettuce.core.StatefulRedisConnectionImpl;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.failover.api.BaseRedisMultiDbConnection;
import io.lettuce.core.failover.api.DatabaseConfig;
import io.lettuce.core.failover.api.InitializationPolicy;
import io.lettuce.core.failover.api.InitializationPolicy.Decision;
import io.lettuce.core.failover.api.MultiDbOptions;
import io.lettuce.core.failover.health.HealthCheck;
import io.lettuce.core.failover.health.HealthCheckStrategy;
import io.lettuce.core.failover.health.HealthCheckStrategySupplier;
import io.lettuce.core.failover.health.HealthStatus;
import io.lettuce.core.failover.health.HealthStatusManager;
import io.lettuce.core.failover.health.HealthStatusManagerImpl;
import io.lettuce.core.resource.ClientResources;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Abstract builder for creating asynchronous multi-database Redis connections with health checking and failover support.
 * <p>
 * This class orchestrates the creation of connections to multiple Redis databases, manages health checks for each database, and
 * selects an initial primary database based on configuration weights and health status. It supports:
 * <ul>
 * <li>Asynchronous connection establishment to multiple Redis endpoints</li>
 * <li>Health check integration with configurable strategies</li>
 * <li>Circuit breaker pattern for database resilience</li>
 * <li>Weight-based database selection for initial primary</li>
 * <li>Automatic failover when databases become unhealthy</li>
 * </ul>
 *
 * @param <MC> the multi-database connection type
 * @param <SC> the underlying single connection type (StatefulRedisConnection or StatefulRedisPubSubConnection)
 * @param <K> the key type
 * @param <V> the value type
 * @author Lettuce Contributors
 */
abstract class AbstractRedisMultiDbConnectionBuilder<MC extends BaseRedisMultiDbConnection, SC extends StatefulRedisConnection<K, V>, K, V> {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractRedisMultiDbConnectionBuilder.class);

    protected final MultiDbClientImpl client;

    protected final ClientResources resources;

    protected final RedisCodec<K, V> codec;

    protected final MultiDbOptions multiDbOptions;

    protected final InitializationPolicy initializationPolicy;

    /**
     * Creates a new {@link AbstractRedisMultiDbConnectionBuilder}.
     *
     * @param client the multi-database client instance
     * @param resources the client resources for event loops and thread pools
     * @param codec the codec for encoding/decoding keys and values
     * @param multiDbOptions the multi-database configuration
     */
    AbstractRedisMultiDbConnectionBuilder(MultiDbClientImpl client, ClientResources resources, RedisCodec<K, V> codec, MultiDbOptions multiDbOptions) {
        this.resources = resources;
        this.client = client;
        this.codec = codec;
        this.multiDbOptions = multiDbOptions;
        this.initializationPolicy = multiDbOptions.getInitializationPolicy();
    }

    /**
     * Creates a standalone connection to a single Redis database. Subclasses implement this to provide either regular or PubSub
     * connections.
     *
     * @param codec the codec for encoding/decoding
     * @param uri the Redis URI to connect to
     * @return a future that completes with the connection
     */
    protected abstract ConnectionFuture<SC> connectAsync(RedisCodec<K, V> codec, RedisURI uri);

    /**
     * Creates a multi-database connection wrapper. Subclasses implement this to provide either regular or PubSub multi-database
     * connections.
     *
     * @param selected the initially selected database
     * @param databases map of all available databases
     * @param codec the codec for encoding/decoding
     * @param healthStatusManager the health status manager
     * @param completion handler for async database completion
     * @param multiDbOptions the multi-database configuration
     * @return the multi-database connection
     */
    protected abstract MC createMultiDbConnection(RedisDatabaseImpl<SC> selected, Map<RedisURI, RedisDatabaseImpl<SC>> databases, RedisCodec<K, V> codec, HealthStatusManager healthStatusManager, RedisDatabaseDeferredCompletion<SC> completion, MultiDbOptions multiDbOptions);

    CompletableFuture<MC> connectAsync(Map<RedisURI, DatabaseConfig> databaseConfigs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CompletableFuture<MC> buildConnectionFuture(Map<RedisURI, DatabaseConfig> databaseConfigs, HealthStatusManager healthStatusManager, DatabaseMap<SC> databases, DatabaseFutureMap<SC> databaseFutures, Map<RedisURI, CompletableFuture<HealthStatus>> healthStatusFutures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Void handleHealthStatusResults(HealthStatusManager healthStatusManager, DatabaseMap<SC> databases, DatabaseFutureMap<SC> databaseFutures, Map<RedisURI, CompletableFuture<HealthStatus>> healthStatusFutures, CompletableFuture<MC> connectionFuture, List<DatabaseConfig> sortedConfigs, AtomicReference<RedisDatabaseImpl<SC>> initialDb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void destroyBuilderResources(DatabaseFutureMap<SC> databaseFutures, Map<RedisURI, CompletableFuture<HealthStatus>> healthStatusFutures, HealthStatusManager healthStatusManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    MC buildConn(HealthStatusManager healthStatusManager, DatabaseMap<SC> databases, DatabaseFutureMap<SC> databaseFutures, RedisDatabaseImpl<SC> selected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    DatabaseFutureMap<SC> createDatabaseFutures(Map<RedisURI, DatabaseConfig> databaseConfigs, DatabaseMap<SC> databases, HealthStatusManager healthStatusManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    CompletableFuture<RedisDatabaseImpl<SC>> createRedisDatabaseAsync(DatabaseConfig config, HealthStatusManager healthStatusManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<RedisURI, CompletableFuture<HealthStatus>> createHealthStatusFutures(DatabaseFutureMap<SC> databaseFutures, HealthStatusManager healthStatusManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RedisDatabaseImpl<SC> findInitialDbCandidate(List<DatabaseConfig> sortedConfigs, DatabaseFutureMap<SC> databaseFutures, Map<RedisURI, CompletableFuture<HealthStatus>> healthStatusFutures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean checkIfAllFailed(Map<RedisURI, CompletableFuture<HealthStatus>> healthStatusFutures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    DatabaseEndpoint extractDatabaseEndpoint(StatefulRedisConnection<?, ?> connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HealthStatusManager createHealthStatusManager() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class DatabaseMap<SC extends StatefulRedisConnection<?, ?>> extends ConcurrentHashMap<RedisURI, RedisDatabaseImpl<SC>> {

        public DatabaseMap() {
            super();
        }

        public DatabaseMap(int initialCapacity) {
            super(initialCapacity);
        }

        public DatabaseMap(Map<RedisURI, RedisDatabaseImpl<SC>> map) {
            super(map);
        }
    }

    static class DatabaseFutureMap<SC extends StatefulRedisConnection<?, ?>> extends ConcurrentHashMap<RedisURI, CompletableFuture<RedisDatabaseImpl<SC>>> {

        public DatabaseFutureMap() {
            super();
        }

        public DatabaseFutureMap(int initialCapacity) {
            super(initialCapacity);
        }

        public DatabaseFutureMap(Map<RedisURI, CompletableFuture<RedisDatabaseImpl<SC>>> map) {
            super(map);
        }
    }
}
