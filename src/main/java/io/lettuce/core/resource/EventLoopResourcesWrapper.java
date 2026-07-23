package io.lettuce.core.resource;

import java.net.SocketAddress;
import java.util.concurrent.ThreadFactory;
import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.socket.DatagramChannel;
import io.netty.util.concurrent.EventExecutorGroup;

/**
 * Wrapper for {@link EventLoopResources} that applies a {@link Runnable verification} before calling the delegate method.
 *
 * @author Mark Paluch
 */
class EventLoopResourcesWrapper implements EventLoopResources {

    private final EventLoopResources delegate;

    private final Runnable verifier;

    EventLoopResourcesWrapper(EventLoopResources delegate, Runnable verifier) {
        this.delegate = delegate;
        this.verifier = verifier;
    }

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
