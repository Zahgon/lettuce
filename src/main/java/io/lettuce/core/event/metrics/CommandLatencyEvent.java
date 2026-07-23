package io.lettuce.core.event.metrics;

import java.util.Map;
import io.lettuce.core.event.Event;
import io.lettuce.core.metrics.CommandLatencyId;
import io.lettuce.core.metrics.CommandMetrics;

/**
 * Event that transports command latency metrics. This event carries latencies for multiple commands and connections.
 *
 * @author Mark Paluch
 */
public class CommandLatencyEvent implements Event {

    private final Map<CommandLatencyId, CommandMetrics> latencies;

    public CommandLatencyEvent(Map<CommandLatencyId, CommandMetrics> latencies) {
        this.latencies = latencies;
    }

    public Map<CommandLatencyId, CommandMetrics> getLatencies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
