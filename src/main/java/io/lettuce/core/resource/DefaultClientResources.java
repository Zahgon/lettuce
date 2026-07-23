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
package io.lettuce.core.resource;

import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import io.lettuce.core.event.DefaultEventBus;
import io.lettuce.core.event.DefaultEventPublisherOptions;
import io.lettuce.core.event.EventBus;
import io.lettuce.core.event.EventPublisherOptions;
import io.lettuce.core.event.metrics.DefaultCommandLatencyEventPublisher;
import io.lettuce.core.event.metrics.MetricEventPublisher;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceLists;
import io.lettuce.core.metrics.CommandLatencyCollector;
import io.lettuce.core.metrics.CommandLatencyCollectorOptions;
import io.lettuce.core.metrics.CommandLatencyRecorder;
import io.lettuce.core.metrics.DefaultCommandLatencyCollector;
import io.lettuce.core.metrics.DefaultCommandLatencyCollectorOptions;
import io.lettuce.core.metrics.MetricCollector;
import io.lettuce.core.resource.Delay.StatefulDelay;
import io.lettuce.core.tracing.Tracing;
import io.netty.channel.socket.SocketChannel;
import io.netty.resolver.AddressResolverGroup;
import io.netty.resolver.dns.DefaultDnsCache;
import io.netty.resolver.dns.DefaultDnsCnameCache;
import io.netty.resolver.dns.DnsAddressResolverGroup;
import io.netty.resolver.dns.DnsNameResolverBuilder;
import io.netty.util.HashedWheelTimer;
import io.netty.util.Timer;
import io.netty.util.concurrent.DefaultEventExecutorGroup;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.ImmediateEventExecutor;
import io.netty.util.concurrent.PromiseCombiner;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import reactor.core.scheduler.Schedulers;

/**
 * Default instance of the client resources.
 * <p>
 * The {@link DefaultClientResources} instance is stateful, you have to shutdown the instance if you're no longer using it.
 * </p>
 * {@link DefaultClientResources} allow to configure:
 * <ul>
 * <li>a {@code addressResolverGroup} that is a provided instance of {@link AddressResolverGroup}.</li>
 * <li>a {@code commandLatencyRecorder} which is a provided instance of {@link io.lettuce.core.metrics.CommandLatencyRecorder}
 * <li>a {@code dnsResolver} which is a provided instance of {@link DnsResolver}.</li>
 * <li>an {@code eventBus} which is a provided instance of {@link EventBus}.</li> .</li>
 * <li>the {@code ioThreadPoolSize}, alternatively</li>
 * <li>a {@code eventLoopGroupProvider} which is a provided instance of {@link EventLoopGroupProvider}. Higher precedence than
 * {@code ioThreadPoolSize}.</li>
 * <li>computationThreadPoolSize</li>
 * <li>a {@code eventExecutorGroup} which is a provided instance of {@link EventExecutorGroup}. Higher precedence than
 * {@code computationThreadPoolSize}.</li>
 * <li>a {@code nettyCustomizer} that is a provided instance of {@link NettyCustomizer}.</li>
 * <li>a {@code socketAddressResolver} which is a provided instance of {@link SocketAddressResolver}.</li>
 * <li>a {@code threadFactoryProvider} to provide a {@link java.util.concurrent.ThreadFactory} for default timer, event loop and
 * event executor instances.</li>
 * <li>a {@code timer} that is a provided instance of {@link io.netty.util.HashedWheelTimer}.</li>
 * <li>a {@code tracing} that is a provided instance of {@link Tracing}.</li>
 * </ul>
 *
 * @author Mark Paluch
 * @author Yohei Ueki
 * @author Euiyoung Nam
 * @author Hari Mani
 * @since 3.4
 */
public class DefaultClientResources implements ClientResources {

    protected static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultClientResources.class);

    /**
     * Minimum number of I/O threads.
     */
    public static final int MIN_IO_THREADS = 2;

    /**
     * Minimum number of computation threads.
     */
    public static final int MIN_COMPUTATION_THREADS = 2;

    public static final int DEFAULT_IO_THREADS;

    public static final int DEFAULT_COMPUTATION_THREADS;

    /**
     * Default delay {@link Supplier} for {@link Delay#exponential()} delay.
     */
    public static final Supplier<Delay> DEFAULT_RECONNECT_DELAY = Delay::exponential;

    /**
     * Default (no-op) {@link NettyCustomizer}.
     */
    public static final NettyCustomizer DEFAULT_NETTY_CUSTOMIZER = DefaultNettyCustomizer.INSTANCE;

    /**
     * Default {@link AddressResolverGroup}.
     */
    public static final AddressResolverGroup<?> DEFAULT_ADDRESS_RESOLVER_GROUP = new DnsAddressResolverGroup(new DnsNameResolverBuilder().datagramChannelType(Transports.datagramChannelClass()).socketChannelType(Transports.socketChannelClass().asSubclass(SocketChannel.class)).cnameCache(new DefaultDnsCnameCache()).resolveCache(new DefaultDnsCache()));

    static {
        int threads = Math.max(1, SystemPropertyUtil.getInt("io.netty.eventLoopThreads", Math.max(MIN_IO_THREADS, Runtime.getRuntime().availableProcessors())));
        DEFAULT_IO_THREADS = threads;
        DEFAULT_COMPUTATION_THREADS = threads;
        if (logger.isDebugEnabled()) {
            logger.debug("-Dio.netty.eventLoopThreads: {}", threads);
        }
    }

    private final AddressResolverGroup<?> addressResolverGroup;

    private final CommandLatencyRecorder commandLatencyRecorder;

    private final boolean sharedCommandLatencyRecorder;

    private final EventPublisherOptions commandLatencyPublisherOptions;

    private final EventBus eventBus;

    private final boolean sharedEventLoopGroupProvider;

    private final EventLoopGroupProvider eventLoopGroupProvider;

    private final boolean sharedEventExecutor;

    private final EventExecutorGroup eventExecutorGroup;

    private final MetricEventPublisher metricEventPublisher;

    private final NettyCustomizer nettyCustomizer;

    private final Supplier<Delay> reconnectDelay;

    private final SocketAddressResolver socketAddressResolver;

    private final ThreadFactoryProvider threadFactoryProvider;

    private final Timer timer;

    private final boolean sharedTimer;

    private final Tracing tracing;

    private volatile boolean shutdownCalled = false;

    private volatile boolean shutdownCheck = true;

    protected DefaultClientResources(Builder builder) {
        addressResolverGroup = builder.addressResolverGroup;
        threadFactoryProvider = builder.threadFactoryProvider;
        if (builder.eventLoopGroupProvider == null) {
            int ioThreadPoolSize = builder.ioThreadPoolSize;
            if (ioThreadPoolSize < MIN_IO_THREADS) {
                logger.info("ioThreadPoolSize is less than {} ({}), setting to: {}", MIN_IO_THREADS, ioThreadPoolSize, MIN_IO_THREADS);
                ioThreadPoolSize = MIN_IO_THREADS;
            }
            this.sharedEventLoopGroupProvider = false;
            this.eventLoopGroupProvider = new DefaultEventLoopGroupProvider(ioThreadPoolSize, threadFactoryProvider);
        } else {
            this.sharedEventLoopGroupProvider = builder.sharedEventLoopGroupProvider;
            this.eventLoopGroupProvider = builder.eventLoopGroupProvider;
        }
        if (builder.eventExecutorGroup == null) {
            int computationThreadPoolSize = builder.computationThreadPoolSize;
            if (computationThreadPoolSize < MIN_COMPUTATION_THREADS) {
                logger.info("computationThreadPoolSize is less than {} ({}), setting to: {}", MIN_COMPUTATION_THREADS, computationThreadPoolSize, MIN_COMPUTATION_THREADS);
                computationThreadPoolSize = MIN_COMPUTATION_THREADS;
            }
            eventExecutorGroup = DefaultEventLoopGroupProvider.createEventLoopGroup(DefaultEventExecutorGroup.class, computationThreadPoolSize, threadFactoryProvider);
            sharedEventExecutor = false;
        } else {
            sharedEventExecutor = builder.sharedEventExecutor;
            eventExecutorGroup = builder.eventExecutorGroup;
        }
        if (builder.timer == null) {
            timer = new HashedWheelTimer(threadFactoryProvider.getThreadFactory("lettuce-timer"));
            sharedTimer = false;
        } else {
            timer = builder.timer;
            sharedTimer = builder.sharedTimer;
        }
        if (builder.eventBus == null) {
            eventBus = new DefaultEventBus(Schedulers.fromExecutorService(eventExecutorGroup, "lettuce-event-bus"));
        } else {
            eventBus = builder.eventBus;
        }
        if (builder.commandLatencyRecorder == null) {
            if (DefaultCommandLatencyCollector.isAvailable()) {
                if (builder.commandLatencyCollectorOptions != null) {
                    commandLatencyRecorder = CommandLatencyCollector.create(builder.commandLatencyCollectorOptions);
                } else {
                    commandLatencyRecorder = CommandLatencyCollector.create(CommandLatencyCollectorOptions.create());
                }
            } else {
                logger.debug("LatencyUtils/HdrUtils are not available, metrics are disabled");
                builder.commandLatencyCollectorOptions = CommandLatencyCollectorOptions.disabled();
                commandLatencyRecorder = CommandLatencyRecorder.disabled();
            }
            sharedCommandLatencyRecorder = false;
        } else {
            sharedCommandLatencyRecorder = builder.sharedCommandLatencyCollector;
            commandLatencyRecorder = builder.commandLatencyRecorder;
        }
        commandLatencyPublisherOptions = builder.commandLatencyPublisherOptions;
        if (commandLatencyRecorder.isEnabled() && commandLatencyPublisherOptions != null && commandLatencyRecorder instanceof CommandLatencyCollector) {
            metricEventPublisher = new DefaultCommandLatencyEventPublisher(eventExecutorGroup, commandLatencyPublisherOptions, eventBus, (CommandLatencyCollector) commandLatencyRecorder);
        } else {
            metricEventPublisher = null;
        }
        if (builder.socketAddressResolver == null) {
            socketAddressResolver = SocketAddressResolver.create(DnsResolvers.UNRESOLVED);
        } else {
            socketAddressResolver = builder.socketAddressResolver;
        }
        reconnectDelay = builder.reconnectDelay;
        nettyCustomizer = builder.nettyCustomizer;
        tracing = builder.tracing;
        if (!sharedTimer && timer instanceof HashedWheelTimer) {
            ((HashedWheelTimer) timer).start();
        }
    }

    public static DefaultClientResources create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultClientResources.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link DefaultClientResources}.
     */
    public static class Builder implements ClientResources.Builder {

        private CommandLatencyCollectorOptions commandLatencyCollectorOptions = DefaultCommandLatencyCollectorOptions.create();

        private CommandLatencyRecorder commandLatencyRecorder;

        private EventPublisherOptions commandLatencyPublisherOptions = DefaultEventPublisherOptions.create();

        private boolean sharedCommandLatencyCollector;

        private int computationThreadPoolSize = DEFAULT_COMPUTATION_THREADS;

        private EventBus eventBus;

        private EventExecutorGroup eventExecutorGroup;

        private boolean sharedEventExecutor;

        private boolean sharedEventLoopGroupProvider;

        private EventLoopGroupProvider eventLoopGroupProvider;

        private int ioThreadPoolSize = DEFAULT_IO_THREADS;

        private NettyCustomizer nettyCustomizer = DEFAULT_NETTY_CUSTOMIZER;

        private SocketAddressResolver socketAddressResolver;

        private Supplier<Delay> reconnectDelay = DEFAULT_RECONNECT_DELAY;

        private boolean sharedTimer;

        private ThreadFactoryProvider threadFactoryProvider = DefaultThreadFactoryProvider.INSTANCE;

        private Timer timer;

        private Tracing tracing = Tracing.disabled();

        private AddressResolverGroup<?> addressResolverGroup = DEFAULT_ADDRESS_RESOLVER_GROUP;

        private Runnable afterBuild;

        private Builder() {
        }

        Builder afterBuild(Runnable runnable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder addressResolverGroup(AddressResolverGroup<?> addressResolverGroup) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder commandLatencyPublisherOptions(EventPublisherOptions commandLatencyPublisherOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the {@link CommandLatencyCollectorOptions} that can be used across different instances of the RedisClient. The
         * options are only effective if no {@code commandLatencyCollector} is provided.
         *
         * @param commandLatencyCollectorOptions the command latency collector options, must not be {@code null}.
         * @return {@code this} {@link Builder}.
         * @deprecated since 6.0. Configure {@link io.lettuce.core.metrics.CommandLatencyRecorder} directly using
         *             {@link CommandLatencyCollectorOptions}.
         */
        @Override
        @Deprecated
        public Builder commandLatencyCollectorOptions(CommandLatencyCollectorOptions commandLatencyCollectorOptions) {
            LettuceAssert.notNull(commandLatencyCollectorOptions, "CommandLatencyCollectorOptions must not be null");
            this.commandLatencyCollectorOptions = commandLatencyCollectorOptions;
            return this;
        }

        @Override
        public Builder commandLatencyRecorder(CommandLatencyRecorder commandLatencyRecorder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder computationThreadPoolSize(int computationThreadPoolSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder eventBus(EventBus eventBus) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder eventLoopGroupProvider(EventLoopGroupProvider eventLoopGroupProvider) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder eventExecutorGroup(EventExecutorGroup eventExecutorGroup) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder nettyCustomizer(NettyCustomizer nettyCustomizer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder ioThreadPoolSize(int ioThreadPoolSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder reconnectDelay(Delay reconnectDelay) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder reconnectDelay(Supplier<Delay> reconnectDelay) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClientResources.Builder socketAddressResolver(SocketAddressResolver socketAddressResolver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ClientResources.Builder threadFactoryProvider(ThreadFactoryProvider threadFactoryProvider) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder timer(Timer timer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder tracing(Tracing tracing) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public DefaultClientResources build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public DefaultClientResources.Builder mutate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void finalize() throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<Boolean> shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public Future<Boolean> shutdown(long quietPeriod, long timeout, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommandLatencyRecorder commandLatencyRecorder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventPublisherOptions commandLatencyPublisherOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int computationThreadPoolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventBus eventBus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventLoopGroupProvider eventLoopGroupProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EventExecutorGroup eventExecutorGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int ioThreadPoolSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public NettyCustomizer nettyCustomizer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Delay reconnectDelay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SocketAddressResolver socketAddressResolver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Timer timer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tracing tracing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AddressResolverGroup<?> addressResolverGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
