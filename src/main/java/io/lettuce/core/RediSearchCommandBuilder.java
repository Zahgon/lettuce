/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import java.util.List;
import java.util.Map;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.output.BooleanOutput;
import io.lettuce.core.output.ComplexOutput;
import io.lettuce.core.output.EncodedComplexOutput;
import io.lettuce.core.output.IntegerOutput;
import io.lettuce.core.output.StatusOutput;
import io.lettuce.core.output.ValueListOutput;
import io.lettuce.core.protocol.BaseRedisCommandBuilder;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.search.AggregateReplyParser;
import io.lettuce.core.search.AggregationReply;
import io.lettuce.core.search.HybridReply;
import io.lettuce.core.search.HybridReplyParser;
import io.lettuce.core.search.SearchReply;
import io.lettuce.core.search.SearchReplyParser;
import io.lettuce.core.search.SpellCheckResult;
import io.lettuce.core.search.SpellCheckResultParser;
import io.lettuce.core.search.Suggestion;
import io.lettuce.core.search.SuggestionParser;
import io.lettuce.core.search.SynonymMapParser;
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
import static io.lettuce.core.protocol.CommandType.*;

/**
 * Command builder for RediSearch commands.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @since 6.8
 */
class RediSearchCommandBuilder<K, V> extends BaseRedisCommandBuilder<K, V> {

    RediSearchCommandBuilder(RedisCodec<K, V> codec) {
        super(codec);
    }

    public Command<K, V, String> ftCreate(String index, CreateArgs<K, V> createArgs, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, SearchReply<K, V>> ftSearch(String index, V query, SearchArgs<K, V> searchArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, HybridReply<K, V>> ftHybrid(String index, HybridArgs<K, V> hybridArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, AggregationReply<K, V>> ftAggregate(String index, V query, AggregateArgs<K, V> aggregateArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, AggregationReply<K, V>> ftCursorread(String index, long cursorId, int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> ftCursordel(String index, long cursorId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> ftAliasadd(String alias, String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> ftAliasupdate(String alias, String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> ftAliasdel(String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> ftAlter(String index, boolean skipInitialScan, List<FieldArgs<K>> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> ftTagvals(String index, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, SpellCheckResult<V>> ftSpellcheck(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, SpellCheckResult<V>> ftSpellcheck(String index, V query, SpellCheckArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final Command<K, V, Long> ftDictadd(String dict, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final Command<K, V, Long> ftDictdel(String dict, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> ftDictdump(String dict) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> ftExplain(String index, V query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> ftExplain(String index, V query, ExplainArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<V>> ftList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Map<V, List<V>>> ftSyndump(String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final Command<K, V, String> ftSynupdate(String index, V synonymGroupId, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final Command<K, V, String> ftSynupdate(String index, V synonymGroupId, SynUpdateArgs<K, V> args, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> ftSugadd(K key, V string, double score) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> ftSugadd(K key, V string, double score, SugAddArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Boolean> ftSugdel(K key, V string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Suggestion<V>>> ftSugget(K key, V prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, List<Suggestion<V>>> ftSugget(K key, V prefix, SugGetArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, Long> ftSuglen(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command<K, V, String> ftDropindex(String index, boolean deleteDocumentKeys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
