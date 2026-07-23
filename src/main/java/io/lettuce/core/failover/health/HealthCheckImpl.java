package io.lettuce.core.failover.health;

import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.internal.LettuceAssert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Implementation of the {@link HealthCheck} interface.
 * <p>
 * This class is responsible for periodically checking the health of a Redis endpoint and updating the health status
 * accordingly.
 * </p>
 *
 * @author Ali Takavci
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
class HealthCheckImpl implements HealthCheck {

    static class HealthProbeContext implements ProbingPolicy.ProbeContext {

        private final ProbingPolicy policy;

        private int remainingProbes;

        private int successes;

        private int fails;

        private boolean isCompleted;

        private HealthStatus result;

        HealthProbeContext(ProbingPolicy policy, int maxProbes) {
            this.policy = policy;
            this.remainingProbes = maxProbes;
        }

        void record(boolean success) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getRemainingProbes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getSuccesses() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int getFails() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setCompleted(HealthStatus status) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isCompleted() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        HealthStatus getResult() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class HealthCheckResult {

        private final long timestamp;

        private final HealthStatus status;

        public HealthCheckResult(long timestamp, HealthStatus status) {
            this.timestamp = timestamp;
            this.status = status;
        }

        public long getTimestamp() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public HealthStatus getStatus() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final Logger log = LoggerFactory.getLogger(HealthCheckImpl.class);

    private static final AtomicInteger workerCounter = new AtomicInteger(1);

    private static ExecutorService workers = Executors.newCachedThreadPool(r -> {
        Thread t = new Thread(r, "lettuce-healthcheck-worker-" + workerCounter.getAndIncrement());
        t.setDaemon(true);
        return t;
    });

    private final RedisURI endpoint;

    private final HealthCheckStrategy strategy;

    private final AtomicReference<HealthCheckResult> resultRef = new AtomicReference<>();

    private final List<HealthStatusListener> listeners = new CopyOnWriteArrayList<>();

    private final ScheduledExecutorService scheduler;

    private ScheduledFuture<?> scheduledTask;

    HealthCheckImpl(RedisURI endpoint, HealthCheckStrategy strategy) {
        LettuceAssert.isTrue(strategy.getNumProbes() > 0, "Number of HealthCheckStrategy probes must be greater than 0");
        this.endpoint = endpoint;
        this.strategy = strategy;
        resultRef.set(new HealthCheckResult(0L, HealthStatus.UNKNOWN));
        scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "lettuce-healthcheck-" + this.endpoint);
            t.setDaemon(true);
            return t;
        });
        log.debug("Created health check for {}", endpoint);
    }

    @Override
    public RedisURI getEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HealthStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void start() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void stop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private HealthStatus doHealthCheck() {
        HealthStatus newStatus = strategy.doHealthCheck(endpoint);
        log.trace("Health check completed for {} with status {}", endpoint, newStatus);
        return newStatus;
    }

    private void healthCheck() {
        long me = System.currentTimeMillis();
        HealthStatus update = null;
        HealthProbeContext probeContext = new HealthProbeContext(strategy.getPolicy(), strategy.getNumProbes());
        while (!probeContext.isCompleted()) {
            Future<HealthStatus> future = workers.submit(this::doHealthCheck);
            try {
                update = future.get(strategy.getTimeout(), TimeUnit.MILLISECONDS);
                probeContext.record(update == HealthStatus.HEALTHY);
            } catch (TimeoutException | ExecutionException e) {
                future.cancel(true);
                if (log.isWarnEnabled()) {
                    log.warn(String.format("Health check timed out or failed for %s.", endpoint), e);
                }
                probeContext.record(false);
            } catch (InterruptedException e) {
                // Health check thread was interrupted
                future.cancel(true);
                // Restore interrupted status
                Thread.currentThread().interrupt();
                log.warn(String.format("Health check interrupted for %s.", endpoint), e);
                // thread interrupted, stop health check process
                return;
            }
            if (!probeContext.isCompleted()) {
                try {
                    Thread.sleep(strategy.getDelayInBetweenProbes());
                } catch (InterruptedException e) {
                    // Restore interrupted status
                    Thread.currentThread().interrupt();
                    log.warn(String.format("Health check interrupted while sleeping for %s.", endpoint), e);
                    // thread interrupted, stop health check process
                    return;
                }
            }
        }
        safeUpdate(me, probeContext.getResult());
    }

    void safeUpdate(long owner, HealthStatus status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void notifyListeners(HealthStatus oldStatus, HealthStatus newStatus) {
        if (!listeners.isEmpty()) {
            HealthStatusChangeEvent event = new HealthStatusChangeEvent(endpoint, oldStatus, newStatus);
            // Notify all registered listeners
            for (HealthStatusListener listener : listeners) {
                try {
                    listener.onStatusChange(event);
                } catch (Exception e) {
                    log.error("Error notifying health status listener for endpoint {}", endpoint, e);
                }
            }
        }
    }

    @Override
    public long getMaxWaitFor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(HealthStatusListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(HealthStatusListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
