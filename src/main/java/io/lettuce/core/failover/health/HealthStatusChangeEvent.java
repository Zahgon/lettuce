package io.lettuce.core.failover.health;

import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;

/**
 * Event arguments for health status change events.
 *
 * @author Ali Takavci
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
@Experimental
public class HealthStatusChangeEvent {

    private final RedisURI endpoint;

    private final HealthStatus oldStatus;

    private final HealthStatus newStatus;

    public HealthStatusChangeEvent(RedisURI endpoint, HealthStatus oldStatus, HealthStatus newStatus) {
        this.endpoint = endpoint;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
    }

    public RedisURI getEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HealthStatus getOldStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HealthStatus getNewStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
