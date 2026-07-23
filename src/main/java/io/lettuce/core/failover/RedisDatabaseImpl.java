package io.lettuce.core.failover;

import java.time.Clock;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.api.AsyncCloseable;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.failover.CircuitBreaker.State;
import io.lettuce.core.failover.api.DatabaseConfig;
import io.lettuce.core.failover.api.RedisDatabase;
import io.lettuce.core.failover.health.HealthCheck;
import io.lettuce.core.failover.health.HealthStatus;
import io.lettuce.core.failover.metrics.MetricsSnapshot;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Represents a Redis database with a weight and a connection.
 *
 * @param <C> Connection type.
 *
 * @author Ali Takavci
 * @since 7.4
 */
@Experimental
class RedisDatabaseImpl<C extends StatefulRedisConnection<?, ?>> implements RedisDatabase, AsyncCloseable {

    private static final Logger logger = LoggerFactory.getLogger(RedisDatabaseImpl.class);

    private static final AtomicInteger ID_COUNTER = new AtomicInteger(1);

    private float weight;

    private final C connection;

    private final RedisURI redisURI;

    private final DatabaseEndpoint databaseEndpoint;

    private final CircuitBreaker circuitBreaker;

    private final HealthCheck healthCheck;

    private final String id;

    private final Clock clock;

    /**
     * Timestamp (in milliseconds) when the grace period ends. A value of 0 means no grace period is active. During the grace
     * period, this database cannot be selected for failover or failback.
     */
    private volatile long gracePeriodEndTime = 0;

    public RedisDatabaseImpl(DatabaseConfig config, C connection, DatabaseEndpoint databaseEndpoint, CircuitBreaker circuitBreaker, HealthCheck healthCheck) {
        this(config, connection, databaseEndpoint, circuitBreaker, healthCheck, Clock.systemUTC());
    }

    public RedisDatabaseImpl(DatabaseConfig config, C connection, DatabaseEndpoint databaseEndpoint, CircuitBreaker circuitBreaker, HealthCheck healthCheck, Clock clock) {
        this.id = config.getRedisURI().toString() + "-" + ID_COUNTER.getAndIncrement();
        this.redisURI = config.getRedisURI();
        this.weight = config.getWeight();
        this.connection = connection;
        this.databaseEndpoint = databaseEndpoint;
        this.circuitBreaker = circuitBreaker;
        this.healthCheck = healthCheck;
        this.clock = clock;
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public float getWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setWeight(float weight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    C getConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisURI getRedisURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DatabaseEndpoint getDatabaseEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CircuitBreaker getCircuitBreaker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HealthCheck getHealthCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> closeAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MetricsSnapshot getMetricsSnapshot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HealthStatus getHealthCheckStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public State getCircuitBreakerState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isHealthy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isHealthyIgnoreGracePeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void startGracePeriod(Duration durationMillis) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isInGracePeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void clearGracePeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
