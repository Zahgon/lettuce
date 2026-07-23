/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments.hybrid;

import java.util.Optional;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.search.aggregateutils.Scorer;
import io.lettuce.core.search.arguments.ScoringFunction;

/**
 * Arguments for the SEARCH clause in FT.HYBRID command. Configures text search query, scoring function, and score aliasing.
 *
 * @param <K> Key type
 * @param <V> Value type
 * @author Aleksandar Todorov
 * @since 7.5
 * @see ScoringFunction
 * @see Scorer
 */
@Experimental
public class HybridSearchArgs<K, V> {

    private final V query;

    private final Scorer scorer;

    private final K scoreAlias;

    private HybridSearchArgs(Builder<K, V> builder) {
        this.query = builder.query;
        this.scorer = builder.scorer;
        this.scoreAlias = builder.scoreAlias;
    }

    public static <K, V> Builder<K, V> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Scorer> getScorer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<K> getScoreAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder<K, V> {

        private V query;

        private Scorer scorer;

        private K scoreAlias;

        public Builder<K, V> query(V query) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> scorer(Scorer scorer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> scoreAlias(K alias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public HybridSearchArgs<K, V> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
