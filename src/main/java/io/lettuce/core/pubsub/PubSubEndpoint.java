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
package io.lettuce.core.pubsub;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.ConnectionState;
import io.lettuce.core.RedisException;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.DefaultEndpoint;
import io.lettuce.core.protocol.ProtocolVersion;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.resource.ClientResources;
import io.netty.channel.Channel;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * @author Mark Paluch
 * @author dengliming
 */
public class PubSubEndpoint<K, V> extends DefaultEndpoint {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(PubSubEndpoint.class);

    private static final Set<String> ALLOWED_COMMANDS_SUBSCRIBED;

    private static final Set<String> SUBSCRIBE_COMMANDS;

    private final List<RedisPubSubListener<K, V>> listeners = new CopyOnWriteArrayList<>();

    private final Set<Wrapper<K>> channels;

    private final Set<Wrapper<K>> shardChannels;

    private final Set<Wrapper<K>> patterns;

    private volatile boolean subscribeWritten = false;

    private ConnectionState connectionState;

    static {
        ALLOWED_COMMANDS_SUBSCRIBED = new HashSet<>(6, 1);
        ALLOWED_COMMANDS_SUBSCRIBED.add(CommandType.SUBSCRIBE.name());
        ALLOWED_COMMANDS_SUBSCRIBED.add(CommandType.PSUBSCRIBE.name());
        ALLOWED_COMMANDS_SUBSCRIBED.add(CommandType.UNSUBSCRIBE.name());
        ALLOWED_COMMANDS_SUBSCRIBED.add(CommandType.PUNSUBSCRIBE.name());
        ALLOWED_COMMANDS_SUBSCRIBED.add(CommandType.SSUBSCRIBE.name());
        ALLOWED_COMMANDS_SUBSCRIBED.add(CommandType.QUIT.name());
        ALLOWED_COMMANDS_SUBSCRIBED.add(CommandType.PING.name());
        SUBSCRIBE_COMMANDS = new HashSet<>(2, 1);
        SUBSCRIBE_COMMANDS.add(CommandType.SUBSCRIBE.name());
        SUBSCRIBE_COMMANDS.add(CommandType.PSUBSCRIBE.name());
        SUBSCRIBE_COMMANDS.add(CommandType.SSUBSCRIBE.name());
    }

    /**
     * Initialize a new instance that handles commands from the supplied queue.
     *
     * @param clientOptions client options for this connection, must not be {@code null}
     * @param clientResources client resources for this connection, must not be {@code null}.
     */
    public PubSubEndpoint(ClientOptions clientOptions, ClientResources clientResources) {
        super(clientOptions, clientResources);
        this.channels = ConcurrentHashMap.newKeySet();
        this.patterns = ConcurrentHashMap.newKeySet();
        this.shardChannels = ConcurrentHashMap.newKeySet();
    }

    public void addListener(RedisPubSubListener<K, V> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeListener(RedisPubSubListener<K, V> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<RedisPubSubListener<K, V>> getListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasChannelSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<K> getChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasShardChannelSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<K> getShardChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPatternSubscriptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<K> getPatterns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyChannelActive(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K1, V1, T> RedisCommand<K1, V1, T> write(RedisCommand<K1, V1, T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K1, V1> Collection<RedisCommand<K1, V1, ?>> write(Collection<? extends RedisCommand<K1, V1, ?>> redisCommands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void rejectCommand(RedisCommand<?, ?, ?> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void rejectCommands(Collection<? extends RedisCommand<?, ?, ?>> redisCommands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean containsViolatingCommands(Collection<? extends RedisCommand<?, ?, ?>> redisCommands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isAllowed(RedisCommand<?, ?, ?> command) {
        ProtocolVersion protocolVersion = connectionState != null ? connectionState.getNegotiatedProtocolVersion() : null;
        if (protocolVersion == null) {
            protocolVersion = getProtocolVersion();
        }
        return protocolVersion == ProtocolVersion.RESP3 || ALLOWED_COMMANDS_SUBSCRIBED.contains(command.getType().toString());
    }

    public boolean isSubscribed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setConnectionState(ConnectionState connectionState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void notifyMessage(PubSubMessage<K, V> message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void notifyListeners(PubSubMessage<K, V> message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void updateInternalState(PubSubMessage<K, V> message) {
        // update internal state
        switch(message.type()) {
            case psubscribe:
                patterns.add(new Wrapper<>(message.pattern()));
                break;
            case punsubscribe:
                patterns.remove(new Wrapper<>(message.pattern()));
                break;
            case subscribe:
                channels.add(new Wrapper<>(message.channel()));
                break;
            case unsubscribe:
                channels.remove(new Wrapper<>(message.channel()));
                break;
            case ssubscribe:
                shardChannels.add(new Wrapper<>(message.channel()));
                break;
            case sunsubscribe:
                shardChannels.remove(new Wrapper<>(message.channel()));
                break;
            default:
                break;
        }
    }

    private Set<K> unwrap(Set<Wrapper<K>> wrapped) {
        Set<K> result = new LinkedHashSet<>(wrapped.size());
        for (Wrapper<K> channel : wrapped) {
            result.add(channel.name);
        }
        return result;
    }

    /**
     * Comparison/equality wrapper with specific {@code byte[]} equals and hashCode implementations.
     *
     * @param <K>
     */
    static class Wrapper<K> {

        protected final K name;

        public Wrapper(K name) {
            this.name = name;
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
