package io.lettuce.core.resource;

import java.net.SocketAddress;
import java.util.concurrent.ThreadFactory;
import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.socket.DatagramChannel;
import io.netty.util.concurrent.EventExecutorGroup;

/**
 * Unavailable {@link EventLoopResources}.
 *
 * @author Mark Paluch
 */
enum UnavailableResources implements EventLoopResources {

    INSTANCE;

    @Override
    public boolean matches(Class<? extends EventExecutorGroup> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<? extends EventLoopGroup> eventLoopGroupClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventLoopGroup newEventLoopGroup(int nThreads, ThreadFactory threadFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<? extends Channel> socketChannelClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<? extends Channel> domainSocketChannelClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<? extends DatagramChannel> datagramChannelClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SocketAddress newSocketAddress(String socketPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
