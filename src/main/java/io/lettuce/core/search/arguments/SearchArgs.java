/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Argument list builder for {@code FT.SEARCH}.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @since 6.8
 * @author Tihomir Mateev
 * @see <a href="https://redis.io/docs/latest/commands/ft.search/">FT.SEARCH</a>
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class SearchArgs<K, V> {

    private boolean noContent = false;

    private boolean verbatim = false;

    private boolean withScores = false;

    private boolean withSortKeys = false;

    private final List<K> inKeys = new ArrayList<>();

    private final List<K> inFields = new ArrayList<>();

    private final Map<K, Optional<K>> returnFields = new HashMap<>();

    private Optional<SummarizeArgs<K, V>> summarize = Optional.empty();

    private Optional<HighlightArgs<K, V>> highlight = Optional.empty();

    private Long slop;

    private boolean inOrder = false;

    private Optional<DocumentLanguage> language = Optional.empty();

    private Optional<V> expander = Optional.empty();

    private Optional<ScoringFunction> scorer = Optional.empty();

    private Optional<SortByArgs<K>> sortBy = Optional.empty();

    private Optional<Limit> limit = Optional.empty();

    private Optional<Duration> timeout = Optional.empty();

    private final Map<K, V> params = new HashMap<>();

    private QueryDialects dialect = QueryDialects.DIALECT2;

    public static <K, V> SearchArgs.Builder<K, V> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link SearchArgs}.
     * <p>
     * As a final step the {@link SearchArgs.Builder#build()} method needs to be executed to create the final {@link SearchArgs}
     * instance.
     *
     * @param <K> the key type
     * @param <V> the value type
     * @see <a href="https://redis.io/docs/latest/commands/ft.create/">FT.CREATE</a>
     */
    public static class Builder<K, V> {

        private final SearchArgs<K, V> instance = new SearchArgs<>();

        private SummarizeArgs.Builder<K, V> summarizeArgs;

        private HighlightArgs.Builder<K, V> highlightArgs;

        public SearchArgs<K, V> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> noContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> verbatim() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> withScores() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> withSortKeys() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> inKey(K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> inField(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> returnField(K field, K as) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> returnField(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> summarizeArgs(SummarizeArgs<K, V> summarizeFilter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> summarizeField(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> summarizeLen(long len) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> summarizeSeparator(V separator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> summarizeFragments(long fragments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> highlightArgs(HighlightArgs<K, V> highlightFilter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> highlightField(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> highlightTags(V startTag, V endTag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> slop(long slop) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> inOrder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> language(DocumentLanguage language) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> expander(V expander) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> scorer(ScoringFunction scorer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> sortBy(SortByArgs<K> sortBy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> limit(long offset, long number) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> timeout(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> param(K name, V value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SearchArgs.Builder<K, V> dialect(QueryDialects dialect) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public boolean isNoContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithScores() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithSortKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Limit {

        private final long offset;

        private final long num;

        Limit(long offset, long num) {
            this.offset = offset;
            this.num = num;
        }
    }
}
