/*
 * Copyright 2019-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 *
 * This file contains contributions from third-party contributors
 * licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.lettuce.core.resource;

import java.net.SocketAddress;
import java.time.Duration;
import java.util.concurrent.ThreadFactory;
import io.lettuce.core.internal.LettuceAssert;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.MultiThreadIoEventLoopGroup;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.channel.uring.IoUring;
import io.netty.channel.uring.IoUringChannelOption;
import io.netty.channel.uring.IoUringDatagramChannel;
import io.netty.channel.uring.IoUringIoHandler;
import io.netty.channel.uring.IoUringSocketChannel;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Wraps and provides io_uring classes. This is to protect the user from {@link ClassNotFoundException}'s caused by the absence
 * of the {@literal netty-transport-native-io_uring} library during runtime. Internal API.
 *
 * @author Mark Paluch
 * @since 6.1
 */
public class IOUringProvider {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(IOUringProvider.class);

    private static final String IOURING_ENABLED_KEY = "io.lettuce.core.iouring";

    private static final boolean IOURING_ENABLED = Boolean.parseBoolean(SystemPropertyUtil.get(IOURING_ENABLED_KEY, "true"));

    private static final boolean IOURING_AVAILABLE;

    private static final EventLoopResources IOURING_RESOURCES;

    static {
        boolean availability;
        try {
            Class.forName("io.netty.channel.uring.IoUring");
            availability = IoUring.isAvailable();
        } catch (ClassNotFoundException e) {
            availability = false;
        }
        IOURING_AVAILABLE = availability;
        if (IOURING_AVAILABLE) {
            logger.debug("Starting with io_uring library");
            IOURING_RESOURCES = new EventLoopResourcesWrapper(IOUringResources.INSTANCE, IOUringProvider::checkForIOUringLibrary);
        } else {
            logger.debug("Starting without optional io_uring library");
            IOURING_RESOURCES = new EventLoopResourcesWrapper(UnavailableResources.INSTANCE, IOUringProvider::checkForIOUringLibrary);
        }
    }

    public static boolean isAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void checkForIOUringLibrary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EventLoopResources getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyKeepAlive(Bootstrap bootstrap, int count, Duration idle, Duration interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void applyTcpUserTimeout(Bootstrap bootstrap, Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link EventLoopResources} for available io_uring.
     */
    enum IOUringResources implements EventLoopResources {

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
}
