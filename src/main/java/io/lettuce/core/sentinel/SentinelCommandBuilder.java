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

import static io.lettuce.core.protocol.CommandKeyword.*;
import static io.lettuce.core.protocol.CommandType.*;
import java.net.SocketAddress;
import java.util.List;
import java.util.Map;
import io.lettuce.core.ClientListArgs;
import io.lettuce.core.KillArgs;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.output.IntegerOutput;
import io.lettuce.core.output.KeyOutput;
import io.lettuce.core.output.ListOfMapsOutput;
import io.lettuce.core.output.MapOutput;
import io.lettuce.core.output.SocketAddressOutput;
import io.lettuce.core.output.StatusOutput;
import io.lettuce.core.protocol.BaseRedisCommandBuilder;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.CommandType;

/**
 * @author Mark Paluch
 * @since 3.0
 */
class SentinelCommandBuilder<K, V> extends BaseRedisCommandBuilder<K, V> {

    public SentinelCommandBuilder(RedisCodec<K, V> codec) {
        super(codec);
    }

    public Command<K, V, SocketAddress> getMasterAddrByKey(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Map<K, V>>> masters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<K, V>> master(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Map<K, V>>> slaves(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Map<K, V>>> replicas(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> reset(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> failover(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> monitor(K key, String ip, int port, int quorum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> set(K key, String option, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, K> clientGetname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> clientSetname(K name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> clientSetinfo(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> clientKill(String addr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> clientKill(KillArgs killArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> clientPause(long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> clientList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> clientList(ClientListArgs clientListArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> clientInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> info() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> info(String section) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> ping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> remove(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
