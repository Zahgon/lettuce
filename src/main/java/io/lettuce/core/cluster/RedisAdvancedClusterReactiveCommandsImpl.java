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
package io.lettuce.core.cluster;

import static io.lettuce.core.cluster.ClusterScanSupport.*;
import static io.lettuce.core.cluster.models.partitions.RedisClusterNode.NodeFlag.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import io.lettuce.core.api.reactive.RediSearchReactiveCommands;
import io.lettuce.core.search.HybridReply;
import io.lettuce.core.search.arguments.hybrid.HybridArgs;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ProtocolKeyword;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.json.JsonParser;
import org.reactivestreams.Publisher;
import io.lettuce.core.*;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.reactive.RedisKeyReactiveCommands;
import io.lettuce.core.api.reactive.RedisScriptingReactiveCommands;
import io.lettuce.core.api.reactive.RedisServerReactiveCommands;
import io.lettuce.core.cluster.api.StatefulRedisClusterConnection;
import io.lettuce.core.cluster.api.reactive.RedisAdvancedClusterReactiveCommands;
import io.lettuce.core.cluster.api.reactive.RedisClusterReactiveCommands;
import io.lettuce.core.cluster.models.partitions.Partitions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceLists;
import io.lettuce.core.output.KeyStreamingChannel;
import io.lettuce.core.output.KeyValueStreamingChannel;
import io.lettuce.core.protocol.ConnectionIntent;
import reactor.core.publisher.Flux;
import io.lettuce.core.search.AggregationReply;
import io.lettuce.core.search.AggregationReply.Cursor;
import io.lettuce.core.search.SearchReply;
import io.lettuce.core.search.SpellCheckResult;
import io.lettuce.core.search.arguments.AggregateArgs;
import io.lettuce.core.search.arguments.SearchArgs;
import io.lettuce.core.search.arguments.ExplainArgs;
import io.lettuce.core.search.arguments.CreateArgs;
import io.lettuce.core.search.arguments.FieldArgs;
import io.lettuce.core.search.arguments.SpellCheckArgs;
import io.lettuce.core.search.arguments.SynUpdateArgs;
import reactor.core.publisher.Mono;
import java.util.Optional;

/**
 * An advanced reactive and thread-safe API to a Redis Cluster connection.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Mark Paluch
 * @author Jon Chambers
 * @since 4.0
 */
public class RedisAdvancedClusterReactiveCommandsImpl<K, V> extends AbstractRedisReactiveCommands<K, V> implements RedisAdvancedClusterReactiveCommands<K, V> {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(RedisAdvancedClusterReactiveCommandsImpl.class);

    private static final Predicate<RedisClusterNode> ALL_NODES = node -> true;

    private final RedisCodec<K, V> codec;

    /**
     * Initialize a new connection.
     *
     * @param connection the stateful connection.
     * @param codec Codec used to encode/decode keys and values.
     * @param parser the implementation of the {@link JsonParser} to use
     * @deprecated since 5.2, use
     *             {@link #RedisAdvancedClusterReactiveCommandsImpl(StatefulRedisClusterConnection, RedisCodec, Supplier)}.
     */
    @Deprecated
    public RedisAdvancedClusterReactiveCommandsImpl(StatefulRedisClusterConnectionImpl<K, V> connection, RedisCodec<K, V> codec, Supplier<JsonParser> parser) {
        super(connection, codec, parser);
        this.codec = codec;
    }

    /**
     * Initialize a new connection.
     *
     * @param connection the stateful connection.
     * @param codec Codec used to encode/decode keys and values.
     * @deprecated since 5.2, use
     *             {@link #RedisAdvancedClusterReactiveCommandsImpl(StatefulRedisClusterConnection, RedisCodec, Supplier)}.
     */
    @Deprecated
    public RedisAdvancedClusterReactiveCommandsImpl(StatefulRedisClusterConnectionImpl<K, V> connection, RedisCodec<K, V> codec) {
        super(connection, codec);
        this.codec = codec;
    }

    /**
     * Initialize a new connection.
     *
     * @param connection the stateful connection.
     * @param codec Codec used to encode/decode keys and values.
     * @param parser the implementation of the {@link JsonParser} to use
     */
    public RedisAdvancedClusterReactiveCommandsImpl(StatefulRedisClusterConnection<K, V> connection, RedisCodec<K, V> codec, Supplier<JsonParser> parser) {
        super(connection, codec, parser);
        this.codec = codec;
    }

    /**
     * Initialize a new connection.
     *
     * @param connection the stateful connection.
     * @param codec Codec used to encode/decode keys and values.
     */
    public RedisAdvancedClusterReactiveCommandsImpl(StatefulRedisClusterConnection<K, V> connection, RedisCodec<K, V> codec) {
        super(connection, codec);
        this.codec = codec;
    }

    @Override
    public Mono<String> clientSetname(K name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> clusterCountKeysInSlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> clusterGetKeysInSlot(int slot, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> dbsize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> del(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> del(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> exists(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Long> exists(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> flushall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> flushall(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> flushallAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> flushdb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> flushdb(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> keys(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find all keys matching the given pattern (legacy overload).
     *
     * @param pattern the pattern type: patternkey (pattern).
     * @return K array-reply list of keys matching {@code pattern}.
     * @deprecated Use {@link #keys(String)} instead. This legacy overload will be removed in a later version.
     */
    @Deprecated
    @Override
    public Flux<K> keysLegacy(K pattern) {
        Map<String, Publisher<K>> publishers = executeOnUpstream(commands -> commands.keysLegacy(pattern));
        return Flux.merge(publishers.values());
    }

    @Override
    public Mono<Long> keys(KeyStreamingChannel<K> channel, String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find all keys matching the given pattern (legacy overload).
     *
     * @param channel the channel.
     * @param pattern the pattern.
     * @return Long array-reply list of keys matching {@code pattern}.
     * @deprecated Use {@link #keys(String)} instead. This legacy overload will be removed in a later version.
     */
    @Deprecated
    @Override
    public Mono<Long> keysLegacy(KeyStreamingChannel<K> channel, K pattern) {
        Map<String, Publisher<Long>> publishers = executeOnUpstream(commands -> commands.keysLegacy(channel, pattern));
        return Flux.merge(publishers.values()).reduce((accu, next) -> accu + next);
    }

    @Override
    public Flux<KeyValue<K, V>> mget(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public Flux<KeyValue<K, V>> mget(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> mget(KeyValueStreamingChannel<K, V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> mget(KeyValueStreamingChannel<K, V> channel, Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> msetnx(Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> mset(Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> msetex(Map<K, V> map, MSetExArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<K> randomkey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> scriptFlush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> scriptKill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> scriptLoad(byte[] script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> shutdown(boolean save) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> touch(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Long> touch(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> unlink(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> unlink(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisClusterReactiveCommands<K, V> getConnection(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Mono<StatefulRedisConnection<K, V>> getStatefulConnection(String nodeId) {
        return getMono(getConnectionProvider().getConnectionAsync(ConnectionIntent.WRITE, nodeId));
    }

    private Mono<RedisClusterReactiveCommands<K, V>> getConnectionReactive(String nodeId) {
        return getMono(getConnectionProvider().<K, V>getConnectionAsync(ConnectionIntent.WRITE, nodeId)).map(StatefulRedisConnection::reactive);
    }

    @Override
    public RedisClusterReactiveCommands<K, V> getConnection(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Mono<RedisClusterReactiveCommands<K, V>> getConnectionReactive(String host, int port) {
        return getMono(getConnectionProvider().<K, V>getConnectionAsync(ConnectionIntent.WRITE, host, port)).map(StatefulRedisConnection::reactive);
    }

    private Mono<StatefulRedisConnection<K, V>> getStatefulConnection(String host, int port) {
        return getMono(getConnectionProvider().<K, V>getConnectionAsync(ConnectionIntent.WRITE, host, port));
    }

    @Override
    public StatefulRedisClusterConnection<K, V> getStatefulConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtain a node-scoped connection for the given intent (READ/WRITE). Selection honors the current ReadFrom policy via the
     * cluster connection provider.
     */
    private Mono<StatefulRedisConnection<K, V>> getStatefulConnection(ConnectionIntent intent) {
        return getMono(getConnectionProvider().getRandomConnectionAsync(intent));
    }

    @Override
    public Mono<KeyScanCursor<K>> scan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyScanCursor<K>> scan(ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyScanCursor<K>> scan(ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyScanCursor<K>> scan(ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> scan(KeyStreamingChannel<K> channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> scan(KeyStreamingChannel<K> channel, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> scan(KeyStreamingChannel<K> channel, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> scan(KeyStreamingChannel<K> channel, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<AggregationReply<K, V>> ftAggregate(String index, V query, AggregateArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<AggregationReply<K, V>> ftAggregate(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<SearchReply<K, V>> ftSearch(String index, V query, SearchArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<SearchReply<K, V>> ftSearch(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<HybridReply<K, V>> ftHybrid(String index, HybridArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftExplain(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftExplain(String index, V query, ExplainArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> ftTagvals(String index, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<SpellCheckResult<V>> ftSpellcheck(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<SpellCheckResult<V>> ftSpellcheck(String index, V query, SpellCheckArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> ftDictadd(String dict, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> ftDictdel(String dict, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> ftDictdump(String dict) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftAliasadd(String alias, String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftAliasupdate(String alias, String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftAliasdel(String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftCreate(String index, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftCreate(String index, CreateArgs<K, V> arguments, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftAlter(String index, boolean skipInitialScan, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftAlter(String index, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftDropindex(String index, boolean deleteDocumentKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftDropindex(String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, List<V>>> ftSyndump(String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftSynupdate(String index, V synonymGroupId, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftSynupdate(String index, V synonymGroupId, SynUpdateArgs<K, V> args, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> ftList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<AggregationReply<K, V>> ftCursorread(String index, Cursor cursor, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<AggregationReply<K, V>> ftCursorread(String index, Cursor cursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftCursordel(String index, Cursor cursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <R> Mono<R> routeKeyless(Supplier<Mono<R>> superCall, Function<RedisClusterReactiveCommands<K, V>, Mono<R>> routedCall, ProtocolKeyword commandType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <R> Flux<R> routeKeylessMany(Supplier<Flux<R>> superCall, Function<RedisClusterReactiveCommands<K, V>, Flux<R>> routedCall, ProtocolKeyword commandType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <R> Mono<R> routeKeyless(Supplier<Mono<R>> superCall, BiFunction<String, RedisClusterReactiveCommands<K, V>, Mono<R>> routedCall, ProtocolKeyword commandType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine READ vs WRITE intent for routing by probing command read-only status.
     */
    private ConnectionIntent getConnectionIntent(ProtocolKeyword commandType) {
        try {
            RedisCommand probe = new Command(commandType, null);
            boolean isReadOnly = getStatefulConnection().getOptions().getReadOnlyCommands().isReadOnly(probe);
            return isReadOnly ? ConnectionIntent.READ : ConnectionIntent.WRITE;
        } catch (Exception e) {
            logger.error("Error while determining connection intent for " + commandType, e);
            return ConnectionIntent.WRITE;
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends ScanCursor> Mono<T> clusterScan(ScanCursor cursor, BiFunction<RedisKeyReactiveCommands<K, V>, ScanCursor, Mono<T>> scanFunction, ClusterScanSupport.ScanCursorMapper<Mono<T>> resultMapper) {
        return clusterScan(getStatefulConnection(), getConnectionProvider(), cursor, scanFunction, (ClusterScanSupport.ScanCursorMapper) resultMapper);
    }

    private <T> Flux<T> pipeliningWithMap(Map<K, V> map, Function<Map<K, V>, Flux<T>> function, Function<Flux<T>, Flux<T>> resultFunction) {
        Map<Integer, List<K>> partitioned = SlotHash.partition(codec, map.keySet());
        if (partitioned.size() < 2) {
            return function.apply(map);
        }
        List<Flux<T>> publishers = partitioned.values().stream().map(ks -> {
            Map<K, V> op = new HashMap<>();
            ks.forEach(k -> op.put(k, map.get(k)));
            return function.apply(op);
        }).collect(Collectors.toList());
        return resultFunction.apply(Flux.merge(publishers));
    }

    protected <T> Map<String, Publisher<T>> executeOnUpstream(Function<RedisClusterReactiveCommands<K, V>, ? extends Publisher<T>> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Map<String, Publisher<T>> executeOnNodes(Function<RedisClusterReactiveCommands<K, V>, ? extends Publisher<T>> function, Predicate<RedisClusterNode> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Mono<RedisClusterReactiveCommands<K, V>> findConnectionBySlotReactive(int slot) {
        RedisClusterNode node = getStatefulConnection().getPartitions().getPartitionBySlot(slot);
        if (node != null) {
            return getConnectionReactive(node.getUri().getHost(), node.getUri().getPort());
        }
        return Mono.error(new RedisException("No partition for slot " + slot));
    }

    private AsyncClusterConnectionProvider getConnectionProvider() {
        ClusterDistributionChannelWriter writer = (ClusterDistributionChannelWriter) getStatefulConnection().getChannelWriter();
        return (AsyncClusterConnectionProvider) writer.getClusterConnectionProvider();
    }

    static <T extends ScanCursor, K, V> Mono<T> clusterScan(StatefulRedisClusterConnection<K, V> connection, AsyncClusterConnectionProvider connectionProvider, ScanCursor cursor, BiFunction<RedisKeyReactiveCommands<K, V>, ScanCursor, Mono<T>> scanFunction, ClusterScanSupport.ScanCursorMapper<Mono<T>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> Mono<T> getMono(CompletableFuture<T> future) {
        return Mono.fromCompletionStage(future);
    }
}
