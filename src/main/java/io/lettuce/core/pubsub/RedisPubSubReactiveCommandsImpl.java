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

import java.util.Map;
import reactor.core.publisher.Flux;
import reactor.core.publisher.FluxSink;
import reactor.core.publisher.Mono;
import io.lettuce.core.RedisReactiveCommandsImpl;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.pubsub.api.reactive.ChannelMessage;
import io.lettuce.core.pubsub.api.reactive.PatternMessage;
import io.lettuce.core.pubsub.api.reactive.RedisPubSubReactiveCommands;

/**
 * A reactive and thread-safe API for a Redis pub/sub connection.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Mark Paluch
 * @author Ali Takavci
 * @since 5.0
 */
public class RedisPubSubReactiveCommandsImpl<K, V> extends RedisReactiveCommandsImpl<K, V> implements RedisPubSubReactiveCommands<K, V> {

    private final PubSubCommandBuilder<K, V> commandBuilder;

    /**
     * Initialize a new connection.
     *
     * @param connection the connection .
     * @param codec Codec used to encode/decode keys and values.
     */
    public RedisPubSubReactiveCommandsImpl(StatefulRedisPubSubConnection<K, V> connection, RedisCodec<K, V> codec) {
        super(connection, codec, null);
        this.commandBuilder = new PubSubCommandBuilder<>(codec);
    }

    @Override
    public Flux<PatternMessage<K, V>> observePatterns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<PatternMessage<K, V>> observePatterns(FluxSink.OverflowStrategy overflowStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ChannelMessage<K, V>> observeChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ChannelMessage<K, V>> observeChannels(FluxSink.OverflowStrategy overflowStrategy) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> psubscribe(K... patterns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> punsubscribe(K... patterns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> subscribe(K... channels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> unsubscribe(K... channels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> publish(K channel, V message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> pubsubChannels(K channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<K, Long>> pubsubNumsub(K... channels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> pubsubShardChannels(K channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<K, Long>> pubsubShardNumsub(K... shardChannels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> spublish(K shardChannel, V message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> ssubscribe(K... shardChannels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> sunsubscribe(K... shardChannels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public StatefulRedisPubSubConnection<K, V> getStatefulConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
