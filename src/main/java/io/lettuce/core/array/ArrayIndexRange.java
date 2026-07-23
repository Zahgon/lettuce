/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.array;

import io.lettuce.core.annotations.Experimental;

/**
 * Lightweight index range for Redis Array commands that require a start/end pair.
 * <p>
 * Uses primitive {@code long} fields so that {@code null} bounds are impossible at compile time. Unlike
 * {@link io.lettuce.core.Range}, this type has no inclusive/exclusive semantics — array indices are always inclusive.
 * <p>
 * Primarily used with {@code ARDELRANGE} to express one or more index ranges to delete.
 *
 * @author Aleksandar Todorov
 * @since 7.6
 */
@Experimental
public class ArrayIndexRange {

    private final long lower;

    private final long upper;

    private ArrayIndexRange(long lower, long upper) {
        this.lower = lower;
        this.upper = upper;
    }

    public static ArrayIndexRange of(long lower, long upper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getLower() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getUpper() {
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
