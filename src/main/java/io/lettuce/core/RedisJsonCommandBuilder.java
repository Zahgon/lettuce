/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.json.JsonParser;
import io.lettuce.core.json.JsonType;
import io.lettuce.core.json.JsonValue;
import io.lettuce.core.json.arguments.JsonGetArgs;
import io.lettuce.core.json.arguments.JsonMsetArgs;
import io.lettuce.core.json.JsonPath;
import io.lettuce.core.json.arguments.JsonRangeArgs;
import io.lettuce.core.json.arguments.JsonSetArgs;
import io.lettuce.core.output.*;
import io.lettuce.core.protocol.BaseRedisCommandBuilder;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import java.util.List;
import java.util.function.Supplier;
import static io.lettuce.core.protocol.CommandType.*;

/**
 * Implementation of the {@link BaseRedisCommandBuilder} handling JSON commands.
 *
 * @author Tihomir Mateev
 * @author SeugnSu Kim
 * @author Yordan Tsintsov
 * @since 6.5
 */
class RedisJsonCommandBuilder<K, V> extends BaseRedisCommandBuilder<K, V> {

    private final Supplier<JsonParser> parser;

    RedisJsonCommandBuilder(RedisCodec<K, V> codec, Supplier<JsonParser> theParser) {
        super(codec);
        parser = theParser;
    }

    Command<K, V, List<Long>> jsonArrappend(K key, JsonPath jsonPath, JsonValue... jsonValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonArrappend(K key, JsonPath jsonPath, String... jsonValues) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonArrindex(K key, JsonPath jsonPath, JsonValue value, JsonRangeArgs range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonArrindex(K key, JsonPath jsonPath, String value, JsonRangeArgs range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonArrinsert(K key, JsonPath jsonPath, int index, JsonValue... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonArrinsert(K key, JsonPath jsonPath, int index, String... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonArrlen(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<JsonValue>> jsonArrpop(K key, JsonPath jsonPath, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<String>> jsonArrpopRaw(K key, JsonPath jsonPath, int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonArrtrim(K key, JsonPath jsonPath, JsonRangeArgs range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> jsonClear(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<JsonValue>> jsonGet(K key, JsonGetArgs options, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<String>> jsonGetRaw(K key, JsonGetArgs options, JsonPath... jsonPaths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> jsonMerge(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> jsonMerge(K key, JsonPath jsonPath, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<JsonValue>> jsonMGet(JsonPath jsonPath, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<String>> jsonMGetRaw(JsonPath jsonPath, K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> jsonMSet(List<JsonMsetArgs<K, V>> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Number>> jsonNumincrby(K key, JsonPath jsonPath, Number number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<V>> jsonObjkeys(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonObjlen(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> jsonSet(K key, JsonPath jsonPath, JsonValue value, JsonSetArgs options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, String> jsonSet(K key, JsonPath jsonPath, String value, JsonSetArgs options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonStrappend(K key, JsonPath jsonPath, JsonValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonStrappend(K key, JsonPath jsonPath, String jsonString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonStrlen(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<Long>> jsonToggle(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, Long> jsonDel(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command<K, V, List<JsonType>> jsonType(K key, JsonPath jsonPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
