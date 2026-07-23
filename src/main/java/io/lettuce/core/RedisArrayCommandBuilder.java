/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.array.*;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.output.*;
import io.lettuce.core.protocol.BaseRedisCommandBuilder;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.Value;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import static io.lettuce.core.protocol.CommandType.*;

/**
 * Implementation of the {@link BaseRedisCommandBuilder} handling Redis Array commands.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Aleksandar Todorov
 * @since 7.6
 */
public class RedisArrayCommandBuilder<K, V> extends BaseRedisCommandBuilder<K, V> {

    public RedisArrayCommandBuilder(RedisCodec<K, V> codec) {
        super(codec);
    }

    public Command<K, V, Long> arset(K key, long index, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public Command<K, V, Long> arset(K key, long index, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> armset(K key, Map<Long, V> indexValuePairs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, V> arget(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> armget(K key, long... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Value<V>>> armgetValues(K key, long... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> ardel(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> ardel(K key, long... indices) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> ardelrange(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> ardelrange(K key, ArrayIndexRange... ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> arlen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> arcount(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> argetrange(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Value<V>>> argetrangeValues(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<IndexedValue<V>>> arscan(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<IndexedValue<V>>> arscan(K key, long start, long end, long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Long>> argrep(K key, ArGrepArgs grepArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<IndexedValue<V>>> argrepWithValues(K key, ArGrepArgs grepArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, V> aropAggregate(K key, long start, long end, ArAggregateType operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> aropBitwise(K key, long start, long end, ArBitwiseType operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> aropCount(K key, long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> aropCount(K key, long start, long end, V matchValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> arinsert(K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public Command<K, V, Long> arinsert(K key, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> arring(K key, long size, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public Command<K, V, Long> arring(K key, long size, V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> arnext(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> arseek(K key, long index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> arlastitems(K key, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> arlastitems(K key, long count, boolean rev) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, ArrayInfo> arinfo(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, ArrayInfoFull> arinfoFull(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
