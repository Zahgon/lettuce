package io.lettuce.core.cluster.event;

import java.util.Collections;
import java.util.List;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.event.Event;

/**
 * Signals a discovered cluster topology change. The event carries the view {@link #before()} and {@link #after} the change.
 *
 * @author Mark Paluch
 * @since 3.4
 */
public class ClusterTopologyChangedEvent implements Event {

    private final List<RedisClusterNode> before;

    private final List<RedisClusterNode> after;

    /**
     * Creates a new {@link ClusterTopologyChangedEvent}.
     *
     * @param before the cluster topology view before the topology changed, must not be {@code null}
     * @param after the cluster topology view after the topology changed, must not be {@code null}
     */
    public ClusterTopologyChangedEvent(List<RedisClusterNode> before, List<RedisClusterNode> after) {
        this.before = Collections.unmodifiableList(before);
        this.after = Collections.unmodifiableList(after);
    }

    public List<RedisClusterNode> before() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RedisClusterNode> after() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
