package io.lettuce.core.models.role;

import java.io.Serializable;
import io.lettuce.core.internal.HostAndPort;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Replication partner providing the host and the replication offset.
 *
 * @author Mark Paluch
 * @since 3.0
 */
@SuppressWarnings("serial")
public class ReplicationPartner implements Serializable {

    private HostAndPort host;

    private long replicationOffset;

    public ReplicationPartner() {
    }

    /**
     * Constructs a replication partner.
     *
     * @param host host information, must not be {@code null}
     * @param replicationOffset the replication offset
     */
    public ReplicationPartner(HostAndPort host, long replicationOffset) {
        LettuceAssert.notNull(host, "Host must not be null");
        this.host = host;
        this.replicationOffset = replicationOffset;
    }

    public HostAndPort getHost() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReplicationOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHost(HostAndPort host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReplicationOffset(long replicationOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
