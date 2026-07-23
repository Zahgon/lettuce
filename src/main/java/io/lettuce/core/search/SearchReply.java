/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the results of a Redis FT.SEARCH command.
 * <p>
 * This class encapsulates the search results including the total count of matching documents and a list of individual search
 * result documents. Each document contains the document ID and optionally the document fields, score, payload, and sort keys
 * depending on the search arguments used.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.8
 * @see <a href="https://redis.io/docs/latest/commands/ft.search/">FT.SEARCH</a>
 */
public class SearchReply<K, V> {

    private long count;

    private final List<SearchResult<K, V>> results;

    private Long cursorId;

    private final List<V> warnings = new ArrayList<>();

    /**
     * Creates a new empty SearchReply instance.
     */
    public SearchReply() {
        this.count = 0;
        this.results = new ArrayList<>();
        this.cursorId = null;
    }

    /**
     * Creates a new SearchReply instance with the specified count and results.
     *
     * @param count the total number of matching documents
     * @param results the list of search result documents
     */
    SearchReply(long count, List<SearchResult<K, V>> results) {
        this.count = count;
        this.results = new ArrayList<>(results);
        this.cursorId = null;
    }

    public long getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setCount(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SearchResult<K, V>> getResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addResult(SearchResult<K, V> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getCursorId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<V> getWarnings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setCursorId(Long cursorId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addWarning(V v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents a single search result document.
     *
     * @param <K> Key type.
     * @param <V> Value type.
     */
    public static class SearchResult<K, V> {

        private final K id;

        private Double score;

        private V payload;

        private V sortKey;

        private final Map<K, V> fields = new HashMap<>();

        /**
         * Creates a new SearchResult with the specified document ID.
         *
         * @param id the document ID
         */
        public SearchResult(K id) {
            this.id = id;
        }

        public SearchResult() {
            this.id = null;
        }

        public K getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Double getScore() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setScore(Double score) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public V getPayload() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setPayload(V payload) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public V getSortKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setSortKey(V sortKey) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Map<K, V> getFields() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void addFields(Map<K, V> fields) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void addFields(K key, V value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
