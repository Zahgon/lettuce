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

import io.lettuce.core.GeoArgs.Unit;
import io.lettuce.core.api.StatefulConnection;
import io.lettuce.core.api.reactive.*;
import io.lettuce.core.array.*;
import io.lettuce.core.cluster.api.reactive.RedisClusterReactiveCommands;
import io.lettuce.core.cluster.models.partitions.ClusterPartitionParser;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.codec.Base16;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.json.JsonParser;
import io.lettuce.core.json.JsonPath;
import io.lettuce.core.json.JsonType;
import io.lettuce.core.json.JsonValue;
import io.lettuce.core.json.arguments.JsonGetArgs;
import io.lettuce.core.json.arguments.JsonMsetArgs;
import io.lettuce.core.json.arguments.JsonRangeArgs;
import io.lettuce.core.json.arguments.JsonSetArgs;
import io.lettuce.core.models.stream.ClaimedMessages;
import io.lettuce.core.models.stream.PendingMessage;
import io.lettuce.core.models.stream.PendingMessages;
import io.lettuce.core.models.stream.StreamEntryDeletionResult;
import io.lettuce.core.output.CommandOutput;
import io.lettuce.core.output.KeyStreamingChannel;
import io.lettuce.core.output.KeyValueStreamingChannel;
import io.lettuce.core.output.ScoredValueStreamingChannel;
import io.lettuce.core.output.ValueStreamingChannel;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ProtocolKeyword;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.protocol.TracedCommand;
import io.lettuce.core.resource.ClientResources;
import io.lettuce.core.search.AggregationReply;
import io.lettuce.core.search.AggregationReply.Cursor;
import io.lettuce.core.search.HybridReply;
import io.lettuce.core.search.SearchReply;
import io.lettuce.core.search.SpellCheckResult;
import io.lettuce.core.search.Suggestion;
import io.lettuce.core.search.arguments.AggregateArgs;
import io.lettuce.core.search.arguments.CreateArgs;
import io.lettuce.core.search.arguments.ExplainArgs;
import io.lettuce.core.search.arguments.FieldArgs;
import io.lettuce.core.search.arguments.hybrid.HybridArgs;
import io.lettuce.core.search.arguments.SearchArgs;
import io.lettuce.core.search.arguments.SpellCheckArgs;
import io.lettuce.core.search.arguments.SugAddArgs;
import io.lettuce.core.search.arguments.SugGetArgs;
import io.lettuce.core.search.arguments.SynUpdateArgs;
import io.lettuce.core.tracing.TraceContext;
import io.lettuce.core.tracing.TraceContextProvider;
import io.lettuce.core.tracing.Tracing;
import io.lettuce.core.vector.RawVector;
import io.lettuce.core.vector.VSimScoreAttribs;
import io.lettuce.core.vector.VectorMetadata;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.concurrent.ImmediateEventExecutor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import static io.lettuce.core.ClientOptions.DEFAULT_JSON_PARSER;
import static io.lettuce.core.protocol.CommandType.EXEC;
import static io.lettuce.core.protocol.CommandType.GEORADIUSBYMEMBER_RO;
import static io.lettuce.core.protocol.CommandType.GEORADIUS_RO;

/**
 * A reactive and thread-safe API for a Redis connection.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Mark Paluch
 * @author Nikolai Perevozchikov
 * @author Tugdual Grall
 * @author dengliming
 * @author Andrey Shlykov
 * @author Ali Takavci
 * @author Tihomir Mateev
 * @author SeugnSu Kim
 * @since 4.0
 */
public abstract class AbstractRedisReactiveCommands<K, V> implements RedisAclReactiveCommands<K, V>, RedisHashReactiveCommands<K, V>, RedisKeyReactiveCommands<K, V>, RedisStringReactiveCommands<K, V>, RedisListReactiveCommands<K, V>, RedisSetReactiveCommands<K, V>, RedisSortedSetReactiveCommands<K, V>, RedisScriptingReactiveCommands<K, V>, RedisServerReactiveCommands<K, V>, RedisHLLReactiveCommands<K, V>, BaseRedisReactiveCommands<K, V>, RedisTransactionalReactiveCommands<K, V>, RedisGeoReactiveCommands<K, V>, RedisClusterReactiveCommands<K, V>, RedisJsonReactiveCommands<K, V>, RedisVectorSetReactiveCommands<K, V>, RediSearchReactiveCommands<K, V>, RedisArrayReactiveCommands<K, V> {

    private final StatefulConnection<K, V> connection;

    private final RedisCommandBuilder<K, V> commandBuilder;

    private final RedisJsonCommandBuilder<K, V> jsonCommandBuilder;

    private final RediSearchCommandBuilder<K, V> searchCommandBuilder;

    private final RedisVectorSetCommandBuilder<K, V> vectorSetCommandBuilder;

    private final RedisArrayCommandBuilder<K, V> arrayCommandBuilder;

    private final Supplier<JsonParser> parser;

    private final ClientResources clientResources;

    private final boolean tracingEnabled;

    private volatile EventExecutorGroup scheduler;

    /**
     * Initialize a new instance.
     *
     * @param connection the connection to operate on.
     * @param codec the codec for command encoding.
     * @param parser the implementation of the {@link JsonParser} to use
     */
    public AbstractRedisReactiveCommands(StatefulConnection<K, V> connection, RedisCodec<K, V> codec, Supplier<JsonParser> parser) {
        this.connection = connection;
        this.parser = parser;
        this.commandBuilder = new RedisCommandBuilder<>(codec);
        this.jsonCommandBuilder = new RedisJsonCommandBuilder<>(codec, parser);
        this.vectorSetCommandBuilder = new RedisVectorSetCommandBuilder<>(codec, parser);
        this.searchCommandBuilder = new RediSearchCommandBuilder<>(codec);
        this.arrayCommandBuilder = new RedisArrayCommandBuilder<>(codec);
        this.clientResources = connection.getResources();
        this.tracingEnabled = clientResources.tracing().isEnabled();
    }

    /**
     * Initialize a new instance.
     *
     * @param connection the connection to operate on.
     * @param codec the codec for command encoding.
     */
    public AbstractRedisReactiveCommands(StatefulConnection<K, V> connection, RedisCodec<K, V> codec) {
        this(connection, codec, DEFAULT_JSON_PARSER);
    }

    private EventExecutorGroup getScheduler() {
        EventExecutorGroup scheduler = this.scheduler;
        if (scheduler != null) {
            return scheduler;
        }
        EventExecutorGroup schedulerToUse = ImmediateEventExecutor.INSTANCE;
        if (connection.getOptions().isPublishOnScheduler()) {
            schedulerToUse = connection.getResources().eventExecutorGroup();
        }
        return this.scheduler = schedulerToUse;
    }

    @Override
    public JsonParser getJsonParser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Set<AclCategory>> aclCat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Set<CommandType>> aclCat(AclCategory category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> aclDeluser(String... usernames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> aclDryRun(String username, String command, String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> aclDryRun(String username, RedisCommand<K, V, ?> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> aclGenpass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> aclGenpass(int bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<List<Object>> aclGetuser(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> aclList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> aclLoad() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Map<String, Object>> aclLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Map<String, Object>> aclLog(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> aclLogReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> aclSave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> aclSetuser(String username, AclSetuserArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> aclUsers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> aclWhoami() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> append(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> asking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> auth(CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> auth(String username, CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> bgrewriteaof() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> bgsave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitcount(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitcount(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Value<Long>> bitfield(K key, BitFieldArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitopAnd(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitopNot(K destination, K source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitopOr(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitopXor(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitopDiff(K destination, K sourceKey, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitopDiff1(K destination, K sourceKey, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitopAndor(K destination, K sourceKey, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitopOne(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitpos(K key, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitpos(K key, boolean state, long start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> bitpos(K key, boolean state, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> blmove(K source, K destination, LMoveArgs args, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> blmove(K source, K destination, LMoveArgs args, double timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, List<V>>> blmpop(long timeout, LMPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, List<V>>> blmpop(double timeout, LMPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, V>> blpop(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, V>> blpop(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, V>> brpop(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, V>> brpop(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> brpoplpush(long timeout, K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> brpoplpush(double timeout, K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clientCaching(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<K> clientGetname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> clientGetredir() {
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
    public Mono<String> clientNoEvict(boolean on) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> clientId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clientPause(long timeout) {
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
    public Mono<String> clientTracking(TrackingArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<TrackingInfo> clientTrackinginfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> clientUnblock(long id, UnblockType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterAddSlots(int... slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterAddSlotsRange(Range<Integer>... ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterBumpepoch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> clusterCountFailureReports(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> clusterCountKeysInSlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterDelSlots(int... slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterDelSlotsRange(Range<Integer>... ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterFailover(boolean force) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterFailover(boolean force, boolean takeOver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterFlushslots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterForget(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> clusterGetKeysInSlot(int slot, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> clusterKeyslot(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterMeet(String ip, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterMyId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extract the current node's ID by parsing {@code CLUSTER NODES} output.
     *
     * @return Mono containing the node ID if found, or error if no node has the MYSELF flag
     */
    private Mono<String> clusterMyIdFromClusterNodes() throws RedisException {
        return clusterNodes().map(nodes -> ClusterPartitionParser.parse(nodes).stream().filter(node -> node.is(RedisClusterNode.NodeFlag.MYSELF)).findFirst().map(RedisClusterNode::getNodeId).orElseThrow(() -> new RedisException("Failed to determine cluster node id")));
    }

    @Override
    public Mono<String> clusterMyShardId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterReplicate(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> clusterReplicas(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterReset(boolean hard) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterSaveconfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterSetConfigEpoch(long configEpoch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterSetSlotImporting(int slot, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterSetSlotMigrating(int slot, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterSetSlotNode(int slot, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> clusterSetSlotStable(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<List<Object>> clusterShards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> clusterSlaves(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> clusterSlots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> command() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> commandCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> commandInfo(String... commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> commandInfo(CommandType... commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<String, String>> configGet(String parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<String, String>> configGet(String... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> configResetstat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> configRewrite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> configSet(String parameter, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> configSet(Map<String, String> kvs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T, R> Flux<R> createDissolvingFlux(Supplier<RedisCommand<K, V, T>> commandSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> Flux<T> createFlux(Supplier<RedisCommand<K, V, T>> commandSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> Flux<T> createFlux(Supplier<RedisCommand<K, V, T>> commandSupplier, boolean dissolve) {
        if (tracingEnabled) {
            return withTraceContext().flatMapMany(it -> Flux.from(new RedisPublisher<>(decorate(commandSupplier, it), connection, dissolve, getScheduler().next())));
        }
        return Flux.from(new RedisPublisher<>(commandSupplier, connection, dissolve, getScheduler().next()));
    }

    private Mono<TraceContext> withTraceContext() {
        return Tracing.getContext().switchIfEmpty(Mono.fromSupplier(() -> clientResources.tracing().initialTraceContextProvider())).flatMap(TraceContextProvider::getTraceContextLater).defaultIfEmpty(TraceContext.EMPTY);
    }

    protected <T> Mono<T> createMono(CommandType type, CommandOutput<K, V, T> output, CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> Mono<T> createMono(Supplier<RedisCommand<K, V, T>> commandSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> Supplier<RedisCommand<K, V, T>> decorate(Supplier<RedisCommand<K, V, T>> commandSupplier, TraceContext traceContext) {
        return () -> new TracedCommand<>(commandSupplier.get(), traceContext);
    }

    @Override
    public Mono<Long> dbsize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> debugCrashAndRecover(Long delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> debugHtstats(int db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> debugObject(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> debugOom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> debugReload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> debugRestart(Long delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> debugSdslen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> debugSegfault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> decr(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> decrby(K key, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> del(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Long> del(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> delex(K key, CompareCondition<V> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String digest(String script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String digest(byte[] script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> discard() {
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
    public Mono<byte[]> dump(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> echo(V msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Flux<T> eval(String script, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Flux<T> eval(byte[] script, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Flux<T> eval(String script, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Flux<T> eval(byte[] script, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Flux<T> evalReadOnly(String script, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Flux<T> evalReadOnly(byte[] script, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Flux<T> evalsha(String digest, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Flux<T> evalsha(String digest, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Flux<T> evalshaReadOnly(String digest, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<TransactionResult> exec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Boolean> exists(K key) {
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
    public Mono<Boolean> expire(K key, long seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> expire(K key, long seconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> expire(K key, Duration seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> expire(K key, Duration seconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpire(K key, long seconds, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpire(K key, long seconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpire(K key, Duration seconds, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpire(K key, Duration seconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> expireat(K key, long timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> expireat(K key, long timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> expireat(K key, Date timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> expireat(K key, Date timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> expireat(K key, Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> expireat(K key, Instant timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpireat(K key, long timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpireat(K key, long timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpireat(K key, Date timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpireat(K key, Date timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpireat(K key, Instant timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpireat(K key, Instant timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> expiretime(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hexpiretime(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> httl(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpire(K key, long milliseconds, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpire(K key, long milliseconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpire(K key, Duration milliseconds, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpire(K key, Duration milliseconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpireat(K key, Date timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpireat(K key, Date timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpireat(K key, Instant timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpireat(K key, Instant timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpireat(K key, long timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpireat(K key, long timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpexpiretime(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpttl(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Flux<T> fcall(String function, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Flux<T> fcall(String function, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Flux<T> fcallReadOnly(String function, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> Flux<T> fcallReadOnly(String function, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> functionLoad(String functionCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> functionLoad(String functionCode, boolean replace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<byte[]> functionDump() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> functionRestore(byte[] dump) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> functionRestore(byte[] dump, FunctionRestoreMode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> functionFlush(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> functionKill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Map<String, Object>> functionList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Map<String, Object>> functionList(String libraryName) {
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
    public Mono<String> flushdbAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> hotkeysStart(HotkeysArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> hotkeysStop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> hotkeysReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<HotkeysReply> hotkeysGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> geoadd(K key, double longitude, double latitude, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> geoadd(K key, double longitude, double latitude, V member, GeoAddArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> geoadd(K key, Object... lngLatMember) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> geoadd(K key, GeoValue<V>... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> geoadd(K key, GeoAddArgs args, Object... lngLatMember) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> geoadd(K key, GeoAddArgs args, GeoValue<V>... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Double> geodist(K key, V from, V to, Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Value<String>> geohash(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Value<GeoCoordinates>> geopos(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> georadius(K key, double longitude, double latitude, double distance, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<GeoWithin<V>> georadius(K key, double longitude, double latitude, double distance, GeoArgs.Unit unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> georadius(K key, double longitude, double latitude, double distance, Unit unit, GeoRadiusStoreArgs<K> geoRadiusStoreArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Flux<V> georadius_ro(K key, double longitude, double latitude, double distance, Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Flux<GeoWithin<V>> georadius_ro(K key, double longitude, double latitude, double distance, Unit unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> georadiusbymember(K key, V member, double distance, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<GeoWithin<V>> georadiusbymember(K key, V member, double distance, GeoArgs.Unit unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> georadiusbymember(K key, V member, double distance, Unit unit, GeoRadiusStoreArgs<K> geoRadiusStoreArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Flux<V> georadiusbymember_ro(K key, V member, double distance, Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Flux<GeoWithin<V>> georadiusbymember_ro(K key, V member, double distance, Unit unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> geosearch(K key, GeoSearch.GeoRef<K> reference, GeoSearch.GeoPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<GeoWithin<V>> geosearch(K key, GeoSearch.GeoRef<K> reference, GeoSearch.GeoPredicate predicate, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> geosearchstore(K destination, K key, GeoSearch.GeoRef<K> reference, GeoSearch.GeoPredicate predicate, GeoArgs geoArgs, boolean storeDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> get(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> digestKey(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StatefulConnection<K, V> getConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> getbit(K key, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> getdel(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> getex(K key, GetExArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> getrange(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> getset(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hdel(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> hexists(K key, K field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> hget(K key, K field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<KeyValue<K, V>> hgetall(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hgetall(KeyValueStreamingChannel<K, V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hincrby(K key, K field, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Double> hincrbyfloat(K key, K field, double amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> hkeys(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hkeys(KeyStreamingChannel<K> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<KeyValue<K, V>> hmget(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hmget(KeyValueStreamingChannel<K, V> channel, K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<K> hrandfield(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> hrandfield(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, V>> hrandfieldWithvalues(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<KeyValue<K, V>> hrandfieldWithvalues(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> hmset(K key, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<MapScanCursor<K, V>> hscan(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyScanCursor<K>> hscanNovalues(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<MapScanCursor<K, V>> hscan(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyScanCursor<K>> hscanNovalues(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<MapScanCursor<K, V>> hscan(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyScanCursor<K>> hscanNovalues(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<MapScanCursor<K, V>> hscan(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyScanCursor<K>> hscanNovalues(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> hscan(KeyValueStreamingChannel<K, V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> hscanNovalues(KeyStreamingChannel<K> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> hscan(KeyValueStreamingChannel<K, V> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> hscanNovalues(KeyStreamingChannel<K> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> hscan(KeyValueStreamingChannel<K, V> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> hscanNovalues(KeyStreamingChannel<K> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> hscan(KeyValueStreamingChannel<K, V> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> hscanNovalues(KeyStreamingChannel<K> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> hset(K key, K field, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hset(K key, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hsetex(K key, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hsetex(K key, HSetExArgs hSetExArgs, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<KeyValue<K, V>> hgetex(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<KeyValue<K, V>> hgetex(K key, HGetExArgs hGetExArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hgetex(KeyValueStreamingChannel<K, V> channel, K key, HGetExArgs hGetExArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<KeyValue<K, V>> hgetdel(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hgetdel(KeyValueStreamingChannel<K, V> channel, K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> hsetnx(K key, K field, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hstrlen(K key, K field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> hvals(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> hvals(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> incr(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> incrby(K key, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Double> incrbyfloat(K key, double amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<IncrexValue<Long>> increx(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<IncrexValue<Long>> increx(K key, long amount, IncrexArgs increxArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<IncrexValue<Double>> increx(K key, double amount, IncrexFloatArgs increxArgs) {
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

    @Override
    public Mono<String> ftCreate(String index, CreateArgs<K, V> options, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftCreate(String index, List<FieldArgs<K>> fieldArgs) {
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
    public Mono<String> ftAlter(String index, boolean skipInitialScan, List<FieldArgs<K>> fieldArgs) {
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
    public Mono<String> ftExplain(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftExplain(String index, V query, ExplainArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> ftList() {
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
    public Mono<Long> ftSugadd(K key, V string, double score) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> ftSugadd(K key, V string, double score, SugAddArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> ftSugdel(K key, V string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Suggestion<V>> ftSugget(K key, V prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Suggestion<V>> ftSugget(K key, V prefix, SugGetArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> ftSuglen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftAlter(String index, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ftCursordel(String index, Cursor cursor) {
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
    public Mono<AggregationReply<K, V>> ftAggregate(String index, V query, AggregateArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<AggregationReply<K, V>> ftAggregate(String index, V query) {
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
    public Flux<Long> jsonArrappend(K key, JsonPath jsonPath, JsonValue... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrappend(K key, JsonValue... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrappend(K key, JsonPath jsonPath, String... jsonStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrappend(K key, String... jsonStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrindex(K key, JsonPath jsonPath, JsonValue value, JsonRangeArgs range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrindex(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrindex(K key, JsonPath jsonPath, String jsonString, JsonRangeArgs range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrindex(K key, JsonPath jsonPath, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrinsert(K key, JsonPath jsonPath, int index, JsonValue... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrinsert(K key, JsonPath jsonPath, int index, String... jsonStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrlen(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<JsonValue> jsonArrpop(K key, JsonPath jsonPath, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<JsonValue> jsonArrpop(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<JsonValue> jsonArrpop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> jsonArrpopRaw(K key, JsonPath jsonPath, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> jsonArrpopRaw(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> jsonArrpopRaw(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonArrtrim(K key, JsonPath jsonPath, JsonRangeArgs range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> jsonClear(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> jsonClear(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> jsonDel(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> jsonGetRaw(K key, JsonGetArgs options, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> jsonGetRaw(K key, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> jsonDel(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<JsonValue> jsonGet(K key, JsonGetArgs options, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<JsonValue> jsonGet(K key, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> jsonMerge(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> jsonMerge(K key, JsonPath jsonPath, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<JsonValue> jsonMGet(JsonPath jsonPath, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> jsonMSet(List<JsonMsetArgs<K, V>> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<String> jsonMGetRaw(JsonPath jsonPath, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Number> jsonNumincrby(K key, JsonPath jsonPath, Number number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> jsonObjkeys(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> jsonObjkeys(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonObjlen(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonObjlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> jsonSet(K key, JsonPath jsonPath, JsonValue value, JsonSetArgs options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> jsonSet(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> jsonSet(K key, JsonPath jsonPath, String jsonString, JsonSetArgs options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> jsonSet(K key, JsonPath jsonPath, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonStrappend(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonStrappend(K key, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonStrappend(K key, JsonPath jsonPath, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonStrappend(K key, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonStrlen(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonStrlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> jsonToggle(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<JsonType> jsonType(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<JsonType> jsonType(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> vadd(K key, V element, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> vadd(K key, int dimensionality, V element, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> vadd(K key, V element, VAddArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> vadd(K key, int dimensionality, V element, VAddArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> vcard(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> vClearAttributes(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> vdim(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Double> vemb(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<RawVector> vembRaw(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> vgetattr(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<JsonValue> vgetattrAsJsonValue(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<VectorMetadata> vinfo(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> vlinks(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, Double>> vlinksWithScores(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> vrandmember(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> vrandmember(K key, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> vrem(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> vsetattr(K key, V element, String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> vsetattr(K key, V element, JsonValue json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> vsim(K key, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> vsim(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> vsim(K key, VSimArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> vsim(K key, VSimArgs args, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, Double>> vsimWithScore(K key, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, Double>> vsimWithScore(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, Double>> vsimWithScore(K key, VSimArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, Double>> vsimWithScore(K key, VSimArgs args, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, VSimArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, VSimArgs args, V element) {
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
        return createDissolvingFlux(() -> commandBuilder.keysLegacy(pattern));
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
     * @deprecated Use {@link #keys(KeyStreamingChannel, String)} instead. This legacy overload will be removed in a later
     *             version.
     */
    @Deprecated
    @Override
    public Mono<Long> keysLegacy(KeyStreamingChannel<K> channel, K pattern) {
        return createMono(() -> commandBuilder.keysLegacy(channel, pattern));
    }

    @Override
    public Mono<Date> lastsave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> lindex(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> linsert(K key, boolean before, V pivot, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> llen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> lmove(K source, K destination, LMoveArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, List<V>>> lmpop(LMPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> lpop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> lpop(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> lpos(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> lpos(K key, V value, LPosArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> lpos(K key, V value, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> lpos(K key, V value, int count, LPosArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> lpush(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> lpushx(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> lrange(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> lrange(ValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> lrem(K key, long count, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> lset(K key, long index, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ltrim(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> memoryUsage(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<KeyValue<K, V>> mget(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Flux<KeyValue<K, V>> mget(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> mget(KeyValueStreamingChannel<K, V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Long> mget(ValueStreamingChannel<V> channel, Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Long> mget(KeyValueStreamingChannel<K, V> channel, Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> migrate(String host, int port, K key, int db, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> migrate(String host, int port, int db, long timeout, MigrateArgs<K> migrateArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> move(K key, int db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> mset(Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> msetnx(Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> msetex(Map<K, V> map, MSetExArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> multi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> objectEncoding(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> objectFreq(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> objectIdletime(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> objectRefcount(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> persist(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> hpersist(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpire(K key, long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpire(K key, long milliseconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpire(K key, Duration milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpire(K key, Duration milliseconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpireat(K key, Date timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpireat(K key, Date timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpireat(K key, Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpireat(K key, Instant timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpireat(K key, long timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> pexpireat(K key, long timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> pexpiretime(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> pfadd(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Long> pfadd(K key, V value, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> pfcount(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Long> pfcount(K key, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> pfmerge(K destkey, K... sourcekeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<String> pfmerge(K destkey, K sourceKey, K... sourcekeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> ping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> psetex(K key, long milliseconds, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> pttl(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> publish(K channel, V message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> pubsubChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> pubsubChannels(K channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> pubsubNumpat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<K, Long>> pubsubNumsub(K... channels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> pubsubShardChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<K> pubsubShardChannels(K pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Map<K, Long>> pubsubShardNumsub(K... shardChannels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> quit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<K> randomkey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> readOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> readWrite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> rename(K key, K newKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> renamenx(K key, K newKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> replicaof(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> replicaofNoOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> restore(K key, long ttl, byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> restore(K key, byte[] value, RestoreArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> role() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> rpop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> rpop(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> rpoplpush(K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> rpush(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> rpushx(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sadd(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> save() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
    public Mono<Long> scard(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Boolean> scriptExists(String... digests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> scriptFlush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> scriptFlush(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> scriptKill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> scriptLoad(String script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> scriptLoad(byte[] script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> sdiff(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sdiff(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sdiffstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<String> select(int db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> set(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> set(K key, V value, SetArgs setArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> setGet(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> setGet(K key, V value, SetArgs setArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTimeout(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> setbit(K key, long offset, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> setex(K key, long seconds, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> setnx(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> setrange(K key, long offset, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> shutdown(boolean save) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Void> shutdown(ShutdownArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> sinter(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sinter(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sintercard(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sintercard(long limit, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sinterstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> sismember(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> slaveof(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> slaveofNoOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> slowlogGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> slowlogGet(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> slowlogLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> slowlogReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> smembers(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> smembers(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Boolean> smismember(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> smove(K source, K destination, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> sort(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sort(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> sort(K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sort(ValueStreamingChannel<V> channel, K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> sortReadOnly(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sortReadOnly(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> sortReadOnly(K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sortReadOnly(ValueStreamingChannel<V> channel, K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sortStore(K key, SortArgs sortArgs, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> spop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> spop(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> spublish(K shardChannel, V message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> srandmember(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> srandmember(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> srandmember(ValueStreamingChannel<V> channel, K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> srem(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ValueScanCursor<V>> sscan(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ValueScanCursor<V>> sscan(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ValueScanCursor<V>> sscan(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ValueScanCursor<V>> sscan(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> sscan(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> sscan(ValueStreamingChannel<V> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> sscan(ValueStreamingChannel<V> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> sscan(ValueStreamingChannel<V> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> strlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StringMatchResult> stralgoLcs(StrAlgoArgs strAlgoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StringMatchResult> lcs(LcsArgs lcsArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> sunion(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sunion(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> sunionstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<String> swapdb(int db1, int db2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> time() {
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
    public Mono<Long> ttl(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> type(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> unlink(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Long> unlink(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> copy(K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> copy(K source, K destination, CopyArgs copyArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> unwatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> waitForReplication(int replicas, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> watch(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> xack(K key, K group, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamEntryDeletionResult> xackdel(K key, K group, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamEntryDeletionResult> xackdel(K key, K group, StreamDeletionPolicy policy, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> xnack(K key, K group, XNackMode mode, String messageId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> xnack(K key, K group, XNackMode mode, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> xadd(K key, Map<K, V> body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> xadd(K key, XAddArgs args, Map<K, V> body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> xadd(K key, Object... keysAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> xadd(K key, XAddArgs args, Object... keysAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ClaimedMessages<K, V>> xautoclaim(K key, XAutoClaimArgs<K> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> xcfgset(K key, XCfgSetArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xclaim(K key, Consumer<K> consumer, long minIdleTime, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xclaim(K key, Consumer<K> consumer, XClaimArgs args, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> xdel(K key, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamEntryDeletionResult> xdelex(K key, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamEntryDeletionResult> xdelex(K key, StreamDeletionPolicy policy, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> xgroupCreate(XReadArgs.StreamOffset<K> streamOffset, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> xgroupCreate(XReadArgs.StreamOffset<K> streamOffset, K group, XGroupCreateArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> xgroupCreateconsumer(K key, Consumer<K> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> xgroupDelconsumer(K key, Consumer<K> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Boolean> xgroupDestroy(K key, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<String> xgroupSetid(XReadArgs.StreamOffset<K> streamOffset, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> xinfoStream(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> xinfoGroups(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Object> xinfoConsumers(K key, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> xlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<PendingMessages> xpending(K key, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<PendingMessage> xpending(K key, K group, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<PendingMessage> xpending(K key, Consumer<K> consumer, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<PendingMessage> xpending(K key, XPendingArgs<K> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xrange(K key, Range<String> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xrange(K key, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xread(XReadArgs.StreamOffset<K>... streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xread(XReadArgs args, XReadArgs.StreamOffset<K>... streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xreadgroup(Consumer<K> consumer, XReadArgs.StreamOffset<K>... streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xreadgroup(Consumer<K> consumer, XReadArgs args, XReadArgs.StreamOffset<K>... streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xrevrange(K key, Range<String> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<StreamMessage<K, V>> xrevrange(K key, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> xtrim(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> xtrim(K key, boolean approximateTrimming, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> xtrim(K key, XTrimArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, ScoredValue<V>>> bzmpop(long timeout, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, List<ScoredValue<V>>>> bzmpop(long timeout, long count, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, ScoredValue<V>>> bzmpop(double timeout, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, List<ScoredValue<V>>>> bzmpop(double timeout, int count, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, ScoredValue<V>>> bzpopmin(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, ScoredValue<V>>> bzpopmin(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, ScoredValue<V>>> bzpopmax(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, ScoredValue<V>>> bzpopmax(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zadd(K key, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zadd(K key, Object... scoresAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zadd(K key, ScoredValue<V>... scoredValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zadd(K key, ZAddArgs zAddArgs, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zadd(K key, ZAddArgs zAddArgs, Object... scoresAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zadd(K key, ZAddArgs zAddArgs, ScoredValue<V>... scoredValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Double> zaddincr(K key, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Double> zaddincr(K key, ZAddArgs zAddArgs, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zcard(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Mono<Long> zcount(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zcount(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zcount(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zdiff(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zdiffstore(K destKey, K... srcKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zdiffWithScores(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Double> zincrby(K key, double amount, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zinter(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zinter(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zintercard(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zintercard(long limit, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zinterWithScores(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zinterWithScores(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zinterstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zinterstore(K destination, ZStoreArgs zStoreArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zlexcount(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zlexcount(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<List<Double>> zmscore(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, ScoredValue<V>>> zmpop(ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<KeyValue<K, List<ScoredValue<V>>>> zmpop(int count, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ScoredValue<V>> zpopmin(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zpopmin(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ScoredValue<V>> zpopmax(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zpopmax(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> zrandmember(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrandmember(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ScoredValue<V>> zrandmemberWithScores(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrandmemberWithScores(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrange(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrange(ValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrangeWithScores(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangeWithScores(ScoredValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebylex(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebylex(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebylex(K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebylex(K key, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebyscore(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebyscore(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebyscore(K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebyscore(K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebyscore(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrangebyscore(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrangebyscoreWithScores(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrangebyscoreWithScores(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrangebyscoreWithScores(K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrangebyscoreWithScores(K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrangebyscoreWithScores(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrangebyscoreWithScores(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangestore(K dstKey, K srcKey, Range<Long> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangestorebylex(K dstKey, K srcKey, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrangestorebyscore(K dstKey, K srcKey, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrank(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ScoredValue<Long>> zrankWithScore(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrem(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zremrangebylex(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zremrangebylex(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zremrangebyrank(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zremrangebyscore(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zremrangebyscore(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zremrangebyscore(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrevrange(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrange(ValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrevrangeWithScores(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangeWithScores(ScoredValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrevrangebylex(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrevrangebylex(K key, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrevrangebyscore(K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrevrangebyscore(K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrevrangebyscore(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrevrangebyscore(K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrevrangebyscore(K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zrevrangebyscore(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrevrangebyscoreWithScores(K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrevrangebyscoreWithScores(K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrevrangebyscoreWithScores(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrevrangebyscoreWithScores(K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrevrangebyscoreWithScores(K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zrevrangebyscoreWithScores(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangestore(K dstKey, K srcKey, Range<Long> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangestorebylex(K dstKey, K srcKey, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrangestorebyscore(K dstKey, K srcKey, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zrevrank(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ScoredValue<Long>> zrevrankWithScore(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ScoredValueScanCursor<V>> zscan(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ScoredValueScanCursor<V>> zscan(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ScoredValueScanCursor<V>> zscan(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ScoredValueScanCursor<V>> zscan(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> zscan(ScoredValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> zscan(ScoredValueStreamingChannel<V> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> zscan(ScoredValueStreamingChannel<V> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<StreamScanCursor> zscan(ScoredValueStreamingChannel<V> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Double> zscore(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zunion(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> zunion(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zunionWithScores(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<ScoredValue<V>> zunionWithScores(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zunionstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> zunionstore(K destination, ZStoreArgs zStoreArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<List<Map<String, Object>>> clusterLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] encodeFunction(String functionCode) {
        LettuceAssert.notNull(functionCode, "Function code must not be null");
        LettuceAssert.notEmpty(functionCode, "Function code script must not be empty");
        return functionCode.getBytes(getConnection().getOptions().getScriptCharset());
    }

    private byte[] encodeScript(String script) {
        LettuceAssert.notNull(script, "Lua script must not be null");
        LettuceAssert.notEmpty(script, "Lua script must not be empty");
        return script.getBytes(getConnection().getOptions().getScriptCharset());
    }

    // --- Redis Array Commands ---
    @Override
    public Mono<Long> arset(K key, long index, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> arset(K key, long index, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> armset(K key, Map<Long, V> indexValueMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> arget(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Value<V>> armget(K key, long... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> ardel(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> ardel(K key, long... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> ardelrange(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> ardelrange(K key, ArrayIndexRange... ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> arlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> arcount(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Value<V>> argetrange(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> arnext(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> arlastitems(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<V> arlastitems(K key, long count, boolean rev) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<IndexedValue<V>> arscan(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<IndexedValue<V>> arscan(K key, long start, long end, long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<Long> argrep(K key, ArGrepArgs grepArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<IndexedValue<V>> argrepWithValues(K key, ArGrepArgs grepArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<V> aropAggregate(K key, long start, long end, ArAggregateType operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> aropBitwise(K key, long start, long end, ArBitwiseType operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> aropCount(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> aropCount(K key, long start, long end, V matchValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> arinsert(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> arinsert(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> arring(K key, long size, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> arring(K key, long size, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<Long> arseek(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ArrayInfo> arinfo(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Mono<ArrayInfoFull> arinfoFull(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
