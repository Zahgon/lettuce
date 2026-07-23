package io.lettuce.core.failover.api;

import java.time.Duration;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Options for multi-database client behavior.
 * <p>
 * This class contains configuration options that apply at the multi-database level, such as failback behavior. Individual
 * database configurations are managed separately via {@link DatabaseConfig}.
 *
 * @author Ali TAKAVCI
 * @since 7.4
 */
@Experimental
public class MultiDbOptions {

    private final boolean failbackSupported;

    private final Duration failbackCheckInterval;

    private final Duration gracePeriod;

    private final InitializationPolicy initializationPolicy;

    private final Duration delayInBetweenFailoverAttempts;

    private MultiDbOptions(Builder builder) {
        this.failbackSupported = builder.failbackSupported;
        this.failbackCheckInterval = builder.failbackCheckInterval;
        this.gracePeriod = builder.gracePeriod;
        this.initializationPolicy = builder.initializationPolicy;
        this.delayInBetweenFailoverAttempts = builder.delayInBetweenFailoverAttempts;
    }

    public boolean isFailbackSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getFailbackCheckInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InitializationPolicy getInitializationPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getGracePeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getDelayInBetweenFailoverAttempts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MultiDbOptions create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link MultiDbOptions}.
     */
    public static class Builder {

        /**
         * Default interval in milliseconds for checking if failed databases have recovered.
         */
        private static final Duration FAILBACK_CHECK_INTERVAL_DEFAULT = Duration.ofSeconds(120);

        private static final Duration MAX_INTERVAL = Duration.ofMillis(Long.MAX_VALUE);

        /**
         * Default grace period duration.
         */
        private static final Duration GRACE_PERIOD_DEFAULT = Duration.ofSeconds(60);

        /**
         * Default delay between failover attempts when no healthy database is available.
         */
        private static final Duration DELAY_IN_BETWEEN_FAILOVER_ATTEMPTS_DEFAULT = Duration.ofSeconds(12);

        /**
         * Whether automatic failback to higher-priority databases is supported.
         */
        private boolean failbackSupported = true;

        private Duration failbackCheckInterval = FAILBACK_CHECK_INTERVAL_DEFAULT;

        private Duration gracePeriod = GRACE_PERIOD_DEFAULT;

        private InitializationPolicy initializationPolicy = InitializationPolicy.BuiltIn.MAJORITY_AVAILABLE;

        private Duration delayInBetweenFailoverAttempts = DELAY_IN_BETWEEN_FAILOVER_ATTEMPTS_DEFAULT;

        private Builder() {
        }

        public Builder failbackSupported(boolean failbackSupported) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder failbackCheckInterval(Duration failbackCheckInterval) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder gracePeriod(Duration gracePeriod) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder delayInBetweenFailoverAttempts(Duration delayInBetweenFailoverAttempts) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder initializationPolicy(InitializationPolicy initializationPolicy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MultiDbOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
