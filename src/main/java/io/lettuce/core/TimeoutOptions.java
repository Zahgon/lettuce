package io.lettuce.core;

import java.io.Serializable;
import java.time.Duration;
import java.util.concurrent.TimeUnit;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.RedisCommand;

/**
 * Options for command timeouts. These options configure how and whether commands time out once they were dispatched. Command
 * timeout begins:
 * <ul>
 * <li>When the command is sent successfully to the transport</li>
 * <li>Queued while the connection was inactive</li>
 * </ul>
 *
 * The timeout is canceled upon command completion/cancellation. Timeouts are not tied to a specific API and expire commands
 * regardless of the synchronization method provided by the API that was used to enqueue the command.
 *
 * @author Mark Paluch
 * @since 5.1
 */
@SuppressWarnings("serial")
public class TimeoutOptions implements Serializable {

    public static final Duration DISABLED_TIMEOUT = Duration.ZERO.minusSeconds(1);

    public static final boolean DEFAULT_TIMEOUT_COMMANDS = false;

    public static final Duration DEFAULT_RELAXED_TIMEOUT = Duration.ofSeconds(10);

    private final boolean timeoutCommands;

    private final boolean applyConnectionTimeout;

    private final Duration relaxedTimeout;

    private final TimeoutSource source;

    private TimeoutOptions(boolean timeoutCommands, boolean applyConnectionTimeout, TimeoutSource source, Duration relaxedTimeout) {
        this.timeoutCommands = timeoutCommands;
        this.applyConnectionTimeout = applyConnectionTimeout;
        this.relaxedTimeout = relaxedTimeout;
        this.source = source;
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeoutOptions create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeoutOptions enabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TimeoutOptions enabled(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link TimeoutOptions}.
     */
    public static class Builder {

        private boolean timeoutCommands = DEFAULT_TIMEOUT_COMMANDS;

        private boolean applyConnectionTimeout = false;

        private Duration relaxedTimeout = DEFAULT_RELAXED_TIMEOUT;

        private TimeoutSource source;

        public Builder timeoutCommands() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder timeoutCommands(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder relaxedTimeoutsDuringMaintenance(Duration duration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder fixedTimeout(Duration duration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder connectionTimeout() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder timeoutSource(TimeoutSource source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TimeoutOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public boolean isTimeoutCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isApplyConnectionTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getRelaxedTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeoutSource getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class DefaultTimeoutSource extends TimeoutSource {

        private final long timeout = -1;

        @Override
        public long getTimeout(RedisCommand<?, ?, ?> command) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class FixedTimeoutSource extends TimeoutSource {

        private final long timeout;

        private final TimeUnit timeUnit;

        FixedTimeoutSource(long timeout, TimeUnit timeUnit) {
            this.timeout = timeout;
            this.timeUnit = timeUnit;
        }

        @Override
        public long getTimeout(RedisCommand<?, ?, ?> command) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public TimeUnit getTimeUnit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Source for the actual timeout to expire a particular {@link RedisCommand}.
     */
    public static abstract class TimeoutSource {

        /**
         * Obtains the timeout for a {@link RedisCommand}. All timeouts must be specified in {@link #getTimeUnit()}. Values
         * greater zero will timeout the command. Values less or equal to zero do not timeout the command.
         * <p>
         * {@code command} may be null if a timeout is required but the command is not yet known, e.g. when the timeout is
         * required but a connect did not finish yet.
         *
         * @param command can be {@code null}.
         * @return the timeout value. Zero disables the timeout. A value of {@code -1} applies the default timeout configured on
         *         the connection.
         */
        public abstract long getTimeout(RedisCommand<?, ?, ?> command);

        public TimeUnit getTimeUnit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
