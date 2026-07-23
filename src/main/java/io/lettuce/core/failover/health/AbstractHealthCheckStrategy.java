package io.lettuce.core.failover.health;

import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;

/**
 * Abstract base class for health check strategies.
 *
 * <p>
 * This class provides a basic implementation of the {@link HealthCheckStrategy} interface. It can be extended to implement
 * custom health check strategies.
 * </p>
 * <p>
 * <ul>
 * <li>Application-specific health validation logic</li>
 * <li>Integration with external monitoring systems</li>
 * <li>Custom performance or latency-based health checks</li>
 * </ul>
 *
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
@Experimental
public class AbstractHealthCheckStrategy implements HealthCheckStrategy {

    private final HealthCheckStrategy.Config config;

    public AbstractHealthCheckStrategy(HealthCheckStrategy.Config config) {
        this.config = config;
    }

    @Override
    public HealthStatus doHealthCheck(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public int getDelayInBetweenProbes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProbingPolicy getPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
