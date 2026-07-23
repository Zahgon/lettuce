package io.lettuce.core.resource;

import io.lettuce.core.internal.LettuceAssert;
import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.nio.NioDatagramChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Transport infrastructure utility class. This class provides {@link EventLoopGroup} and {@link Channel} classes for TCP socket
 * and domain socket transports.
 *
 * @author Mark Paluch
 * @author Yohei Ueki
 * @since 4.4
 */
public class Transports {

    public static Class<? extends EventLoopGroup> eventLoopGroupClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<? extends Channel> socketChannelClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Class<? extends DatagramChannel> datagramChannelClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Native transport support.
     */
    public static class NativeTransports {

        private static final InternalLogger transportsLogger = InternalLoggerFactory.getInstance(Transports.class);

        // Priority order must match DefaultEventLoopGroupProvider: Epoll > Kqueue > IOUring
        static EventLoopResources RESOURCES = EpollProvider.isAvailable() ? EpollProvider.getResources() : KqueueProvider.isAvailable() ? KqueueProvider.getResources() : IOUringProvider.getResources();

        static boolean isAvailable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static boolean isDomainSocketSupported() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Class<? extends Channel> socketChannelClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static Class<? extends DatagramChannel> datagramChannelClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Class<? extends Channel> domainSocketChannelClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Class<? extends EventLoopGroup> eventLoopGroupClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Class<? extends EventLoopGroup> eventLoopGroupClass(boolean domainSocket) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static void assertDomainSocketAvailable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
