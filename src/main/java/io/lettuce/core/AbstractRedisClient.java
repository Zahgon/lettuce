/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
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
package io.lettuce.core;

import java.io.Closeable;
import java.net.SocketAddress;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import io.lettuce.core.MaintNotificationsConfig.EndpointTypeSource;
import io.lettuce.core.api.BaseRedisClient;
import reactor.core.publisher.Mono;
import io.lettuce.core.event.command.CommandListener;
import io.lettuce.core.event.connection.ConnectEvent;
import io.lettuce.core.event.connection.ConnectionCreatedEvent;
import io.lettuce.core.event.jfr.EventRecorder;
import io.lettuce.core.internal.AsyncCloseable;
import io.lettuce.core.internal.Exceptions;
import io.lettuce.core.internal.Futures;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceStrings;
import io.lettuce.core.protocol.ConnectionWatchdog;
import io.lettuce.core.protocol.RedisHandshakeHandler;
import io.lettuce.core.resource.ClientResources;
import io.lettuce.core.resource.DefaultClientResources;
import io.lettuce.core.resource.Transports;
import io.lettuce.core.resource.Transports.NativeTransports;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.group.ChannelGroup;
import io.netty.channel.group.DefaultChannelGroup;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.concurrent.Future;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Base Redis client. This class holds the netty infrastructure, {@link ClientOptions} and the basic connection procedure. This
 * class creates different Netty {@link EventLoopGroup}s depending on the {@link NativeTransports} used.
 * <p>
 * You can set the number of threads by using the {@link ClientResources} configuration. For more details, check the
 * documentation of the {@link DefaultClientResources} class.
 * </p>
 *
 * @author Mark Paluch
 * @author Jongyeol Choi
 * @author Poorva Gokhale
 * @author Tihomir Mateev
 * @since 3.0
 * @see ClientResources
 * @see DefaultClientResources
 */
public abstract class AbstractRedisClient implements BaseRedisClient {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractRedisClient.class);

    private static final int EVENTLOOP_ACQ_INACTIVE = 0;

    private static final int EVENTLOOP_ACQ_ACTIVE = 1;

    private final AtomicInteger eventLoopGroupCas = new AtomicInteger();

    protected final ConnectionEvents connectionEvents = new ConnectionEvents();

    protected final Set<Closeable> closeableResources = ConcurrentHashMap.newKeySet();

    protected final ChannelGroup channels;

    private final ClientResources clientResources;

    private final List<CommandListener> commandListeners = new ArrayList<>();

    private final Map<Class<? extends EventLoopGroup>, EventLoopGroup> eventLoopGroups = new ConcurrentHashMap<>(2);

    private final boolean sharedResources;

    private final AtomicBoolean shutdown = new AtomicBoolean();

    private volatile ClientOptions clientOptions = ClientOptions.create();

    /**
     * Create a new instance with client resources.
     *
     * @param clientResources the client resources. If {@code null}, the client will create a new dedicated instance of client
     *        resources and keep track of them.
     */
    protected AbstractRedisClient(ClientResources clientResources) {
        if (clientResources == null) {
            this.sharedResources = false;
            this.clientResources = DefaultClientResources.create();
        } else {
            this.sharedResources = true;
            this.clientResources = clientResources;
        }
        this.channels = new DefaultChannelGroup(this.clientResources.eventExecutorGroup().next());
    }

    protected int getChannelCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClientOptions getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setOptions(ClientOptions clientOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClientResources getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected int getResourceCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(RedisConnectionStateListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(RedisConnectionStateListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(CommandListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(CommandListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<CommandListener> getCommandListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void connectionBuilder(Mono<SocketAddress> socketAddressSupplier, ConnectionBuilder connectionBuilder, RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void connectionBuilder(Mono<SocketAddress> socketAddressSupplier, ConnectionBuilder connectionBuilder, ConnectionEvents connectionEvents, RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void channelType(ConnectionBuilder connectionBuilder, ConnectionPoint connectionPoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private EventLoopGroup getEventLoopGroup(Class<? extends EventLoopGroup> eventLoopGroupClass) {
        for (; ; ) {
            if (!eventLoopGroupCas.compareAndSet(EVENTLOOP_ACQ_INACTIVE, EVENTLOOP_ACQ_ACTIVE)) {
                continue;
            }
            try {
                return eventLoopGroups.computeIfAbsent(eventLoopGroupClass, it -> clientResources.eventLoopGroupProvider().allocate(it));
            } finally {
                eventLoopGroupCas.set(EVENTLOOP_ACQ_INACTIVE);
            }
        }
    }

    protected <T> T getConnection(ConnectionFuture<T> connectionFuture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> T getConnection(CompletableFuture<T> connectionFuture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected <K, V, T extends RedisChannelHandler<K, V>> ConnectionFuture<T> initializeChannelAsync(ConnectionBuilder connectionBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void initializeChannelAsync0(ConnectionBuilder connectionBuilder, CompletableFuture<Channel> channelReadyFuture, SocketAddress redisAddress) {
        logger.debug("Connecting to Redis at {}", redisAddress);
        Bootstrap redisBootstrap = connectionBuilder.bootstrap();
        ChannelInitializer<Channel> initializer = connectionBuilder.build(redisAddress);
        redisBootstrap.handler(initializer);
        clientResources.nettyCustomizer().afterBootstrapInitialized(redisBootstrap);
        ChannelFuture connectFuture = redisBootstrap.connect(redisAddress);
        channelReadyFuture.whenComplete((c, t) -> {
            if (t instanceof CancellationException) {
                connectFuture.cancel(true);
            }
        });
        connectFuture.addListener(future -> {
            Channel channel = connectFuture.channel();
            if (!future.isSuccess()) {
                Throwable cause = future.cause();
                Throwable detail = channel.attr(ConnectionBuilder.INIT_FAILURE).get();
                if (detail != null) {
                    detail.addSuppressed(cause);
                    cause = detail;
                }
                logger.debug("Connecting to Redis at {}: {}", redisAddress, cause);
                connectionBuilder.endpoint().initialState();
                channelReadyFuture.completeExceptionally(cause);
                return;
            }
            RedisHandshakeHandler handshakeHandler = channel.pipeline().get(RedisHandshakeHandler.class);
            if (handshakeHandler == null) {
                channelReadyFuture.completeExceptionally(new IllegalStateException("RedisHandshakeHandler not registered"));
                return;
            }
            handshakeHandler.channelInitialized().whenComplete((success, throwable) -> {
                if (throwable == null) {
                    logger.debug("Connecting to Redis at {}: Success", redisAddress);
                    RedisChannelHandler<?, ?> connection = connectionBuilder.connection();
                    connection.registerCloseables(closeableResources, connection);
                    channelReadyFuture.complete(channel);
                    return;
                }
                logger.debug("Connecting to Redis at {}, initialization: {}", redisAddress, throwable);
                connectionBuilder.endpoint().initialState();
                channelReadyFuture.completeExceptionally(throwable);
            });
        });
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown(Duration quietPeriod, Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown(long quietPeriod, long timeout, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> shutdownAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> shutdownAsync(long quietPeriod, long timeout, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CompletableFuture<Void> closeResources() {
        List<CompletionStage<Void>> closeFutures = new ArrayList<>();
        List<Closeable> closeableResources = new ArrayList<>(this.closeableResources);
        for (Closeable closeableResource : closeableResources) {
            if (closeableResource instanceof AsyncCloseable) {
                closeFutures.add(((AsyncCloseable) closeableResource).closeAsync());
            } else {
                try {
                    closeableResource.close();
                } catch (Exception e) {
                    logger.debug("Exception on Close: " + e.getMessage(), e);
                }
            }
            this.closeableResources.remove(closeableResource);
        }
        for (Channel c : channels.toArray(new Channel[0])) {
            if (c == null) {
                continue;
            }
            ChannelPipeline pipeline = c.pipeline();
            ConnectionWatchdog commandHandler = pipeline.get(ConnectionWatchdog.class);
            if (commandHandler != null) {
                commandHandler.setListenOnChannelInactive(false);
            }
        }
        try {
            closeFutures.add(Futures.toCompletionStage(channels.close()));
        } catch (Exception e) {
            logger.debug("Cannot close channels", e);
        }
        return Futures.allOf(closeFutures);
    }

    private CompletableFuture<Void> closeClientResources(long quietPeriod, long timeout, TimeUnit timeUnit) {
        List<CompletionStage<?>> groupCloseFutures = new ArrayList<>();
        if (!sharedResources) {
            Future<?> groupCloseFuture = clientResources.shutdown(quietPeriod, timeout, timeUnit);
            groupCloseFutures.add(Futures.toCompletionStage(groupCloseFuture));
        } else {
            for (EventLoopGroup eventExecutors : eventLoopGroups.values()) {
                Future<?> groupCloseFuture = clientResources.eventLoopGroupProvider().release(eventExecutors, quietPeriod, timeout, timeUnit);
                groupCloseFutures.add(Futures.toCompletionStage(groupCloseFuture));
            }
        }
        return Futures.allOf(groupCloseFutures);
    }

    protected RedisHandshake createHandshake(ConnectionState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
