/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.aggregateutils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * GROUPBY post-processing operation. Groups results by one or more properties with reducer functions.
 * <p>
 * Groups the results in the pipeline based on one or more properties. Each group should have at least one reducer function that
 * handles the group entries, either counting them or performing multiple aggregate operations.
 * </p>
 *
 * <h3>Example Usage:</h3>
 *
 * <pre>
 *
 * {
 *     &#64;code
 *     // Group by category and count items
 *     GroupBy<String, String> groupBy = GroupBy.of("category").reduce(Reducers.count().as("item_count"));
 *
 *     // Group by multiple fields with multiple reducers
 *     GroupBy<String, String> complexGroup = GroupBy.of("category", "brand").reduce(Reducers.count().as("count"))
 *             .reduce(Reducers.avg("@price").as("avg_price"));
 * }
 * </pre>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Aleksandar Todorov
 * @since 7.5
 * @see Reducer
 * @see Reducers
 * @see ReduceFunction
 * @see PostProcessingOperation
 */
@Experimental
public class GroupBy<K, V> implements PostProcessingOperation<K, V> {

    private final List<K> properties;

    private final List<Reducer<K>> reducers;

    /**
     * Creates a new GROUPBY operation.
     *
     * @param properties the properties to group by
     */
    public GroupBy(List<K> properties) {
        this.properties = new ArrayList<>(properties);
        this.reducers = new ArrayList<>();
    }

    @SafeVarargs
    public static <K, V> GroupBy<K, V> of(K... properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GroupBy<K, V> reduce(Reducer<K> reducer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
