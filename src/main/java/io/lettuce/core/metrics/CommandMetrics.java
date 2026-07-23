package io.lettuce.core.metrics;

import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Latency metrics for commands. This class provides the count, time unit and firstResponse/completion latencies.
 *
 * @author Mark Paluch
 */
public class CommandMetrics {

    private final long count;

    private final TimeUnit timeUnit;

    private final CommandLatency firstResponse;

    private final CommandLatency completion;

    public CommandMetrics(long count, TimeUnit timeUnit, CommandLatency firstResponse, CommandLatency completion) {
        this.count = count;
        this.timeUnit = timeUnit;
        this.firstResponse = firstResponse;
        this.completion = completion;
    }

    public long getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeUnit getTimeUnit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandLatency getFirstResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandLatency getCompletion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class CommandLatency {

        private final long min;

        private final long max;

        private final Map<Double, Long> percentiles;

        public CommandLatency(long min, long max, Map<Double, Long> percentiles) {
            this.min = min;
            this.max = max;
            this.percentiles = percentiles;
        }

        public long getMin() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getMax() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Map<Double, Long> getPercentiles() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
