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
package io.lettuce.core.sentinel;

import java.net.SocketAddress;
import java.util.Map;
import java.util.function.Supplier;
import io.lettuce.core.AbstractRedisReactiveCommands;
import io.lettuce.core.ClientListArgs;
import io.lettuce.core.KillArgs;
import io.lettuce.core.api.StatefulConnection;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.json.JsonParser;
import io.lettuce.core.output.CommandOutput;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.ProtocolKeyword;
import io.lettuce.core.sentinel.api.StatefulRedisSentinelConnection;
import io.lettuce.core.sentinel.api.reactive.RedisSentinelReactiveCommands;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * A reactive and thread-safe API for a Redis Sentinel connection.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Mark Paluch
 * @since 3.0
 */
public class RedisSentinelReactiveCommandsImpl<K, V> extends AbstractRedisReactiveCommands<K, V> implements RedisSentinelReactiveCommands<K, V> {

    private final SentinelCommandBuilder<K, V> commandBuilder;

    public RedisSentinelReactiveCommandsImpl(StatefulConnection<K, V> connection, RedisCodec<K, V> codec, Supplier<JsonParser> parser) {
        super(connection, codec, parser);
        commandBuilder = new SentinelCommandBuilder<K, V>(codec);
    }

    @Override
    public Mono<SocketAddress> getMasterAddrByName(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Map<K, V>> masters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<K, V>> master(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Map<K, V>> slaves(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Map<K, V>> replicas(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> reset(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> failover(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> monitor(K key, String ip, int port, int quorum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> set(K key, String option, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> remove(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<K> clientGetname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clientSetname(K name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clientSetinfo(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clientKill(String addr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> clientKill(KillArgs killArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clientPause(long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clientList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clientList(ClientListArgs clientListArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clientInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> info() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> info(String section) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    public <T> Flux<T> dispatch(ProtocolKeyword type, CommandOutput<K, V, ?> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    public <T> Flux<T> dispatch(ProtocolKeyword type, CommandOutput<K, V, ?> output, CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StatefulRedisSentinelConnection<K, V> getStatefulConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
