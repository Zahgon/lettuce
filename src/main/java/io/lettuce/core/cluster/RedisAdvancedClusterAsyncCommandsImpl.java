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
import static io.lettuce.core.cluster.NodeSelectionInvocationHandler.ExecutionModel.*;
import static io.lettuce.core.cluster.models.partitions.RedisClusterNode.NodeFlag.*;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import io.lettuce.core.search.HybridReply;
import io.lettuce.core.search.arguments.hybrid.HybridArgs;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import io.lettuce.core.*;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.async.RedisAsyncCommands;
import io.lettuce.core.api.async.RedisKeyAsyncCommands;
import io.lettuce.core.api.async.RedisScriptingAsyncCommands;
import io.lettuce.core.api.async.RedisServerAsyncCommands;
import io.lettuce.core.cluster.api.NodeSelectionSupport;
import io.lettuce.core.cluster.api.StatefulRedisClusterConnection;
import io.lettuce.core.cluster.api.async.AsyncNodeSelection;
import io.lettuce.core.cluster.api.async.NodeSelectionAsyncCommands;
import io.lettuce.core.cluster.api.async.RedisAdvancedClusterAsyncCommands;
import io.lettuce.core.cluster.api.async.RedisClusterAsyncCommands;
import io.lettuce.core.cluster.models.partitions.Partitions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.json.JsonParser;
import io.lettuce.core.json.JsonPath;
import io.lettuce.core.json.JsonValue;
import io.lettuce.core.json.arguments.JsonMsetArgs;
import io.lettuce.core.output.IntegerOutput;
import io.lettuce.core.output.KeyStreamingChannel;
import io.lettuce.core.output.KeyValueStreamingChannel;
import io.lettuce.core.protocol.AsyncCommand;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ConnectionIntent;
import io.lettuce.core.protocol.ProtocolKeyword;
import io.lettuce.core.protocol.RedisCommand;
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

/**
 * An advanced asynchronous and thread-safe API for a Redis Cluster connection.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Mark Paluch
 * @author Jon Chambers
 * @author Tihomir Mateev
 * @since 3.3
 */
@SuppressWarnings("unchecked")
public class RedisAdvancedClusterAsyncCommandsImpl<K, V> extends AbstractRedisAsyncCommands<K, V> implements RedisAdvancedClusterAsyncCommands<K, V> {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(RedisAdvancedClusterAsyncCommandsImpl.class);

    private final RedisCodec<K, V> codec;

    /**
     * Initialize a new connection.
     *
     * @param connection the stateful connection
     * @param codec Codec used to encode/decode keys and values.
     * @param parser the implementation of the {@link JsonParser} to use
     * @deprecated since 5.1, use
     *             {@link #RedisAdvancedClusterAsyncCommandsImpl(StatefulRedisClusterConnection, RedisCodec, Supplier)}.
     */
    @Deprecated
    public RedisAdvancedClusterAsyncCommandsImpl(StatefulRedisClusterConnectionImpl<K, V> connection, RedisCodec<K, V> codec, Supplier<JsonParser> parser) {
        super(connection, codec, parser);
        this.codec = codec;
    }

    /**
     * Initialize a new connection.
     *
     * @param connection the stateful connection
     * @param codec Codec used to encode/decode keys and values.
     * @deprecated since 5.1, use
     *             {@link #RedisAdvancedClusterAsyncCommandsImpl(StatefulRedisClusterConnection, RedisCodec, Supplier)}.
     */
    @Deprecated
    public RedisAdvancedClusterAsyncCommandsImpl(StatefulRedisClusterConnectionImpl<K, V> connection, RedisCodec<K, V> codec) {
        super(connection, codec);
        this.codec = codec;
    }

    /**
     * Initialize a new connection.
     *
     * @param connection the stateful connection
     * @param codec Codec used to encode/decode keys and values.
     * @param parser the implementation of the {@link JsonParser} to use
     */
    public RedisAdvancedClusterAsyncCommandsImpl(StatefulRedisClusterConnection<K, V> connection, RedisCodec<K, V> codec, Supplier<JsonParser> parser) {
        super(connection, codec, parser);
        this.codec = codec;
    }

    /**
     * Initialize a new connection.
     *
     * @param connection the stateful connection
     * @param codec Codec used to encode/decode keys and values.
     */
    public RedisAdvancedClusterAsyncCommandsImpl(StatefulRedisClusterConnection<K, V> connection, RedisCodec<K, V> codec) {
        super(connection, codec);
        this.codec = codec;
    }

    @Override
    public RedisFuture<String> clientSetname(K name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> clusterCountKeysInSlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<K>> clusterGetKeysInSlot(int slot, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> dbsize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> del(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> del(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> exists(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<Long> exists(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> flushall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> flushall(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> flushallAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> flushdb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> flushdb(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<K>> keys(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find all keys matching the given pattern (legacy overload).
     *
     * @param pattern the pattern type: patternkey (pattern).
     * @return List&lt;K&gt; array-reply list of keys matching {@code pattern}.
     * @deprecated Use {@link #keys(String)} instead. This legacy overload will be removed in a later version.
     */
    @Deprecated
    @Override
    public RedisFuture<List<K>> keysLegacy(K pattern) {
        Map<String, CompletableFuture<List<K>>> executions = executeOnUpstream(commands -> commands.keysLegacy(pattern));
        return new PipelinedRedisFuture<>(executions, objectPipelinedRedisFuture -> {
            List<K> result = new ArrayList<>();
            for (CompletableFuture<List<K>> future : executions.values()) {
                result.addAll(MultiNodeExecution.execute(future::get));
            }
            return result;
        });
    }

    @Override
    public RedisFuture<Long> keys(KeyStreamingChannel<K> channel, String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find all keys matching the given pattern (legacy overload).
     *
     * @param channel the channel.
     * @param pattern the pattern.
     * @return Long array-reply list of keys matching {@code pattern}.
     * @deprecated Use {@link #keys(KeyStreamingChannel, String)} instead. This legacy overload will be removed in a later
     *             version.
     */
    @Deprecated
    @Override
    public RedisFuture<Long> keysLegacy(KeyStreamingChannel<K> channel, K pattern) {
        Map<String, CompletableFuture<Long>> executions = executeOnUpstream(commands -> commands.keysLegacy(channel, pattern));
        return MultiNodeExecution.aggregateAsync(executions);
    }

    @Override
    public RedisFuture<List<JsonValue>> jsonMGet(JsonPath jsonPath, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<Integer, Map<K, Integer>> mapKeyToIndex(Map<Integer, List<K>> partitioned) {
        Map<Integer, Map<K, Integer>> result = new HashMap<>(partitioned.size());
        for (Integer partition : partitioned.keySet()) {
            List<K> keysForPartition = partitioned.get(partition);
            Map<K, Integer> keysToIndexes = new HashMap<>(keysForPartition.size());
            for (int i = 0; i < keysForPartition.size(); i++) {
                keysToIndexes.put(keysForPartition.get(i), i);
            }
            result.put(partition, keysToIndexes);
        }
        return result;
    }

    @Override
    public RedisFuture<List<KeyValue<K, V>>> mget(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<KeyValue<K, V>>> mget(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> mget(KeyValueStreamingChannel<K, V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> mget(KeyValueStreamingChannel<K, V> channel, Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> jsonMSet(List<JsonMsetArgs<K, V>> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> mset(Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> msetnx(Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> msetex(Map<K, V> map, MSetExArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RedisFuture<Boolean> executePartitionedBoolean(Map<K, V> map, Function<Map<K, V>, RedisFuture<Boolean>> operation) {
        Map<Integer, List<K>> partitioned = SlotHash.partition(codec, map.keySet());
        if (partitioned.size() < 2) {
            return operation.apply(map);
        }
        Map<Integer, RedisFuture<Boolean>> executions = new HashMap<>();
        for (Map.Entry<Integer, List<K>> entry : partitioned.entrySet()) {
            Map<K, V> op = new HashMap<>();
            entry.getValue().forEach(k -> op.put(k, map.get(k)));
            RedisFuture<Boolean> future = operation.apply(op);
            executions.put(entry.getKey(), future);
        }
        return new PipelinedRedisFuture<>(executions, objectPipelinedRedisFuture -> {
            for (RedisFuture<Boolean> f : executions.values()) {
                Boolean b = MultiNodeExecution.execute(f::get);
                if (b == null || !b) {
                    return false;
                }
            }
            return !executions.isEmpty();
        });
    }

    @Override
    public RedisFuture<K> randomkey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> scriptFlush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> scriptKill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> scriptLoad(byte[] script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown(boolean save) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> touch(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<Long> touch(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> unlink(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> unlink(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisClusterAsyncCommands<K, V> getConnection(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisClusterAsyncCommands<K, V> getConnection(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CompletableFuture<StatefulRedisConnection<K, V>> getStatefulConnection(String nodeId) {
        return getConnectionProvider().getConnectionAsync(ConnectionIntent.WRITE, nodeId);
    }

    private CompletableFuture<StatefulRedisConnection<K, V>> getStatefulConnection(String host, int port) {
        return getConnectionProvider().getConnectionAsync(ConnectionIntent.WRITE, host, port);
    }

    private CompletableFuture<RedisClusterAsyncCommands<K, V>> getConnectionAsync(String host, int port) {
        return getConnectionProvider().<K, V>getConnectionAsync(ConnectionIntent.WRITE, host, port).thenApply(StatefulRedisConnection::async);
    }

    @Override
    public StatefulRedisClusterConnection<K, V> getStatefulConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtain a random node-scoped connection for the given intent (READ/WRITE). Selection honors the current ReadFrom policy
     * via the cluster connection provider.
     */
    private CompletableFuture<StatefulRedisConnection<K, V>> getRandomStatefulConnection(ConnectionIntent intent) {
        return getConnectionProvider().getRandomConnectionAsync(intent);
    }

    @Override
    public AsyncNodeSelection<K, V> nodes(Predicate<RedisClusterNode> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AsyncNodeSelection<K, V> readonly(Predicate<RedisClusterNode> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AsyncNodeSelection<K, V> nodes(Predicate<RedisClusterNode> predicate, boolean dynamic) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected AsyncNodeSelection<K, V> nodes(Predicate<RedisClusterNode> predicate, ConnectionIntent connectionIntent, boolean dynamic) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyScanCursor<K>> scan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyScanCursor<K>> scan(ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyScanCursor<K>> scan(ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyScanCursor<K>> scan(ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> scan(KeyStreamingChannel<K> channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> scan(KeyStreamingChannel<K> channel, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> scan(KeyStreamingChannel<K> channel, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> scan(KeyStreamingChannel<K> channel, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<AggregationReply<K, V>> ftAggregate(String index, V query, AggregateArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<AggregationReply<K, V>> ftAggregate(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<SearchReply<K, V>> ftSearch(String index, V query, SearchArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<SearchReply<K, V>> ftSearch(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<HybridReply<K, V>> ftHybrid(String index, HybridArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftExplain(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftExplain(String index, V query, ExplainArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> ftTagvals(String index, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<SpellCheckResult<V>> ftSpellcheck(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<SpellCheckResult<V>> ftSpellcheck(String index, V query, SpellCheckArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> ftDictadd(String dict, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> ftDictdel(String dict, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> ftDictdump(String dict) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftAliasadd(String alias, String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftAliasupdate(String alias, String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftAliasdel(String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> ftList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftCreate(String index, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftCreate(String index, CreateArgs<K, V> arguments, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftAlter(String index, boolean skipInitialScan, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftAlter(String index, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftDropindex(String index, boolean deleteDocumentKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftDropindex(String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, List<V>>> ftSyndump(String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftSynupdate(String index, V synonymGroupId, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftSynupdate(String index, V synonymGroupId, SynUpdateArgs<K, V> args, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<AggregationReply<K, V>> ftCursorread(String index, Cursor cursor, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<AggregationReply<K, V>> ftCursorread(String index, Cursor cursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftCursordel(String index, Cursor cursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <R> RedisFuture<R> routeKeyless(Supplier<RedisFuture<R>> superCall, Function<RedisAsyncCommands<K, V>, CompletionStage<R>> routedCall, ProtocolKeyword commandType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <R> RedisFuture<R> routeKeyless(Supplier<RedisFuture<R>> superCall, BiFunction<String, RedisClusterAsyncCommands<K, V>, CompletionStage<R>> routedCall, ProtocolKeyword commandType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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

    private <T extends ScanCursor> RedisFuture<T> clusterScan(ScanCursor cursor, BiFunction<RedisKeyAsyncCommands<K, V>, ScanCursor, RedisFuture<T>> scanFunction, ScanCursorMapper<RedisFuture<T>> resultMapper) {
        return clusterScan(getStatefulConnection(), cursor, scanFunction, resultMapper);
    }

    protected <T> Map<String, CompletableFuture<T>> executeOnUpstream(Function<RedisClusterAsyncCommands<K, V>, RedisFuture<T>> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Map<String, CompletableFuture<T>> executeOnNodes(Function<RedisClusterAsyncCommands<K, V>, RedisFuture<T>> function, Function<RedisClusterNode, Boolean> filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RedisClusterAsyncCommands<K, V> findConnectionBySlot(int slot) {
        RedisClusterNode node = getStatefulConnection().getPartitions().getPartitionBySlot(slot);
        if (node != null) {
            return getConnection(node.getUri().getHost(), node.getUri().getPort());
        }
        return null;
    }

    private AsyncClusterConnectionProvider getConnectionProvider() {
        ClusterDistributionChannelWriter writer = (ClusterDistributionChannelWriter) getStatefulConnection().getChannelWriter();
        return (AsyncClusterConnectionProvider) writer.getClusterConnectionProvider();
    }

    static <T extends ScanCursor, K, V> RedisFuture<T> clusterScan(StatefulRedisClusterConnection<K, V> connection, ScanCursor cursor, BiFunction<RedisKeyAsyncCommands<K, V>, ScanCursor, RedisFuture<T>> scanFunction, ScanCursorMapper<RedisFuture<T>> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
