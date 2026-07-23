/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.aggregateutils;

import io.lettuce.core.annotations.Experimental;

/**
 * Represents a sort property with direction for SORTBY operations in FT.HYBRID and FT.AGGREGATE commands.
 *
 * @param <K> Key type.
 * @author Aleksandar Todorov
 * @since 7.5
 * @see SortBy
 * @see SortDirection
 */
@Experimental
public class SortProperty<K> {

    private final K property;

    private final SortDirection direction;

    /**
     * Creates a new sort property.
     *
     * @param property the property to sort by
     * @param direction the sort direction
     */
    public SortProperty(K property, SortDirection direction) {
        this.property = property;
        this.direction = direction;
    }

    public static <K> SortProperty<K> of(K property, SortDirection direction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K getProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortDirection getDirection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
