/*
 * Copyright 2011-2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search;

import java.util.Objects;

/**
 * Represents a suggestion returned by the FT.SUGGET command.
 * <p>
 * A suggestion contains the suggestion string itself, and optionally a score and payload when the FT.SUGGET command is called
 * with WITHSCORES and/or WITHPAYLOADS options.
 * </p>
 *
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.8
 */
public class Suggestion<V> {

    private final V value;

    private Double score;

    private V payload;

    /**
     * Create a new suggestion with only the value.
     *
     * @param value the suggestion string
     */
    public Suggestion(V value) {
        this.value = value;
    }

    void setScore(Double score) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setPayload(V payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getScore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasScore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPayload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
