package io.lettuce.core.failover;

import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.RedisURI;
import io.lettuce.core.failover.health.HealthStatus;
import io.lettuce.core.failover.health.HealthStatusChangeEvent;
import io.lettuce.core.failover.health.HealthStatusListener;
import io.lettuce.core.failover.health.HealthStatusManager;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.resource.ClientResources;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Utility class for tracking health status changes for specific endpoints.
 *
 * StatusTracker is responsible for tracking and waiting for health status changes for specific endpoints. It provides an
 * event-driven approach to wait for health status transitions from UNKNOWN to either HEALTHY or UNHEALTHY.
 */
class StatusTracker {

    private final HealthStatusManager healthStatusManager;

    private final ScheduledExecutorService scheduler;

    public StatusTracker(HealthStatusManager healthStatusManager, ClientResources clientResources) {
        LettuceAssert.notNull(healthStatusManager, "HealthStatusManager must not be null");
        LettuceAssert.notNull(clientResources, "ClientResources must not be null");
        this.healthStatusManager = healthStatusManager;
        this.scheduler = clientResources.eventExecutorGroup();
    }

    public CompletableFuture<HealthStatus> waitForHealthStatusAsync(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
