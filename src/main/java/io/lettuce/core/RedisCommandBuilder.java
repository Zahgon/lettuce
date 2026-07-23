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

import io.lettuce.core.Range.Boundary;
import io.lettuce.core.XReadArgs.StreamOffset;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.codec.StringCodec;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.models.stream.ClaimedMessages;
import io.lettuce.core.models.stream.PendingMessage;
import io.lettuce.core.models.stream.PendingMessages;
import io.lettuce.core.models.stream.StreamEntryDeletionResult;
import io.lettuce.core.output.*;
import io.lettuce.core.output.StreamEntryDeletionResultListOutput;
import io.lettuce.core.protocol.BaseRedisCommandBuilder;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.RedisCommand;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import static io.lettuce.core.internal.LettuceStrings.string;
import static io.lettuce.core.protocol.CommandKeyword.*;
import static io.lettuce.core.protocol.CommandType.*;
import static io.lettuce.core.protocol.CommandType.COPY;
import static io.lettuce.core.protocol.CommandType.DEL;
import static io.lettuce.core.protocol.CommandType.SAVE;

/**
 * @param <K>
 * @param <V>
 * @author Mark Paluch
 * @author Zhang Jessey
 * @author Tugdual Grall
 * @author dengliming
 * @author Mikhael Sokolov
 * @author Tihomir Mateev
 * @author Ali Takavci
 * @author Seonghwan Lee
 */
@SuppressWarnings({ "unchecked", "varargs" })
class RedisCommandBuilder<K, V> extends BaseRedisCommandBuilder<K, V> {

    RedisCommandBuilder(RedisCodec<K, V> codec) {
        super(codec);
    }

    Command<K, V, Set<AclCategory>> aclCat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Set<CommandType>> aclCat(AclCategory category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> aclDeluser(String... usernames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> aclDryRun(String username, String command, String... commandArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> aclDryRun(String username, RedisCommand<K, V, ?> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> aclGenpass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> aclGenpass(int bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Object>> aclGetuser(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<String>> aclList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> aclLoad() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Map<String, Object>>> aclLog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Map<String, Object>>> aclLog(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> aclLogReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> aclSave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> aclSetuser(String username, AclSetuserArgs setuserArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<String>> aclUsers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> aclWhoami() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> append(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> asking() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> auth(CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> auth(char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> auth(String username, CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> auth(String username, char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> bgrewriteaof() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> bgsave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitcount(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitcount(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> bitfield(K key, BitFieldArgs bitFieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Value<Long>>> bitfieldValue(K key, BitFieldArgs bitFieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitopAnd(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitopNot(K destination, K source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitopOr(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitopXor(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitopDiff(K destination, K sourceKey, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitopDiff1(K destination, K sourceKey, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitopAndor(K destination, K sourceKey, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitopOne(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitpos(K key, boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitpos(K key, boolean state, long start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> bitpos(K key, boolean state, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> blmove(K source, K destination, LMoveArgs lMoveArgs, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> blmove(K source, K destination, LMoveArgs lMoveArgs, double timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, List<V>>> blmpop(long timeout, LMPopArgs lmPopArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, List<V>>> blmpop(double timeout, LMPopArgs lmPopArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, V>> blpop(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, V>> blpop(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, V>> brpop(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, V>> brpop(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> brpoplpush(long timeout, K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> brpoplpush(double timeout, K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientCaching(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, K> clientGetname() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> clientGetredir() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientKill(String addr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> clientKill(KillArgs killArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientList(ClientListArgs clientListArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientNoEvict(boolean on) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> clientId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientPause(long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientSetname(K name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientSetinfo(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clientTracking(TrackingArgs trackingArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, TrackingInfo> clientTrackinginfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> clientUnblock(long id, UnblockType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterAddslots(int[] slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterAddSlotsRange(Range<Integer>... ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterBumpepoch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> clusterCountFailureReports(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> clusterCountKeysInSlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterDelslots(int[] slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterDelSlotsRange(Range<Integer>... ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterFailover(boolean force) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterFailover(boolean force, boolean takeOver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterFlushslots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterForget(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<K>> clusterGetKeysInSlot(int slot, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> clusterKeyslot(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterMeet(String ip, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterMyId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterMyShardId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterReplicate(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<String>> clusterReplicas(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterReset(boolean hard) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterSaveconfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterSetConfigEpoch(long configEpoch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterSetSlotImporting(int slot, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterSetSlotMigrating(int slot, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterSetSlotNode(int slot, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> clusterSetSlotStable(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Object>> clusterShards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<String>> clusterSlaves(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Object>> clusterSlots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Object>> command() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> commandCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Object>> commandInfo(String... commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Map<String, String>> configGet(String parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Map<String, String>> configGet(String... parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> configResetstat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> configRewrite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> configSet(String parameter, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> configSet(Map<String, String> configValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> dbsize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> debugCrashAndRecover(Long delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> debugHtstats(int db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> debugObject(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Void> debugOom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> debugReload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> debugRestart(Long delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> debugSdslen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Void> debugSegfault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> decr(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> decrby(K key, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> del(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> del(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> delex(K key, CompareCondition<V> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> discard() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, byte[]> dump(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> echo(V msg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <T> Command<K, V, T> eval(byte[] script, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <T> Command<K, V, T> eval(byte[] script, ScriptOutputType type, boolean readonly, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <T> Command<K, V, T> evalsha(String digest, ScriptOutputType type, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <T> Command<K, V, T> evalsha(String digest, ScriptOutputType type, boolean readonly, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> exists(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> exists(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> exists(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> expire(K key, long seconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> hexpire(K key, long seconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> hexpireat(K key, long seconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> httl(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> hpexpire(K key, long milliseconds, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> hpexpireat(K key, long timestamp, ExpireArgs expireArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> hpexpiretime(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> hpttl(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> expireat(K key, long timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> expiretime(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> hexpiretime(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> flushall() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> flushall(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> flushdb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> flushdb(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> hotkeysStart(HotkeysArgs args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> hotkeysStop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> hotkeysReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, HotkeysReply> hotkeysGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <T> Command<K, V, T> fcall(String function, ScriptOutputType type, boolean readonly, K[] keys, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> functionLoad(byte[] functionCode, boolean replace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, byte[]> functionDump() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> functionRestore(byte[] dump, FunctionRestoreMode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> functionFlush(FlushMode mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> functionKill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Map<String, Object>>> functionList(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> geoadd(K key, double longitude, double latitude, V member, GeoAddArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> geoadd(K key, Object[] lngLatMember, GeoAddArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> geoadd(K key, GeoValue<V>[] values, GeoAddArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Double> geodist(K key, V from, V to, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Value<String>>> geohash(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<GeoCoordinates>> geopos(K key, V[] members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Value<GeoCoordinates>>> geoposValues(K key, V[] members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Set<V>> georadius(CommandType commandType, K key, double longitude, double latitude, double distance, String unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<GeoWithin<V>>> georadius(CommandType commandType, K key, double longitude, double latitude, double distance, String unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> georadius(K key, double longitude, double latitude, double distance, String unit, GeoRadiusStoreArgs<K> geoRadiusStoreArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Set<V>> georadiusbymember(CommandType commandType, K key, V member, double distance, String unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<GeoWithin<V>>> georadiusbymember(CommandType commandType, K key, V member, double distance, String unit, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> georadiusbymember(K key, V member, double distance, String unit, GeoRadiusStoreArgs<K> geoRadiusStoreArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Set<V>> geosearch(K key, GeoSearch.GeoRef<K> reference, GeoSearch.GeoPredicate predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<GeoWithin<V>>> geosearch(K key, GeoSearch.GeoRef<K> reference, GeoSearch.GeoPredicate predicate, GeoArgs geoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> geosearchstore(K destination, K key, GeoSearch.GeoRef<K> reference, GeoSearch.GeoPredicate predicate, GeoArgs geoArgs, boolean storeDist) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> get(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> getbit(K key, long offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> getdel(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> getex(K key, GetExArgs getExArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> getrange(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> getset(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hdel(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<String, String, Map<String, Object>> hello(int protocolVersion, String user, char[] password, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> hexists(K key, K field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> hget(K key, K field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Map<K, V>> hgetall(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<KeyValue<K, V>>> hgetallKeyValue(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hgetall(KeyValueStreamingChannel<K, V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hincrby(K key, K field, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Double> hincrbyfloat(K key, K field, double amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<K>> hkeys(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hkeys(KeyStreamingChannel<K> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> hmget(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hmget(ValueStreamingChannel<V> channel, K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hmget(KeyValueStreamingChannel<K, V> channel, K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<KeyValue<K, V>>> hmgetKeyValue(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> hmset(K key, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, K> hrandfield(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<K>> hrandfield(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, V>> hrandfieldWithvalues(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<KeyValue<K, V>>> hrandfieldWithvalues(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, MapScanCursor<K, V>> hscan(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyScanCursor<K>> hscanNovalues(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, MapScanCursor<K, V>> hscan(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyScanCursor<K>> hscanNovalues(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, MapScanCursor<K, V>> hscan(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyScanCursor<K>> hscanNovalues(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, MapScanCursor<K, V>> hscan(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyScanCursor<K>> hscanNovalues(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> hscanStreaming(KeyValueStreamingChannel<K, V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> hscanNoValuesStreaming(KeyStreamingChannel<K> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> hscanStreaming(KeyValueStreamingChannel<K, V> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> hscanNoValuesStreaming(KeyStreamingChannel<K> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> hscanStreaming(KeyValueStreamingChannel<K, V> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> hscanNoValuesStreaming(KeyStreamingChannel<K> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> hscanStreaming(KeyValueStreamingChannel<K, V> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> hscanNoValuesStreaming(KeyStreamingChannel<K> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> hset(K key, K field, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hset(K key, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hsetex(K key, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hsetex(K key, HSetExArgs hSetExArgs, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<KeyValue<K, V>>> hgetex(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<KeyValue<K, V>>> hgetex(K key, HGetExArgs hGetExArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hgetex(KeyValueStreamingChannel<K, V> channel, K key, HGetExArgs hGetExArgs, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<KeyValue<K, V>>> hgetdel(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hgetdel(KeyValueStreamingChannel<K, V> channel, K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> hsetnx(K key, K field, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hstrlen(K key, K field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> hvals(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> hvals(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> incr(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> incrby(K key, long amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Double> incrbyfloat(K key, double amount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, IncrexValue<Long>> increx(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, IncrexValue<Long>> increx(K key, long amount, IncrexArgs increxArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, IncrexValue<Double>> increx(K key, double amount, IncrexFloatArgs increxArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> info() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> info(String section) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<K>> keys(String pattern) {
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
    Command<K, V, List<K>> keysLegacy(K pattern) {
        LettuceAssert.notNull(pattern, "Pattern " + MUST_NOT_BE_NULL);
        return createCommand(KEYS, new KeyListOutput<>(codec), pattern);
    }

    Command<K, V, Long> keys(KeyStreamingChannel<K> channel, String pattern) {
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
    Command<K, V, Long> keysLegacy(KeyStreamingChannel<K> channel, K pattern) {
        LettuceAssert.notNull(pattern, "Pattern " + MUST_NOT_BE_NULL);
        notNull(channel);
        return createCommand(KEYS, new KeyStreamingOutput<>(codec, channel), pattern);
    }

    Command<K, V, Date> lastsave() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> lindex(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> linsert(K key, boolean before, V pivot, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> llen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> lmove(K source, K destination, LMoveArgs lMoveArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, List<V>>> lmpop(LMPopArgs lmPopArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> lpop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> lpop(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> lpos(K key, V value, LPosArgs lposArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> lpos(K key, V value, long count, LPosArgs lposArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> lpush(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> lpushx(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> lrange(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> lrange(ValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> lrem(K key, long count, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> lset(K key, long index, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> ltrim(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> memoryUsage(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> mget(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> mget(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> mget(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> mget(KeyValueStreamingChannel<K, V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> mget(ValueStreamingChannel<V> channel, Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> mget(KeyValueStreamingChannel<K, V> channel, Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<KeyValue<K, V>>> mgetKeyValue(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<KeyValue<K, V>>> mgetKeyValue(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> migrate(String host, int port, K key, int db, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> migrate(String host, int port, int db, long timeout, MigrateArgs<K> migrateArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> move(K key, int db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> mset(Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> msetnx(Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> msetex(Map<K, V> map, MSetExArgs setArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> multi() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> objectEncoding(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> objectFreq(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> objectIdletime(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> objectRefcount(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> persist(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> hpersist(K key, K... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> pexpire(K key, long milliseconds, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> pexpireat(K key, long timestamp, ExpireArgs expireArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> pexpiretime(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> pfadd(K key, V value, V... moreValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> pfadd(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> pfcount(K key, K... moreKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> pfcount(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    Command<K, V, String> pfmerge(K destkey, K sourcekey, K... moreSourceKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    Command<K, V, String> pfmerge(K destkey, K... sourcekeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> ping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> psetex(K key, long milliseconds, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> pttl(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> publish(K channel, V message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<K>> pubsubChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<K>> pubsubChannels(K pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> pubsubNumpat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    Command<K, V, Map<K, Long>> pubsubNumsub(K... channels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<K>> pubsubShardChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<K>> pubsubShardChannels(K pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Map<K, Long>> pubsubShardNumsub(K... shardChannels) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> quit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, K> randomkey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> readOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> readWrite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> rename(K key, K newKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> renamenx(K key, K newKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> replicaof(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> replicaofNoOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> restore(K key, byte[] value, RestoreArgs restoreArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Object>> role() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> rpop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> rpop(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> rpoplpush(K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> rpush(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> rpushx(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sadd(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> save() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyScanCursor<K>> scan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyScanCursor<K>> scan(ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyScanCursor<K>> scan(ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyScanCursor<K>> scan(ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void scanArgs(ScanCursor scanCursor, ScanArgs scanArgs, CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> scanStreaming(KeyStreamingChannel<K> channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> scanStreaming(KeyStreamingChannel<K> channel, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> scanStreaming(KeyStreamingChannel<K> channel, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> scanStreaming(KeyStreamingChannel<K> channel, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> scard(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Boolean>> scriptExists(String... digests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> scriptFlush() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> scriptFlush(FlushMode flushMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> scriptKill() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> scriptLoad(byte[] script) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Set<V>> sdiff(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sdiff(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sdiffstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> select(int db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> set(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> set(K key, V value, SetArgs setArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> digestKey(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> setGet(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> setGet(K key, V value, SetArgs setArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> setbit(K key, long offset, int value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> setex(K key, long seconds, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> setnx(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> setrange(K key, long offset, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> shutdown(boolean save) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> shutdown(ShutdownArgs shutdownArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Set<V>> sinter(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sinter(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sintercard(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sintercard(long limit, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sinterstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> sismember(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> slaveof(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> slaveofNoOne() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Object>> slowlogGet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Object>> slowlogGet(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> slowlogLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> slowlogReset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Set<V>> smembers(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> smembers(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Boolean>> smismember(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> smove(K source, K destination, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> sort(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> sort(K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sort(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sort(ValueStreamingChannel<V> channel, K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> sortReadOnly(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> sortReadOnly(K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sortReadOnly(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sortReadOnly(ValueStreamingChannel<V> channel, K key, SortArgs sortArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sortStore(K key, SortArgs sortArgs, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> spop(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Set<V>> spop(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> spublish(K shardChannel, V message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> srandmember(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> srandmember(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> srandmember(ValueStreamingChannel<V> channel, K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> srem(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ValueScanCursor<V>> sscan(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ValueScanCursor<V>> sscan(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ValueScanCursor<V>> sscan(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ValueScanCursor<V>> sscan(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> sscanStreaming(ValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> sscanStreaming(ValueStreamingChannel<V> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> sscanStreaming(ValueStreamingChannel<V> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> sscanStreaming(ValueStreamingChannel<V> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> strlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StringMatchResult> stralgoLcs(StrAlgoArgs strAlgoArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StringMatchResult> lcs(LcsArgs lcsArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Set<V>> sunion(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sunion(ValueStreamingChannel<V> channel, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> sunionstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> swapdb(int db1, int db2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> sync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> time() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> touch(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> touch(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> ttl(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> type(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> unlink(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> unlink(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> copy(K source, K destination) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Boolean> copy(K source, K destination, CopyArgs copyArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> unwatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> wait(int replicas, long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> watch(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> xack(K key, K group, String[] messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<StreamEntryDeletionResult>> xackdel(K key, K group, String[] messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<StreamEntryDeletionResult>> xackdel(K key, K group, StreamDeletionPolicy policy, String[] messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> xnack(K key, K group, XNackMode mode, String messageId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> xnack(K key, K group, XNackMode mode, String[] messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, ClaimedMessages<K, V>> xautoclaim(K key, XAutoClaimArgs<K> xAutoClaimArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<StreamMessage<K, V>>> xclaim(K key, Consumer<K> consumer, XClaimArgs xClaimArgs, String[] messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> xadd(K key, XAddArgs xAddArgs, Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> xadd(K key, XAddArgs xAddArgs, Object[] body) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> xdel(K key, String[] messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<StreamEntryDeletionResult>> xdelex(K key, String[] messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<StreamEntryDeletionResult>> xdelex(K key, StreamDeletionPolicy policy, String[] messageIds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> xgroupCreate(StreamOffset<K> offset, K group, XGroupCreateArgs commandArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Boolean> xgroupCreateconsumer(K key, Consumer<K> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> xgroupDelconsumer(K key, Consumer<K> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Boolean> xgroupDestroy(K key, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> xgroupSetid(StreamOffset<K> offset, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Object>> xinfoStream(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Object>> xinfoGroups(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Object>> xinfoConsumers(K key, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> xlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, PendingMessages> xpending(K key, K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<PendingMessage>> xpending(K key, K group, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<PendingMessage>> xpending(K key, Consumer<K> consumer, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<PendingMessage>> xpending(K key, XPendingArgs<K> commandArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<StreamMessage<K, V>>> xrange(K key, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<StreamMessage<K, V>>> xrevrange(K key, Range<String> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> xtrim(K key, boolean approximateTrimming, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> xtrim(K key, XTrimArgs xTrimArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> xcfgset(K key, XCfgSetArgs xCfgSetArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getLowerValue(Range<String> range) {
        Boundary<String> boundary = range.getLower();
        return boundary.equals(Boundary.unbounded()) ? "-" : getRange(boundary);
    }

    private static String getUpperValue(Range<String> range) {
        Boundary<String> boundary = range.getUpper();
        return boundary.equals(Boundary.unbounded()) ? "+" : getRange(boundary);
    }

    private static String getRange(Boundary<String> boundary) {
        return !boundary.isIncluding() ? "(" + boundary.getValue() : boundary.getValue();
    }

    public Command<K, V, List<StreamMessage<K, V>>> xread(XReadArgs xReadArgs, StreamOffset<K>[] streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<StreamMessage<K, V>>> xreadgroup(Consumer<K> consumer, XReadArgs xReadArgs, StreamOffset<K>... streams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private byte[] encode(K k) {
        ByteBuffer byteBuffer = codec.encodeKey(k);
        byte[] result = new byte[byteBuffer.remaining()];
        byteBuffer.get(result);
        return result;
    }

    Command<K, V, KeyValue<K, ScoredValue<V>>> bzmpop(long timeout, ZPopArgs popArgs, K[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, ScoredValue<V>>> bzmpop(double timeout, ZPopArgs popArgs, K[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, List<ScoredValue<V>>>> bzmpop(long timeout, long count, ZPopArgs popArgs, K[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, List<ScoredValue<V>>>> bzmpop(double timeout, long count, ZPopArgs popArgs, K[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, ScoredValue<V>>> bzpopmin(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, ScoredValue<V>>> bzpopmin(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, ScoredValue<V>>> bzpopmax(long timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, ScoredValue<V>>> bzpopmax(double timeout, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zadd(K key, ZAddArgs zAddArgs, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    Command<K, V, Long> zadd(K key, ZAddArgs zAddArgs, Object... scoresAndValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Double> zaddincr(K key, ZAddArgs zAddArgs, double score, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zcard(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zcount(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zcount(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zcount(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zdiff(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zdiffstore(K destKey, K... srcKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zdiffWithScores(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Double> zincrby(K key, double amount, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zinter(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zinter(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zintercard(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zintercard(long limit, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zinterWithScores(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zinterWithScores(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zinterstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zinterstore(K destination, ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RedisCommand<K, V, Long> zlexcount(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RedisCommand<K, V, Long> zlexcount(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Double>> zmscore(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, ScoredValue<V>>> zmpop(ZPopArgs popArgs, K[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, KeyValue<K, List<ScoredValue<V>>>> zmpop(long count, ZPopArgs popArgs, K[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ScoredValue<V>> zpopmin(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zpopmin(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ScoredValue<V>> zpopmax(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zpopmax(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, V> zrandmember(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrandmember(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ScoredValue<V>> zrandmemberWithScores(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrandmemberWithScores(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrange(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrange(ValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrangeWithScores(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangeWithScores(ScoredValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RedisCommand<K, V, List<V>> zrangebylex(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RedisCommand<K, V, List<V>> zrangebylex(K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RedisCommand<K, V, List<V>> zrangebylex(K key, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrangebyscore(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrangebyscore(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrangebyscore(K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrangebyscore(K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrangebyscore(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrangebyscoreWithScores(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrangebyscoreWithScores(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrangebyscoreWithScores(K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrangebyscoreWithScores(K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrangebyscoreWithScores(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double min, double max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String min, String max, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangestore(K dstKey, K srcKey, Range<Long> range, boolean rev) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangestorebylex(K dstKey, K srcKey, Range<? extends V> range, Limit limit, boolean rev) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrangestorebyscore(K dstKey, K srcKey, Range<? extends Number> range, Limit limit, boolean rev) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrank(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ScoredValue<Long>> zrankWithScore(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrem(K key, V... members) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RedisCommand<K, V, Long> zremrangebylex(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RedisCommand<K, V, Long> zremrangebylex(K key, Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zremrangebyrank(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zremrangebyscore(K key, double min, double max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zremrangebyscore(K key, String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zremrangebyscore(K key, Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrevrange(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrange(ValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrevrangeWithScores(K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangeWithScores(ScoredValueStreamingChannel<V> channel, K key, long start, long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrevrangebylex(K key, Range<? extends V> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrevrangebyscore(K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrevrangebyscore(K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrevrangebyscore(K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrevrangebyscore(K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zrevrangebyscore(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscore(ValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zrevrangebyscoreWithScores(K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double max, double min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String max, String min) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, double max, double min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, String max, String min, long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrangebyscoreWithScores(ScoredValueStreamingChannel<V> channel, K key, Range<? extends Number> range, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zrevrank(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ScoredValue<Long>> zrevrankWithScore(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ScoredValueScanCursor<V>> zscan(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ScoredValueScanCursor<V>> zscan(K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ScoredValueScanCursor<V>> zscan(K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, ScoredValueScanCursor<V>> zscan(K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> zscanStreaming(ScoredValueStreamingChannel<V> channel, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> zscanStreaming(ScoredValueStreamingChannel<V> channel, K key, ScanCursor scanCursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> zscanStreaming(ScoredValueStreamingChannel<V> channel, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, StreamScanCursor> zscanStreaming(ScoredValueStreamingChannel<V> channel, K key, ScanCursor scanCursor, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Double> zscore(K key, V member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zunion(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> zunion(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zunionWithScores(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<ScoredValue<V>>> zunionWithScores(ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zunionstore(K destination, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> zunionstore(K destination, ZAggregateArgs aggregateArgs, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Map<String, Object>>> clusterLinks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    enum LongCodec implements RedisCodec<Long, Long> {

        INSTANCE;

        @Override
        public Long decodeKey(ByteBuffer bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Long decodeValue(ByteBuffer bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer encodeKey(Long key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer encodeValue(Long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
