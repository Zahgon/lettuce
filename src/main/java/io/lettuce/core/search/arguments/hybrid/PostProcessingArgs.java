/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments.hybrid;

import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.search.aggregateutils.Apply;
import io.lettuce.core.search.aggregateutils.Filter;
import io.lettuce.core.search.aggregateutils.GroupBy;
import io.lettuce.core.search.aggregateutils.Limit;
import io.lettuce.core.search.aggregateutils.PostProcessingOperation;
import io.lettuce.core.search.aggregateutils.SortBy;
import java.util.ArrayList;
import java.util.List;

/**
 * Argument list builder for FT.HYBRID and FT.AGGREGATE post-processing operations. Operations are applied in user-specified
 * order after the COMBINE clause.
 * <p>
 * The builder provides dedicated methods for each operation type with validation:
 * </p>
 * <ul>
 * <li>{@link Builder#groupBy(GroupBy)} - Only one GROUPBY allowed</li>
 * <li>{@link Builder#sortBy(SortBy)} - Only one SORTBY allowed</li>
 * <li>{@link Builder#limit(Limit)} - Only one LIMIT allowed</li>
 * <li>{@link Builder#apply(Apply)} - Multiple APPLY operations allowed</li>
 * <li>{@link Builder#filter(Filter)} - Only one FILTER allowed</li>
 * </ul>
 *
 * <h3>Basic Usage:</h3>
 *
 * <pre>
 *
 * {
 *     &#64;code
 *     PostProcessingArgs<String, String> args = PostProcessingArgs.<String, String> builder().load("@price", "@category")
 *             .groupBy(GroupBy.of("@category").reduce(Reducers.count().as("total")))
 *             .apply(Apply.of("@price * 0.9", "discounted_price")).sortBy(SortBy.of("@discounted_price", SortDirection.DESC))
 *             .filter(Filter.of("@discounted_price > 100")).limit(Limit.of(0, 10)).build();
 * }
 * </pre>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Aleksandar Todorov
 * @since 7.2
 * @see GroupBy
 * @see Apply
 * @see SortBy
 * @see Filter
 * @see Limit
 */
@Experimental
public class PostProcessingArgs<K, V> {

    private final List<K> loadFields = new ArrayList<>();

    private boolean loadAll = false;

    /**
     * Ordered list of pipeline operations (GROUPBY, SORTBY, APPLY, FILTER, LIMIT). These operations are applied in the order
     * specified by the user.
     */
    private final List<PostProcessingOperation<K, ?>> postProcessingOperations = new ArrayList<>();

    // Tracking flags for single-use operations
    private boolean hasGroupBy = false;

    private boolean hasSortBy = false;

    private boolean hasFilter = false;

    private boolean hasLimit = false;

    public static <K, V> Builder<K, V> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link PostProcessingArgs}.
     *
     * @param <K> Key type.
     * @param <V> Value type.
     */
    public static class Builder<K, V> {

        private final PostProcessingArgs<K, V> instance = new PostProcessingArgs<>();

        @SafeVarargs
        public final Builder<K, V> load(K... fields) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> loadAll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> groupBy(GroupBy<K, V> groupBy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> sortBy(SortBy<K> sortBy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> limit(Limit limit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> apply(Apply<K, V> apply) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> filter(Filter<K, V> filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public PostProcessingArgs<K, V> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
