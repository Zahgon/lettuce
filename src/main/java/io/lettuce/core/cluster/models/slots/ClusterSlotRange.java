package io.lettuce.core.cluster.models.slots;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import io.lettuce.core.RedisURI;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.internal.HostAndPort;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Represents a range of slots together with its master and replicas.
 *
 * @author Mark Paluch
 * @since 3.0
 */
@SuppressWarnings("serial")
public class ClusterSlotRange implements Serializable {

    private int from;

    private int to;

    private RedisClusterNode upstream;

    private List<RedisClusterNode> replicaNodes = Collections.emptyList();

    public ClusterSlotRange() {
    }

    /**
     * Constructs a {@link ClusterSlotRange}
     *
     * @param from from slot
     * @param to to slot
     * @param upstream master for the slots, may be {@code null}
     * @param replicaNodes list of replicas must not be {@code null} but may be empty
     */
    public ClusterSlotRange(int from, int to, RedisClusterNode upstream, List<RedisClusterNode> replicaNodes) {
        LettuceAssert.notNull(upstream, "Upstream must not be null");
        LettuceAssert.notNull(replicaNodes, "ReplicaNodes must not be null");
        this.from = from;
        this.to = to;
        this.upstream = upstream;
        this.replicaNodes = replicaNodes;
    }

    private RedisClusterNode toRedisClusterNode(HostAndPort hostAndPort, String slaveOf, Set<RedisClusterNode.NodeFlag> flags) {
        int port = hostAndPort.hasPort() ? hostAndPort.getPort() : RedisURI.DEFAULT_REDIS_PORT;
        RedisClusterNode redisClusterNode = new RedisClusterNode();
        redisClusterNode.setUri(RedisURI.create(hostAndPort.getHostText(), port));
        redisClusterNode.setSlaveOf(slaveOf);
        redisClusterNode.setFlags(flags);
        return redisClusterNode;
    }

    private List<RedisClusterNode> toRedisClusterNodes(List<HostAndPort> hostAndPorts, String slaveOf, Set<RedisClusterNode.NodeFlag> flags) {
        List<RedisClusterNode> result = new ArrayList<>();
        for (HostAndPort hostAndPort : hostAndPorts) {
            result.add(toRedisClusterNode(hostAndPort, slaveOf, flags));
        }
        return result;
    }

    public int getFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisClusterNode getUpstream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpstream(RedisClusterNode upstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public List<RedisClusterNode> getSlaveNodes() {
        return replicaNodes;
    }

    @Deprecated
    public void setSlaveNodes(List<RedisClusterNode> slaveNodes) {
        this.replicaNodes = slaveNodes;
    }

    public List<RedisClusterNode> getReplicaNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReplicaNodes(List<RedisClusterNode> replicaNodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFrom(int from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTo(int to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
