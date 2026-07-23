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
import java.util.concurrent.ThreadFactory;
import io.lettuce.core.internal.LettuceAssert;
import io.netty.channel.Channel;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.MultiThreadIoEventLoopGroup;
import io.netty.channel.kqueue.KQueue;
import io.netty.channel.kqueue.KQueueDatagramChannel;
import io.netty.channel.kqueue.KQueueDomainSocketChannel;
import io.netty.channel.kqueue.KQueueEventLoopGroup;
import io.netty.channel.kqueue.KQueueIoHandler;
import io.netty.channel.kqueue.KQueueSocketChannel;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Wraps and provides kqueue classes. This is to protect the user from {@link ClassNotFoundException}'s caused by the absence of
 * the {@literal netty-transport-native-kqueue} library during runtime. Internal API.
 *
 * @author Mark Paluch
 * @author Yohei Ueki
 * @since 4.4
 */
public class KqueueProvider {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(KqueueProvider.class);

    private static final String KQUEUE_ENABLED_KEY = "io.lettuce.core.kqueue";

    private static final boolean KQUEUE_ENABLED = Boolean.parseBoolean(SystemPropertyUtil.get(KQUEUE_ENABLED_KEY, "true"));

    private static final boolean KQUEUE_AVAILABLE;

    private static final EventLoopResources KQUEUE_RESOURCES;

    static {
        boolean availability;
        try {
            Class.forName("io.netty.channel.kqueue.KQueue");
            availability = KQueue.isAvailable();
        } catch (ClassNotFoundException e) {
            availability = false;
        }
        KQUEUE_AVAILABLE = availability;
        if (KQUEUE_AVAILABLE) {
            logger.debug("Starting with kqueue library");
            KQUEUE_RESOURCES = new EventLoopResourcesWrapper(KqueueResources.INSTANCE, KqueueProvider::checkForKqueueLibrary);
        } else {
            logger.debug("Starting without optional kqueue library");
            KQUEUE_RESOURCES = new EventLoopResourcesWrapper(UnavailableResources.INSTANCE, KqueueProvider::checkForKqueueLibrary);
        }
    }

    public static boolean isAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void checkForKqueueLibrary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EventLoopResources getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link EventLoopResources} for unavailable Kqueue.
     */
    enum UnavailableKqueueResources implements EventLoopResources {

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
        public SocketAddress newSocketAddress(String socketPath) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<? extends DatagramChannel> datagramChannelClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * {@link EventLoopResources} for available kqueue.
     */
    enum KqueueResources implements EventLoopResources {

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
        public Class<? extends DatagramChannel> datagramChannelClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Class<? extends Channel> domainSocketChannelClass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public SocketAddress newSocketAddress(String socketPath) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
