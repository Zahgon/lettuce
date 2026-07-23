package io.lettuce.core.tracing;

import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.tracing.Tracing.Endpoint;
import io.micrometer.observation.Observation;
import io.micrometer.observation.transport.Kind;
import io.micrometer.observation.transport.SenderContext;

/**
 * Micrometer {@link Observation.Context} holding Lettuce contextual details.
 *
 * @author Mark Paluch
 * @since 6.3
 */
public class LettuceObservationContext extends SenderContext<Object> {

    private volatile RedisCommand<?, ?, ?> command;

    private volatile Endpoint endpoint;

    /**
     * Create a new {@code LettuceObservationContext} given the {@code serviceName}.
     *
     * @param serviceName service name.
     */
    public LettuceObservationContext(String serviceName) {
        super((carrier, key, value) -> {
        }, Kind.CLIENT);
        setRemoteServiceName(serviceName);
    }

    public RedisCommand<?, ?, ?> getRequiredCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCommand(RedisCommand<?, ?, ?> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Endpoint getRequiredEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setEndpoint(Endpoint endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
