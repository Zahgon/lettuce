/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.aggregateutils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * SORTBY post-processing operation. Sorts results by one or more properties.
 * <p>
 * Sorts the pipeline results up until the point of SORTBY, using a list of properties. By default, sorting is ascending, but
 * ASC or DESC can be specified for each property.
 * </p>
 *
 * <h3>Example Usage:</h3>
 *
 * <pre>
 *
 * {
 *     &#64;code
 *     // Simple sort by single field
 *     SortBy<String> sortBy = SortBy.of("price", SortDirection.DESC);
 *
 *     // Multiple sort criteria
 *     SortBy<String> multiSort = SortBy.of(SortProperty.of("category", SortDirection.ASC),
 *             SortProperty.of("price", SortDirection.DESC));
 * }
 * </pre>
 *
 * @param <K> Key type.
 * @author Aleksandar Todorov
 * @since 7.5
 * @see SortProperty
 * @see SortDirection
 * @see PostProcessingOperation
 */
@Experimental
public class SortBy<K> implements PostProcessingOperation<K, Object> {

    private final List<SortProperty<K>> properties;

    /**
     * Creates a new SORTBY operation.
     *
     * @param properties the properties to sort by
     */
    public SortBy(List<SortProperty<K>> properties) {
        this.properties = new ArrayList<>(properties);
    }

    public static <K> SortBy<K> of(K property, SortDirection direction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <K> SortBy<K> of(SortProperty<K>... properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void build(CommandArgs<K, Object> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
