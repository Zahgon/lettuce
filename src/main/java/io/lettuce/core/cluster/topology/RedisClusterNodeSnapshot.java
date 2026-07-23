package io.lettuce.core.cluster.topology;

import io.lettuce.core.cluster.models.partitions.RedisClusterNode;

/**
 * @author Mark Paluch
 */
@SuppressWarnings("serial")
class RedisClusterNodeSnapshot extends RedisClusterNode {

    private Long latencyNs;

    private Integer connectedClients;

    public RedisClusterNodeSnapshot() {
    }

    public RedisClusterNodeSnapshot(RedisClusterNode redisClusterNode) {
        super(redisClusterNode);
    }

    Long getLatencyNs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setLatencyNs(Long latencyNs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Integer getConnectedClients() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setConnectedClients(Integer connectedClients) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
