package io.lettuce.core.failover.health;

import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Implementation of the {@link HealthStatusManager} interface.
 *
 * <p>
 * This class coordinates health checks for multiple endpoints and provides a unified view of their health statuses. It also
 * allows registering listeners to be notified when the health status of any endpoint changes.
 * </p>
 * <p>
 * The health status manager is responsible for:
 * <ul>
 * <li>Creating and managing health checks for each endpoint</li>
 * <li>Notifying listeners when the health status of any endpoint changes</li>
 * <li>Providing a unified view of the health statuses of all endpoints</li>
 * </ul>
 * </p>
 *
 * @author Ali Takavci
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
@Experimental
public class HealthStatusManagerImpl implements HealthStatusManager, AutoCloseable {

    private final HealthCheckCollection healthChecks = new HealthCheckCollection();

    private final List<HealthStatusListener> listeners = new CopyOnWriteArrayList<>();

    private final Map<RedisURI, List<HealthStatusListener>> endpointListeners = new ConcurrentHashMap<>();

    @Override
    public void registerListener(HealthStatusListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregisterListener(HealthStatusListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void registerListener(RedisURI endpoint, HealthStatusListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void unregisterListener(RedisURI endpoint, HealthStatusListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void notifyListeners(HealthStatusChangeEvent eventArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HealthCheck add(RedisURI endpoint, HealthCheckStrategy strategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void remove(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HealthStatus getHealthStatus(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getMaxWaitFor(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
