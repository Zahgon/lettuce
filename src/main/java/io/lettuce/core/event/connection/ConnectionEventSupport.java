package io.lettuce.core.event.connection;

import java.net.SocketAddress;
import io.lettuce.core.internal.LettuceAssert;

/**
 * @author Mark Paluch
 * @since 3.4
 */
abstract class ConnectionEventSupport implements ConnectionEvent {

    private final String redisUri;

    private final String epId;

    private final String channelId;

    private final SocketAddress local;

    private final SocketAddress remote;

    ConnectionEventSupport(SocketAddress local, SocketAddress remote) {
        this(null, null, null, local, remote);
    }

    ConnectionEventSupport(String redisUri, String epId, String channelId, SocketAddress local, SocketAddress remote) {
        LettuceAssert.notNull(local, "Local must not be null");
        LettuceAssert.notNull(remote, "Remote must not be null");
        this.redisUri = redisUri;
        this.epId = epId;
        this.channelId = channelId;
        this.local = local;
        this.remote = remote;
    }

    public SocketAddress localAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SocketAddress remoteAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getRedisUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getEpId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getChannelId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
