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

import java.net.SocketAddress;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import io.lettuce.core.protocol.MaintenanceAwareComponent;
import io.lettuce.core.protocol.MaintenanceAwareConnectionWatchdog;
import reactor.core.publisher.Mono;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandEncoder;
import io.lettuce.core.protocol.CommandHandler;
import io.lettuce.core.protocol.ConnectionInitializer;
import io.lettuce.core.protocol.ConnectionWatchdog;
import io.lettuce.core.protocol.Endpoint;
import io.lettuce.core.protocol.ReconnectionListener;
import io.lettuce.core.protocol.RedisHandshakeHandler;
import io.lettuce.core.resource.ClientResources;
import io.lettuce.core.resource.EpollProvider;
import io.lettuce.core.resource.ExtendedKeepAliveSupport;
import io.lettuce.core.resource.IOUringProvider;
import io.lettuce.core.resource.Transports;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.group.ChannelGroup;
import io.netty.util.AttributeKey;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Connection builder for connections. This class is part of the internal API.
 *
 * @author Mark Paluch
 * @author Bodong Ybd
 */
public class ConnectionBuilder {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(ConnectionBuilder.class);

    public static final AttributeKey<String> REDIS_URI = AttributeKey.valueOf("RedisURI");

    public static final AttributeKey<Throwable> INIT_FAILURE = AttributeKey.valueOf("ConnectionBuilder.INIT_FAILURE");

    private Mono<SocketAddress> socketAddressSupplier;

    private ConnectionEvents connectionEvents;

    private RedisChannelHandler<?, ?> connection;

    private Endpoint endpoint;

    private Supplier<CommandHandler> commandHandlerSupplier;

    private ChannelGroup channelGroup;

    private Bootstrap bootstrap;

    private ClientOptions clientOptions;

    private Duration timeout;

    private ClientResources clientResources;

    private ConnectionInitializer connectionInitializer;

    private ReconnectionListener reconnectionListener = ReconnectionListener.NO_OP;

    private ConnectionWatchdog connectionWatchdog;

    private RedisURI redisURI;

    public static ConnectionBuilder connectionBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<ChannelHandler> buildHandlers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ChannelHandler getHandshakeHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ConnectionWatchdog createConnectionWatchdog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ChannelInitializer<Channel> build(SocketAddress socketAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder socketAddressSupplier(Mono<SocketAddress> socketAddressSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<SocketAddress> socketAddress() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder timeout(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder reconnectionListener(ReconnectionListener reconnectionListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder clientOptions(ClientOptions clientOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder connectionEvents(ConnectionEvents connectionEvents) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder connection(RedisChannelHandler<?, ?> connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder channelGroup(ChannelGroup channelGroup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder commandHandler(Supplier<CommandHandler> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder bootstrap(Bootstrap bootstrap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder endpoint(Endpoint endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder clientResources(ClientResources clientResources) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ConnectionBuilder connectionInitializer(ConnectionInitializer connectionInitializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureBootstrap(boolean domainSocket, Function<Class<? extends EventLoopGroup>, EventLoopGroup> eventLoopGroupProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisChannelHandler<?, ?> connection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Bootstrap bootstrap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClientOptions clientOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClientResources clientResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Endpoint endpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisURI getRedisURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class PlainChannelInitializer extends ChannelInitializer<Channel> {

        private final Supplier<List<ChannelHandler>> handlers;

        private final ClientResources clientResources;

        PlainChannelInitializer(Supplier<List<ChannelHandler>> handlers, ClientResources clientResources) {
            this.handlers = handlers;
            this.clientResources = clientResources;
        }

        @Override
        protected void initChannel(Channel channel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void doInitialize(Channel channel) {
            for (ChannelHandler handler : handlers.get()) {
                channel.pipeline().addLast(handler);
            }
            clientResources.nettyCustomizer().afterChannelInitialized(channel);
        }

        @Override
        public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
