/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.json.JsonParser;
import io.lettuce.core.json.JsonValue;
import io.lettuce.core.output.*;
import io.lettuce.core.protocol.BaseRedisCommandBuilder;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.vector.RawVector;
import io.lettuce.core.vector.VectorMetadata;
import io.lettuce.core.vector.VSimScoreAttribs;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import static io.lettuce.core.protocol.CommandType.*;
import static io.lettuce.core.protocol.CommandKeyword.*;

/**
 * Implementation of the {@link BaseRedisCommandBuilder} handling Vector Set commands.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.7
 */
public class RedisVectorSetCommandBuilder<K, V> extends BaseRedisCommandBuilder<K, V> {

    private final Supplier<JsonParser> parser;

    /**
     * Initialize a new {@link RedisVectorSetCommandBuilder} with the specified codec.
     *
     * @param codec the codec used to encode/decode keys and values, must not be {@code null}
     * @param parser
     */
    public RedisVectorSetCommandBuilder(RedisCodec<K, V> codec, Supplier<JsonParser> parser) {
        super(codec);
        this.parser = parser;
    }

    public Command<K, V, Boolean> vadd(K key, V element, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Boolean> vadd(K key, int dimensionality, V element, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Boolean> vadd(K key, V element, VAddArgs vAddArgs, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Boolean> vadd(K key, int dimensionality, V element, VAddArgs vAddArgs, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> vcard(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> vdim(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Double>> vemb(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, RawVector> vembRaw(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> vgetattr(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<JsonValue>> vgetattrAsJsonValue(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, VectorMetadata> vinfo(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> vlinks(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<V, Double>> vlinksWithScores(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, V> vrandmember(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> vrandmember(K key, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Boolean> vrem(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Boolean> vsetattr(K key, V element, String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Boolean> vsetattr(K key, V element, JsonValue json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> vsim(K key, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> vsim(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> vsim(K key, VSimArgs vSimArgs, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> vsim(K key, VSimArgs vSimArgs, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<V, Double>> vsimWithScore(K key, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<V, Double>> vsimWithScore(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<V, Double>> vsimWithScore(K key, VSimArgs vSimArgs, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<V, Double>> vsimWithScore(K key, VSimArgs vSimArgs, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // WITHSCORES WITHATTRIBS variants
    public Command<K, V, Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, VSimArgs vSimArgs, Double[] vectors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<V, VSimScoreAttribs>> vsimWithScoreWithAttribs(K key, VSimArgs vSimArgs, V element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
