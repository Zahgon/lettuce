package io.lettuce.core.failover.health;

import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Collection of health checks.
 *
 * <p>
 * This class provides methods to add, remove, and retrieve health checks for different Redis endpoints. On {@link #close()} all
 * health checks are stopped.
 * </p>
 *
 * @author Ali Takavci
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
class HealthCheckCollection {

    private final Map<RedisURI, HealthCheck> healthChecks = new ConcurrentHashMap<>();

    public HealthCheck add(HealthCheck healthCheck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HealthCheck[] addAll(HealthCheck[] healthChecks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HealthCheck remove(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HealthCheck remove(HealthCheck healthCheck) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HealthCheck get(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
