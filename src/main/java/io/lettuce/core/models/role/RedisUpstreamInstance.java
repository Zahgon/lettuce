package io.lettuce.core.models.role;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Represents a upstream instance.
 *
 * @author Mark Paluch
 * @since 6.0
 */
@SuppressWarnings("serial")
public class RedisUpstreamInstance implements RedisInstance, Serializable {

    private long replicationOffset;

    private List<ReplicationPartner> replicas = Collections.emptyList();

    public RedisUpstreamInstance() {
    }

    /**
     * Constructs a {@link RedisUpstreamInstance}
     *
     * @param replicationOffset the replication offset
     * @param replicas list of replicas, must not be {@code null} but may be empty
     */
    public RedisUpstreamInstance(long replicationOffset, List<ReplicationPartner> replicas) {
        LettuceAssert.notNull(replicas, "Replicas must not be null");
        this.replicationOffset = replicationOffset;
        this.replicas = replicas;
    }

    @Override
    public Role getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReplicationOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public List<ReplicationPartner> getSlaves() {
        return getReplicas();
    }

    public List<ReplicationPartner> getReplicas() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReplicationOffset(long replicationOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public void setSlaves(List<ReplicationPartner> replicas) {
        setReplicas(replicas);
    }

    public void setReplicas(List<ReplicationPartner> replicas) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
