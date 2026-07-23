package io.lettuce.core.models.role;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Redis sentinel instance.
 *
 * @author Mark Paluch
 * @since 3.0
 */
@SuppressWarnings("serial")
public class RedisSentinelInstance implements RedisInstance, Serializable {

    private List<String> monitoredMasters = Collections.emptyList();

    public RedisSentinelInstance() {
    }

    /**
     * Constructs a {@link RedisSentinelInstance}
     *
     * @param monitoredMasters list of monitored masters, must not be {@code null} but may be empty
     */
    public RedisSentinelInstance(List<String> monitoredMasters) {
        LettuceAssert.notNull(monitoredMasters, "List of monitoredMasters must not be null");
        this.monitoredMasters = monitoredMasters;
    }

    @Override
    public Role getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getMonitoredMasters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMonitoredMasters(List<String> monitoredMasters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
