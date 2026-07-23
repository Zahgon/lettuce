/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search;

import io.lettuce.core.annotations.Experimental;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * Represents the results of an {@code FT.HYBRID} command. Contains total result count, execution time, warnings, and a list of
 * result field maps.
 * <p>
 * Each result is a {@link Map} of field names to values. The document key is available under the reserved field name
 * {@code __key} when returning individual documents. Score information (text score, vector distance, combined score) is
 * included when using {@code YIELD_SCORE_AS} in the query.
 * </p>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Aleksandar Todorov
 * @since 7.2
 */
@Experimental
public class HybridReply<K, V> {

    private long totalResults;

    private double executionTime;

    private final List<Map<K, V>> results;

    private final List<V> warnings = new ArrayList<>();

    /**
     * Creates a new empty HybridReply instance.
     */
    public HybridReply() {
        this.totalResults = 0;
        this.executionTime = 0;
        this.results = new ArrayList<>();
    }

    public long getTotalResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotalResults(long totalResults) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getExecutionTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExecutionTime(double executionTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Map<K, V>> getResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addResult(Map<K, V> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<V> getWarnings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addWarning(V warning) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
