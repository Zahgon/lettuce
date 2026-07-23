package io.lettuce.core.failover.health;

import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.failover.api.RawConnectionFactory;

/**
 * Health check strategy that uses PING command to check endpoint health.
 *
 * @author Ali Takavci
 * @since 7.4
 */
@Experimental
public class PingStrategy implements HealthCheckStrategy {

    private final RawConnectionFactory connectionFactory;

    private final HealthCheckStrategy.Config config;

    public PingStrategy(RawConnectionFactory connectionFactory) {
        this(connectionFactory, HealthCheckStrategy.Config.create());
    }

    public PingStrategy(RawConnectionFactory connectionFactory, HealthCheckStrategy.Config config) {
        this.connectionFactory = connectionFactory;
        this.config = config;
    }

    @Override
    public int getInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumProbes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProbingPolicy getPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDelayInBetweenProbes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HealthStatus doHealthCheck(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final HealthCheckStrategySupplier DEFAULT = (uri, connectionFactory) -> new PingStrategy(connectionFactory);
}
