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
import io.lettuce.core.api.async.*;
import io.lettuce.core.array.*;
import io.lettuce.core.cluster.PipelinedRedisFuture;
import io.lettuce.core.cluster.api.async.RedisClusterAsyncCommands;
import io.lettuce.core.cluster.models.partitions.ClusterPartitionParser;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.codec.Base16;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.json.JsonParser;
import io.lettuce.core.json.JsonType;
import io.lettuce.core.json.JsonValue;
import io.lettuce.core.json.arguments.JsonGetArgs;
import io.lettuce.core.json.arguments.JsonMsetArgs;
import io.lettuce.core.json.JsonPath;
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
import io.lettuce.core.protocol.AsyncCommand;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ProtocolKeyword;
import io.lettuce.core.protocol.RedisCommand;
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
import io.lettuce.core.vector.RawVector;
import io.lettuce.core.vector.VSimScoreAttribs;
import io.lettuce.core.vector.VectorMetadata;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.Function;
import java.util.function.Supplier;
import static io.lettuce.core.ClientOptions.DEFAULT_JSON_PARSER;
import static io.lettuce.core.protocol.CommandType.EXEC;
import static io.lettuce.core.protocol.CommandType.GEORADIUSBYMEMBER_RO;
import static io.lettuce.core.protocol.CommandType.GEORADIUS_RO;

/**
 * An asynchronous and thread-safe API for a Redis connection.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Will Glozer
 * @author Mark Paluch
 * @author Tugdual Grall
 * @author dengliming
 * @author Andrey Shlykov
 * @author Ali Takavci
 * @author SeugnSu Kim
 */
@SuppressWarnings("unchecked")
public abstract class AbstractRedisAsyncCommands<K, V> implements RedisAclAsyncCommands<K, V>, RedisHashAsyncCommands<K, V>, RedisKeyAsyncCommands<K, V>, RedisStringAsyncCommands<K, V>, RedisListAsyncCommands<K, V>, RedisSetAsyncCommands<K, V>, RedisSortedSetAsyncCommands<K, V>, RedisScriptingAsyncCommands<K, V>, RedisServerAsyncCommands<K, V>, RedisHLLAsyncCommands<K, V>, BaseRedisAsyncCommands<K, V>, RedisTransactionalAsyncCommands<K, V>, RedisGeoAsyncCommands<K, V>, RedisClusterAsyncCommands<K, V>, RedisJsonAsyncCommands<K, V>, RedisVectorSetAsyncCommands<K, V>, RediSearchAsyncCommands<K, V>, RedisArrayAsyncCommands<K, V> {

    private final StatefulConnection<K, V> connection;

    private final RedisCommandBuilder<K, V> commandBuilder;

    private final RedisJsonCommandBuilder<K, V> jsonCommandBuilder;

    private final RediSearchCommandBuilder<K, V> searchCommandBuilder;

    private final RedisVectorSetCommandBuilder<K, V> vectorSetCommandBuilder;

    private final RedisArrayCommandBuilder<K, V> arrayCommandBuilder;

    private final Supplier<JsonParser> parser;

    /**
     * Initialize a new instance.
     *
     * @param connection the connection to operate on
     * @param codec the codec for command encoding
     * @param parser the implementation of the {@link JsonParser} to use
     */
    public AbstractRedisAsyncCommands(StatefulConnection<K, V> connection, RedisCodec<K, V> codec, Supplier<JsonParser> parser) {
        this.parser = parser;
        this.connection = connection;
        this.commandBuilder = new RedisCommandBuilder<>(codec);
        this.jsonCommandBuilder = new RedisJsonCommandBuilder<>(codec, parser);
        this.vectorSetCommandBuilder = new RedisVectorSetCommandBuilder<>(codec, parser);
        this.searchCommandBuilder = new RediSearchCommandBuilder<>(codec);
        this.arrayCommandBuilder = new RedisArrayCommandBuilder<>(codec);
    }

    /**
     * Initialize a new instance.
     *
     * @param connection the connection to operate on
     * @param codec the codec for command encoding
     */
    public AbstractRedisAsyncCommands(StatefulConnection<K, V> connection, RedisCodec<K, V> codec) {
        this(connection, codec, DEFAULT_JSON_PARSER);
    }

    @Override
    public RedisFuture<Set<AclCategory>> aclCat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Set<CommandType>> aclCat(AclCategory category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> aclDeluser(String... usernames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> aclDryRun(String username, String command, String... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> aclDryRun(String username, RedisCommand<K, V, ?> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> aclGenpass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> aclGenpass(int bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> aclGetuser(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> aclList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> aclLoad() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Map<String, Object>>> aclLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Map<String, Object>>> aclLog(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> aclLogReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> aclSave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> aclSetuser(String username, AclSetuserArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> aclUsers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> aclWhoami() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> append(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> asking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> auth(CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<String> auth(char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> auth(String username, CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<String> auth(String username, char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> bgrewriteaof() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> bgsave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitcount(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitcount(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> bitfield(K key, BitFieldArgs bitFieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitopAnd(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitopNot(K destination, K source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitopOr(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitopXor(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitopDiff(K destination, K sourceKey, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitopDiff1(K destination, K sourceKey, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitopAndor(K destination, K sourceKey, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitopOne(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitpos(K key, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitpos(K key, boolean state, long start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> bitpos(K key, boolean state, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> blmove(K source, K destination, LMoveArgs args, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> blmove(K source, K destination, LMoveArgs args, double timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, List<V>>> blmpop(long timeout, LMPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, List<V>>> blmpop(double timeout, LMPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, V>> blpop(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, V>> blpop(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, V>> brpop(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, V>> brpop(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> brpoplpush(long timeout, K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> brpoplpush(double timeout, K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clientCaching(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<K> clientGetname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> clientGetredir() {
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
    public RedisFuture<String> clientNoEvict(boolean on) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> clientId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clientPause(long timeout) {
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
    public RedisFuture<String> clientTracking(TrackingArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<TrackingInfo> clientTrackinginfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> clientUnblock(long id, UnblockType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterAddSlots(int... slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterAddSlotsRange(Range<Integer>... ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterBumpepoch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> clusterCountFailureReports(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> clusterCountKeysInSlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterDelSlots(int... slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterDelSlotsRange(Range<Integer>... ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterFailover(boolean force) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterFailover(boolean force, boolean takeOver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterFlushslots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterForget(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<K>> clusterGetKeysInSlot(int slot, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> clusterKeyslot(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterMeet(String ip, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterMyId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extract the current node's ID by parsing {@code CLUSTER NODES} output.
     *
     * @return CompletableFuture containing the node ID if found, or failed future if no node has the MYSELF flag
     */
    private CompletableFuture<String> clusterMyIdFromClusterNodes() throws RedisException {
        return clusterNodes().toCompletableFuture().thenApply(nodes -> ClusterPartitionParser.parse(nodes).stream().filter(node -> node.is(RedisClusterNode.NodeFlag.MYSELF)).findFirst().map(RedisClusterNode::getNodeId).orElseThrow(() -> new RedisException("Failed to determine cluster node id")));
    }

    @Override
    public RedisFuture<String> clusterMyShardId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterReplicate(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> clusterReplicas(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterReset(boolean hard) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterSaveconfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterSetConfigEpoch(long configEpoch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterSetSlotImporting(int slot, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterSetSlotMigrating(int slot, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterSetSlotNode(int slot, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> clusterSetSlotStable(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> clusterShards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> clusterSlaves(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> clusterSlots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> command() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> commandCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> commandInfo(String... commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> commandInfo(CommandType... commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<String, String>> configGet(String parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<String, String>> configGet(String... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> configResetstat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> configRewrite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> configSet(String parameter, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> configSet(Map<String, String> kvs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> dbsize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> debugCrashAndRecover(Long delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> debugHtstats(int db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> debugObject(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debugOom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> debugReload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> debugRestart(Long delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> debugSdslen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void debugSegfault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> decr(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> decrby(K key, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> del(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<Long> del(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> delex(K key, CompareCondition<V> condition) {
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
    public RedisFuture<String> discard() {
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

    protected <T> RedisFuture<T> dispatch(CommandType type, CommandOutput<K, V, T> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> RedisFuture<T> dispatch(CommandType type, CommandOutput<K, V, T> output, CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T> AsyncCommand<K, V, T> dispatch(RedisCommand<K, V, T> cmd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<byte[]> dump(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> echo(V msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> RedisFuture<T> eval(String script, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> eval(byte[] script, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> RedisFuture<T> eval(String script, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> eval(byte[] script, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> RedisFuture<T> evalReadOnly(String script, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> evalReadOnly(byte[] script, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> RedisFuture<T> evalsha(String digest, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> RedisFuture<T> evalsha(String digest, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> evalshaReadOnly(String digest, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<TransactionResult> exec() {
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
    public RedisFuture<Boolean> expire(K key, long seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> expire(K key, long seconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> expire(K key, Duration seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> expire(K key, Duration seconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpire(K key, long seconds, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpire(K key, long seconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpire(K key, Duration seconds, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpire(K key, Duration seconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> httl(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpire(K key, long milliseconds, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpire(K key, long milliseconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpire(K key, Duration milliseconds, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpire(K key, Duration milliseconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpireat(K key, Date timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpireat(K key, Date timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpireat(K key, Instant timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpireat(K key, Instant timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpireat(K key, long timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpireat(K key, long timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpexpiretime(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpttl(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> expireat(K key, long timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> expireat(K key, long timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> expireat(K key, Date timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> expireat(K key, Date timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> expireat(K key, Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> expireat(K key, Instant timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpireat(K key, long timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpireat(K key, long timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpireat(K key, Date timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpireat(K key, Date timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpireat(K key, Instant timestamp, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpireat(K key, Instant timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> expiretime(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hexpiretime(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> fcall(String function, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> fcall(String function, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> fcallReadOnly(String function, ScriptOutputType type, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisFuture<T> fcallReadOnly(String function, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> functionLoad(String functionCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> functionLoad(String functionCode, boolean replace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<byte[]> functionDump() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> functionRestore(byte[] dump) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> functionRestore(byte[] dump, FunctionRestoreMode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> functionFlush(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> functionKill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Map<String, Object>>> functionList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Map<String, Object>>> functionList(String libraryName) {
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
    public RedisFuture<String> flushdbAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> hotkeysStart(HotkeysArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> hotkeysStop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> hotkeysReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<HotkeysReply> hotkeysGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> geoadd(K key, double longitude, double latitude, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> geoadd(K key, double longitude, double latitude, V member, GeoAddArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> geoadd(K key, Object... lngLatMember) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> geoadd(K key, GeoValue<V>... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> geoadd(K key, GeoAddArgs args, Object... lngLatMember) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> geoadd(K key, GeoAddArgs args, GeoValue<V>... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Double> geodist(K key, V from, V to, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Value<String>>> geohash(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<GeoCoordinates>> geopos(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Set<V>> georadius(K key, double longitude, double latitude, double distance, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<GeoWithin<V>>> georadius(K key, double longitude, double latitude, double distance, GeoArgs.Unit unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> georadius(K key, double longitude, double latitude, double distance, Unit unit, GeoRadiusStoreArgs<K> geoRadiusStoreArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RedisFuture<Set<V>> georadius_ro(K key, double longitude, double latitude, double distance, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RedisFuture<List<GeoWithin<V>>> georadius_ro(K key, double longitude, double latitude, double distance, GeoArgs.Unit unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Set<V>> georadiusbymember(K key, V member, double distance, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<GeoWithin<V>>> georadiusbymember(K key, V member, double distance, GeoArgs.Unit unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> georadiusbymember(K key, V member, double distance, Unit unit, GeoRadiusStoreArgs<K> geoRadiusStoreArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RedisFuture<Set<V>> georadiusbymember_ro(K key, V member, double distance, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RedisFuture<List<GeoWithin<V>>> georadiusbymember_ro(K key, V member, double distance, GeoArgs.Unit unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Set<V>> geosearch(K key, GeoSearch.GeoRef<K> reference, GeoSearch.GeoPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<GeoWithin<V>>> geosearch(K key, GeoSearch.GeoRef<K> reference, GeoSearch.GeoPredicate predicate, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> geosearchstore(K destination, K key, GeoSearch.GeoRef<K> reference, GeoSearch.GeoPredicate predicate, GeoArgs geoArgs, boolean storeDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> get(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> digestKey(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StatefulConnection<K, V> getConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> getbit(K key, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> getdel(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> getex(K key, GetExArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> getrange(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> getset(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hdel(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> hexists(K key, K field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> hget(K key, K field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<K, V>> hgetall(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hgetall(KeyValueStreamingChannel<K, V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hincrby(K key, K field, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Double> hincrbyfloat(K key, K field, double amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<K>> hkeys(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hkeys(KeyStreamingChannel<K> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<KeyValue<K, V>>> hmget(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hmget(KeyValueStreamingChannel<K, V> channel, K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> hmset(K key, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<K> hrandfield(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<K>> hrandfield(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, V>> hrandfieldWithvalues(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<KeyValue<K, V>>> hrandfieldWithvalues(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<MapScanCursor<K, V>> hscan(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyScanCursor<K>> hscanNovalues(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<MapScanCursor<K, V>> hscan(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyScanCursor<K>> hscanNovalues(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<MapScanCursor<K, V>> hscan(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyScanCursor<K>> hscanNovalues(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<MapScanCursor<K, V>> hscan(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyScanCursor<K>> hscanNovalues(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> hscan(KeyValueStreamingChannel<K, V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> hscanNovalues(KeyStreamingChannel<K> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> hscan(KeyValueStreamingChannel<K, V> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> hscanNovalues(KeyStreamingChannel<K> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> hscan(KeyValueStreamingChannel<K, V> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> hscanNovalues(KeyStreamingChannel<K> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> hscan(KeyValueStreamingChannel<K, V> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> hscanNovalues(KeyStreamingChannel<K> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> hset(K key, K field, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hset(K key, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hsetex(K key, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hsetex(K key, HSetExArgs hSetExArgs, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<KeyValue<K, V>>> hgetex(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<KeyValue<K, V>>> hgetex(K key, HGetExArgs hGetExArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hgetex(KeyValueStreamingChannel<K, V> channel, K key, HGetExArgs hGetExArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<KeyValue<K, V>>> hgetdel(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hgetdel(KeyValueStreamingChannel<K, V> channel, K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> hsetnx(K key, K field, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hstrlen(K key, K field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> hvals(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> hvals(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> incr(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> incrby(K key, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Double> incrbyfloat(K key, double amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<IncrexValue<Long>> increx(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<IncrexValue<Long>> increx(K key, long amount, IncrexArgs increxArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<IncrexValue<Double>> increx(K key, double amount, IncrexFloatArgs increxArgs) {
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
    public RedisFuture<String> ftCreate(String index, CreateArgs<K, V> options, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftCreate(String index, List<FieldArgs<K>> fieldArgs) {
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
    public RedisFuture<String> ftAlter(String index, boolean skipInitialScan, List<FieldArgs<K>> fieldArgs) {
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
    public RedisFuture<String> ftExplain(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ftExplain(String index, V query, ExplainArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> ftList() {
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
    public RedisFuture<Long> ftSugadd(K key, V string, double score) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> ftSugadd(K key, V string, double score, SugAddArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> ftSugdel(K key, V string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Suggestion<V>>> ftSugget(K key, V prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Suggestion<V>>> ftSugget(K key, V prefix, SugGetArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> ftSuglen(K key) {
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
    public RedisFuture<AggregationReply<K, V>> ftAggregate(String index, V query, AggregateArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<AggregationReply<K, V>> ftAggregate(String index, V query) {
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

    @Override
    public RedisFuture<List<Long>> jsonArrappend(K key, JsonPath jsonPath, JsonValue... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrappend(K key, JsonValue... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrappend(K key, JsonPath jsonPath, String... jsonStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrappend(K key, String... jsonStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrindex(K key, JsonPath jsonPath, JsonValue value, JsonRangeArgs range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrindex(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrindex(K key, JsonPath jsonPath, String jsonString, JsonRangeArgs range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrindex(K key, JsonPath jsonPath, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrinsert(K key, JsonPath jsonPath, int index, JsonValue... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrinsert(K key, JsonPath jsonPath, int index, String... jsonStrings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrlen(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<JsonValue>> jsonArrpop(K key, JsonPath jsonPath, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<JsonValue>> jsonArrpop(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<JsonValue>> jsonArrpop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> jsonArrpopRaw(K key, JsonPath jsonPath, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> jsonArrpopRaw(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> jsonArrpopRaw(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonArrtrim(K key, JsonPath jsonPath, JsonRangeArgs range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> jsonClear(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> jsonClear(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> jsonDel(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> jsonGetRaw(K key, JsonGetArgs options, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> jsonGetRaw(K key, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> jsonDel(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<String>> jsonMGetRaw(JsonPath jsonPath, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<JsonValue>> jsonGet(K key, JsonGetArgs options, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<JsonValue>> jsonGet(K key, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> jsonMerge(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> jsonMerge(K key, JsonPath jsonPath, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<JsonValue>> jsonMGet(JsonPath jsonPath, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> jsonMSet(List<JsonMsetArgs<K, V>> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Number>> jsonNumincrby(K key, JsonPath jsonPath, Number number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> jsonObjkeys(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> jsonObjkeys(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonObjlen(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonObjlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> jsonSet(K key, JsonPath jsonPath, JsonValue value, JsonSetArgs options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> jsonSet(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> jsonSet(K key, JsonPath jsonPath, String jsonString, JsonSetArgs options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> jsonSet(K key, JsonPath jsonPath, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonStrappend(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonStrappend(K key, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonStrappend(K key, JsonPath jsonPath, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonStrappend(K key, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonStrlen(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonStrlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> jsonToggle(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<JsonType>> jsonType(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<JsonType>> jsonType(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> vadd(K key, V element, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> vadd(K key, int dimensionality, V element, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> vadd(K key, V element, VAddArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> vadd(K key, int dimensionality, V element, VAddArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> vcard(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> vClearAttributes(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> vdim(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Double>> vemb(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<RawVector> vembRaw(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> vgetattr(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<JsonValue>> vgetattrAsJsonValue(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<VectorMetadata> vinfo(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> vlinks(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, Double>> vlinksWithScores(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> vrandmember(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> vrandmember(K key, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> vrem(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> vsetattr(K key, V element, String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> vsetattr(K key, V element, JsonValue json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> vsim(K key, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> vsim(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> vsim(K key, VSimArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> vsim(K key, VSimArgs args, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, Double>> vsimWithScore(K key, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, Double>> vsimWithScore(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, Double>> vsimWithScore(K key, VSimArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, Double>> vsimWithScore(K key, VSimArgs args, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, VSimArgs args, Double... vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, VSimArgs args, V element) {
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
        return dispatch(commandBuilder.keysLegacy(pattern));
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
        return dispatch(commandBuilder.keysLegacy(channel, pattern));
    }

    @Override
    public RedisFuture<Date> lastsave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> lindex(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> linsert(K key, boolean before, V pivot, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> llen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> lmove(K source, K destination, LMoveArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> lpop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> lpop(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, List<V>>> lmpop(LMPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> lpos(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> lpos(K key, V value, LPosArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> lpos(K key, V value, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> lpos(K key, V value, int count, LPosArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> lpush(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> lpushx(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> lrange(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> lrange(ValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> lrem(K key, long count, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> lset(K key, long index, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ltrim(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> memoryUsage(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<KeyValue<K, V>>> mget(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<List<KeyValue<K, V>>> mget(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> mget(KeyValueStreamingChannel<K, V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<Long> mget(KeyValueStreamingChannel<K, V> channel, Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> migrate(String host, int port, K key, int db, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> migrate(String host, int port, int db, long timeout, MigrateArgs<K> migrateArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> move(K key, int db) {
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

    @Override
    public RedisFuture<String> multi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> objectEncoding(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> objectFreq(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> objectIdletime(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> objectRefcount(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> persist(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> hpersist(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpire(K key, long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpire(K key, long milliseconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpire(K key, Duration milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpire(K key, Duration milliseconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpireat(K key, Date timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpireat(K key, Date timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpireat(K key, Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpireat(K key, Instant timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpireat(K key, long timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> pexpireat(K key, long timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> pexpiretime(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> pfadd(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> pfcount(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> pfmerge(K destkey, K... sourcekeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> ping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> psetex(K key, long milliseconds, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> pttl(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> publish(K channel, V message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<K>> pubsubChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<K>> pubsubChannels(K channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> pubsubNumpat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<K, Long>> pubsubNumsub(K... channels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<K>> pubsubShardChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<K>> pubsubShardChannels(K pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Map<K, Long>> pubsubShardNumsub(K... shardChannels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> quit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<K> randomkey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> readOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> readWrite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> rename(K key, K newKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> renamenx(K key, K newKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> replicaof(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> replicaofNoOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> restore(K key, long ttl, byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> restore(K key, byte[] value, RestoreArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> role() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> rpop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> rpop(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> rpoplpush(K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> rpush(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> rpushx(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sadd(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> save() {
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
    public RedisFuture<Long> scard(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Boolean>> scriptExists(String... digests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> scriptFlush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> scriptFlush(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> scriptKill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> scriptLoad(String script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> scriptLoad(byte[] script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Set<V>> sdiff(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sdiff(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sdiffstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<String> select(int db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> set(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> set(K key, V value, SetArgs setArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> setGet(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> setGet(K key, V value, SetArgs setArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTimeout(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> setbit(K key, long offset, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> setex(K key, long seconds, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> setnx(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> setrange(K key, long offset, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown(boolean save) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown(ShutdownArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Set<V>> sinter(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sinter(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sintercard(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sintercard(long limit, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sinterstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> sismember(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> slaveof(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> slaveofNoOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> slowlogGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> slowlogGet(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> slowlogLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> slowlogReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Set<V>> smembers(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> smembers(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Boolean>> smismember(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> smove(K source, K destination, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> sort(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sort(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> sort(K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sort(ValueStreamingChannel<V> channel, K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> sortReadOnly(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sortReadOnly(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> sortReadOnly(K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sortReadOnly(ValueStreamingChannel<V> channel, K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sortStore(K key, SortArgs sortArgs, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> spop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Set<V>> spop(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> spublish(K shardChannel, V message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> srandmember(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> srandmember(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> srandmember(ValueStreamingChannel<V> channel, K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> srem(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ValueScanCursor<V>> sscan(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ValueScanCursor<V>> sscan(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ValueScanCursor<V>> sscan(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ValueScanCursor<V>> sscan(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> sscan(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> sscan(ValueStreamingChannel<V> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> sscan(ValueStreamingChannel<V> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> sscan(ValueStreamingChannel<V> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> strlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StringMatchResult> stralgoLcs(StrAlgoArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StringMatchResult> lcs(LcsArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Set<V>> sunion(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sunion(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> sunionstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<String> swapdb(int db1, int db2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> time() {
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
    public RedisFuture<Long> ttl(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> type(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> unlink(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisFuture<Long> unlink(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> copy(K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> copy(K source, K destination, CopyArgs copyArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> unwatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> waitForReplication(int replicas, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> watch(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> xack(K key, K group, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamEntryDeletionResult>> xackdel(K key, K group, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamEntryDeletionResult>> xackdel(K key, K group, StreamDeletionPolicy policy, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> xnack(K key, K group, XNackMode mode, String messageId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> xnack(K key, K group, XNackMode mode, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> xadd(K key, Map<K, V> body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> xadd(K key, XAddArgs args, Map<K, V> body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> xadd(K key, Object... keysAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> xadd(K key, XAddArgs args, Object... keysAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ClaimedMessages<K, V>> xautoclaim(K key, XAutoClaimArgs<K> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> xcfgset(K key, XCfgSetArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xclaim(K key, Consumer<K> consumer, long minIdleTime, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xclaim(K key, Consumer<K> consumer, XClaimArgs args, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> xdel(K key, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamEntryDeletionResult>> xdelex(K key, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamEntryDeletionResult>> xdelex(K key, StreamDeletionPolicy policy, String... messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> xgroupCreate(XReadArgs.StreamOffset<K> offset, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> xgroupCreate(XReadArgs.StreamOffset<K> offset, K group, XGroupCreateArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> xgroupCreateconsumer(K key, Consumer<K> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> xgroupDelconsumer(K key, Consumer<K> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Boolean> xgroupDestroy(K key, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<String> xgroupSetid(XReadArgs.StreamOffset<K> offset, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> xinfoStream(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> xinfoGroups(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Object>> xinfoConsumers(K key, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> xlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<PendingMessages> xpending(K key, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<PendingMessage>> xpending(K key, K group, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<PendingMessage>> xpending(K key, Consumer<K> consumer, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<PendingMessage>> xpending(K key, XPendingArgs<K> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xrange(K key, Range<String> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xrange(K key, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xread(XReadArgs.StreamOffset<K>... streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xread(XReadArgs args, XReadArgs.StreamOffset<K>... streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xreadgroup(Consumer<K> consumer, XReadArgs.StreamOffset<K>... streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xreadgroup(Consumer<K> consumer, XReadArgs args, XReadArgs.StreamOffset<K>... streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xrevrange(K key, Range<String> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<StreamMessage<K, V>>> xrevrange(K key, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> xtrim(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> xtrim(K key, boolean approximateTrimming, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> xtrim(K key, XTrimArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, ScoredValue<V>>> bzmpop(long timeout, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, List<ScoredValue<V>>>> bzmpop(long timeout, long count, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, ScoredValue<V>>> bzmpop(double timeout, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, List<ScoredValue<V>>>> bzmpop(double timeout, int count, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, ScoredValue<V>>> bzpopmin(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, ScoredValue<V>>> bzpopmin(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, ScoredValue<V>>> bzpopmax(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, ScoredValue<V>>> bzpopmax(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zadd(K key, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zadd(K key, Object... scoresAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zadd(K key, ScoredValue<V>... scoredValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zadd(K key, ZAddArgs zAddArgs, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zadd(K key, ZAddArgs zAddArgs, Object... scoresAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zadd(K key, ZAddArgs zAddArgs, ScoredValue<V>... scoredValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Double> zaddincr(K key, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Double> zaddincr(K key, ZAddArgs zAddArgs, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zcard(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zcount(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zcount(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zcount(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zdiff(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zdiffstore(K destKey, K... srcKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zdiffWithScores(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Double> zincrby(K key, double amount, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zinter(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zinter(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zintercard(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zintercard(long limit, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zinterWithScores(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zinterWithScores(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zinterstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zinterstore(K destination, ZStoreArgs zStoreArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zlexcount(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zlexcount(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Double>> zmscore(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, ScoredValue<V>>> zmpop(ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<KeyValue<K, List<ScoredValue<V>>>> zmpop(int count, ZPopArgs args, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ScoredValue<V>> zpopmin(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zpopmin(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ScoredValue<V>> zpopmax(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zpopmax(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> zrandmember(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrandmember(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ScoredValue<V>> zrandmemberWithScores(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrandmemberWithScores(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrange(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrange(ValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrangeWithScores(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangeWithScores(ScoredValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebylex(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebylex(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebylex(K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebylex(K key, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebyscore(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebyscore(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebyscore(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebyscore(K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebyscore(K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrangebyscore(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrangebyscoreWithScores(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrangebyscoreWithScores(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrangebyscoreWithScores(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrangebyscoreWithScores(K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrangebyscoreWithScores(K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrangebyscoreWithScores(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangestore(K dstKey, K srcKey, Range<Long> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangestorebylex(K dstKey, K srcKey, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrangestorebyscore(K dstKey, K srcKey, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrank(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ScoredValue<Long>> zrankWithScore(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrem(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zremrangebylex(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zremrangebylex(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zremrangebyrank(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zremrangebyscore(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zremrangebyscore(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zremrangebyscore(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrevrange(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrange(ValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrevrangeWithScores(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangeWithScores(ScoredValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangestore(K dstKey, K srcKey, Range<Long> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangestorebylex(K dstKey, K srcKey, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangestorebyscore(K dstKey, K srcKey, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrevrangebylex(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrevrangebylex(K key, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrevrangebyscore(K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrevrangebyscore(K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrevrangebyscore(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrevrangebyscore(K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrevrangebyscore(K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zrevrangebyscore(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zrevrank(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ScoredValue<Long>> zrevrankWithScore(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ScoredValueScanCursor<V>> zscan(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ScoredValueScanCursor<V>> zscan(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ScoredValueScanCursor<V>> zscan(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ScoredValueScanCursor<V>> zscan(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> zscan(ScoredValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> zscan(ScoredValueStreamingChannel<V> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> zscan(ScoredValueStreamingChannel<V> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<StreamScanCursor> zscan(ScoredValueStreamingChannel<V> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Double> zscore(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zunion(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> zunion(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zunionWithScores(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<ScoredValue<V>>> zunionWithScores(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zunionstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> zunionstore(K destination, ZStoreArgs zStoreArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Map<String, Object>>> clusterLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonParser getJsonParser() {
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
    public RedisFuture<Long> arset(K key, long index, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> arset(K key, long index, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> armset(K key, Map<Long, V> indexValueMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> arget(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> armget(K key, long... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> ardel(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> ardel(K key, long... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> ardelrange(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> ardelrange(K key, ArrayIndexRange... ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> arlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> arcount(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> argetrange(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> arnext(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> arlastitems(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<V>> arlastitems(K key, long count, boolean rev) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<IndexedValue<V>>> arscan(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<IndexedValue<V>>> arscan(K key, long start, long end, long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<Long>> argrep(K key, ArGrepArgs grepArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<List<IndexedValue<V>>> argrepWithValues(K key, ArGrepArgs grepArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<V> aropAggregate(K key, long start, long end, ArAggregateType operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> aropBitwise(K key, long start, long end, ArBitwiseType operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> aropCount(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> aropCount(K key, long start, long end, V matchValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> arinsert(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> arinsert(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> arring(K key, long size, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> arring(K key, long size, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<Long> arseek(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ArrayInfo> arinfo(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisFuture<ArrayInfoFull> arinfoFull(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
