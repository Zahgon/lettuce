/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.resource;

import java.net.SocketOption;
import java.time.Duration;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.socket.nio.NioChannelOption;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import jdk.net.ExtendedSocketOptions;

/**
 * Utility class to determine if extended TCP keep-alive options are supported on the current platform and to apply them.
 * <p>
 * Extended keep-alive options (TCP_KEEPIDLE, TCP_KEEPINTVL, TCP_KEEPCNT) are supported on:
 * <ul>
 * <li>Linux with io_uring transport</li>
 * <li>Linux with epoll transport</li>
 * <li>NIO transport with Java 11+ (except on macOS/kqueue)</li>
 * </ul>
 * <p>
 * macOS (kqueue) does not support per-socket extended keep-alive options.
 *
 * @author Aleksandar Todorov
 * @since 7.5
 */
public class ExtendedKeepAliveSupport {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(ExtendedKeepAliveSupport.class);

    private static final boolean EXTENDED_KEEPALIVE_SUPPORTED;

    static {
        // Extended keep-alive is supported if:
        // 1. io_uring is available (Linux), OR
        // 2. epoll is available (Linux), OR
        // 3. NIO extended options are available AND kqueue is NOT available (not macOS)
        EXTENDED_KEEPALIVE_SUPPORTED = IOUringProvider.isAvailable() || EpollProvider.isAvailable() || (ExtendedNioSocketOptions.isAvailable() && !KqueueProvider.isAvailable());
    }

    public static boolean isSupported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean applyKeepAlive(Bootstrap bootstrap, int count, Duration idle, Duration interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ExtendedKeepAliveSupport() {
        // Utility class
    }

    /**
     * Utility to support Java 11 {@link ExtendedSocketOptions extended keepalive options}.
     */
    @SuppressWarnings("unchecked")
    static class ExtendedNioSocketOptions {

        private static final SocketOption<Integer> TCP_KEEPCOUNT;

        private static final SocketOption<Integer> TCP_KEEPIDLE;

        private static final SocketOption<Integer> TCP_KEEPINTERVAL;

        static {
            SocketOption<Integer> keepCount = null;
            SocketOption<Integer> keepIdle = null;
            SocketOption<Integer> keepInterval = null;
            try {
                keepCount = (SocketOption<Integer>) ExtendedSocketOptions.class.getDeclaredField("TCP_KEEPCOUNT").get(null);
                keepIdle = (SocketOption<Integer>) ExtendedSocketOptions.class.getDeclaredField("TCP_KEEPIDLE").get(null);
                keepInterval = (SocketOption<Integer>) ExtendedSocketOptions.class.getDeclaredField("TCP_KEEPINTERVAL").get(null);
            } catch (ReflectiveOperationException e) {
                logger.trace("Cannot extract ExtendedSocketOptions for KeepAlive", e);
            }
            TCP_KEEPCOUNT = keepCount;
            TCP_KEEPIDLE = keepIdle;
            TCP_KEEPINTERVAL = keepInterval;
        }

        static boolean isAvailable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static void applyKeepAlive(Bootstrap bootstrap, int count, Duration idle, Duration interval) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
