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
import java.util.List;
import java.util.Map;
import io.lettuce.core.ClientListArgs;
import io.lettuce.core.KillArgs;
import io.lettuce.core.RedisFuture;
import io.lettuce.core.api.StatefulConnection;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.output.CommandOutput;
import io.lettuce.core.protocol.AsyncCommand;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.ProtocolKeyword;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.sentinel.api.StatefulRedisSentinelConnection;
import io.lettuce.core.sentinel.api.async.RedisSentinelAsyncCommands;

/**
 * An asynchronous and thread-safe API for a Redis Sentinel connection.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Mark Paluch
 * @since 3.0
 */
public class RedisSentinelAsyncCommandsImpl<K, V> implements RedisSentinelAsyncCommands<K, V> {

    private final SentinelCommandBuilder<K, V> commandBuilder;

    private final StatefulConnection<K, V> connection;

    public RedisSentinelAsyncCommandsImpl(StatefulConnection<K, V> connection, RedisCodec<K, V> codec) {
        this.connection = connection;
        commandBuilder = new SentinelCommandBuilder<K, V>(codec);
    }

    @Override
    public RedisFuture<SocketAddress> getMasterAddrByName(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Map<K, V>>> masters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<K, V>> master(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Map<K, V>>> slaves(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Map<K, V>>> replicas(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> reset(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> failover(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> monitor(K key, String ip, int port, int quorum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> set(K key, String option, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> remove(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<K> clientGetname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clientSetname(K name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clientSetinfo(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clientKill(String addr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> clientKill(KillArgs killArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clientPause(long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clientList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clientList(ClientListArgs clientListArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clientInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> info() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> info(String section) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> dispatch(ProtocolKeyword type, CommandOutput<K, V, T> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> dispatch(ProtocolKeyword type, CommandOutput<K, V, T> output, CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> AsyncCommand<K, V, T> dispatch(RedisCommand<K, V, T> cmd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StatefulRedisSentinelConnection<K, V> getStatefulConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
