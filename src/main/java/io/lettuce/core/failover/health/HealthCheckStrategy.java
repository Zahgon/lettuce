package io.lettuce.core.failover.health;

import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import java.io.Closeable;

/**
 * Interface for health check strategies.
 *
 * <p>
 * A health check strategy defines how to check the health of a Redis endpoint. It includes configuration for the check
 * interval, timeout, number of probes, delay between probes, and probing policy.
 * </p>
 * <p>
 * A health check strategy also provides the logic for performing the actual health check. This is done by implementing the
 * {@link #doHealthCheck(RedisURI)} method.
 * </p>
 *
 * @author Ali Takavci
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
@Experimental
public interface HealthCheckStrategy extends Closeable {

    /**
     * Get the interval (in milliseconds) between health checks.
     *
     * @return the interval in milliseconds
     */
    int getInterval();

    /**
     * Get the timeout (in milliseconds) for a health check.
     *
     * @return the timeout in milliseconds
     */
    int getTimeout();

    /**
     * Perform the health check for the given endpoint.
     *
     * @param endpoint the endpoint to check
     * @return the health status
     */
    HealthStatus doHealthCheck(RedisURI endpoint);

    @Override
    default void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the number of probes for health checks to repeat.
     *
     * @return the number of probes
     */
    int getNumProbes();

    /**
     * Get the policy for health checks.
     *
     * @return the policy
     */
    ProbingPolicy getPolicy();

    /**
     * Get the delay (in milliseconds) between retries for failed health checks.
     *
     * @return the delay in milliseconds
     */
    int getDelayInBetweenProbes();

    class Config {

        private static final int INTERVAL_DEFAULT = 5000;

        private static final int TIMEOUT_DEFAULT = 1000;

        private static final int NUM_PROBES_DEFAULT = 3;

        private static final int DELAY_IN_BETWEEN_PROBES_DEFAULT = 500;

        protected final int interval;

        protected final int timeout;

        protected final int numProbes;

        protected final int delayInBetweenProbes;

        protected final ProbingPolicy policy;

        public Config(int interval, int timeout, int numProbes, int delayInBetweenProbes, ProbingPolicy policy) {
            this.interval = interval;
            this.timeout = timeout;
            this.numProbes = numProbes;
            this.delayInBetweenProbes = delayInBetweenProbes;
            this.policy = policy;
        }

        Config(Builder<?, ?> builder) {
            this.interval = builder.interval;
            this.timeout = builder.timeout;
            this.numProbes = builder.numProbes;
            this.delayInBetweenProbes = builder.delayInBetweenProbes;
            this.policy = builder.policy;
        }

        public int getInterval() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getTimeout() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getNumProbes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getDelayInBetweenProbes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ProbingPolicy getPolicy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Config create() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Builder<?, ? extends Config> builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Base builder for HealthCheckStrategy.Config and its subclasses.
         *
         * @param <T> the builder type (for fluent API)
         * @param <C> the config type being built
         */
        public static class Builder<T extends Builder<T, C>, C extends Config> {

            protected int interval = INTERVAL_DEFAULT;

            protected int timeout = TIMEOUT_DEFAULT;

            protected int numProbes = NUM_PROBES_DEFAULT;

            protected ProbingPolicy policy = ProbingPolicy.BuiltIn.ALL_SUCCESS;

            protected int delayInBetweenProbes = DELAY_IN_BETWEEN_PROBES_DEFAULT;

            @SuppressWarnings("unchecked")
            public T interval(int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @SuppressWarnings("unchecked")
            public T timeout(int timeout) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @SuppressWarnings("unchecked")
            public T numProbes(int numProbes) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @SuppressWarnings("unchecked")
            public T policy(ProbingPolicy policy) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @SuppressWarnings("unchecked")
            public T delayInBetweenProbes(int delayInBetweenProbes) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @SuppressWarnings("unchecked")
            public C build() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
