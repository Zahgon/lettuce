package io.lettuce.core.tracing;

import java.net.InetSocketAddress;
import java.net.SocketAddress;

/**
 * {@link Tracing.Endpoint} based on a {@link SocketAddress}.
 *
 * @author Mark Paluch
 * @since 6.3
 */
class SocketAddressEndpoint implements Tracing.Endpoint {

    private final SocketAddress socketAddress;

    public SocketAddressEndpoint(SocketAddress socketAddress) {
        this.socketAddress = socketAddress;
    }

    public SocketAddress getSocketAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
