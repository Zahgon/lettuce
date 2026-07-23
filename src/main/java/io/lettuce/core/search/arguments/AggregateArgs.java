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
import java.util.*;
import java.util.Arrays;

/**
 * Argument list builder for {@code FT.AGGREGATE} command.
 *
 * <p>
 * FT.AGGREGATE runs a search query on an index and performs aggregate transformations on the results. It provides a powerful
 * aggregation pipeline that can group, sort, apply mathematical expressions, filter, and limit results in a single command.
 * </p>
 *
 * <h3>Basic Usage:</h3>
 *
 * <pre>
 *
 * {
 *     &#64;code
 *     // Simple aggregation with grouping and counting
 *     AggregateArgs<String, String> args = AggregateArgs.<String, String> builder().groupBy("category")
 *             .reduce(Reducer.count().as("count")).sortBy("count", SortDirection.DESC).build();
 *     SearchReply<String, String> result = redis.ftAggregate("myindex", "*", args);
 * }
 * </pre>
 *
 * <h3>Advanced Pipeline Example:</h3>
 *
 * <pre>
 *
 * {
 *     &#64;code
 *     // Complex aggregation pipeline
 *     AggregateArgs<String, String> args = AggregateArgs.<String, String> builder().load("price", "quantity", "category")
 *             .apply("@price * @quantity", "total_value").filter("@total_value > 100").groupBy("category")
 *             .reduce(Reducer.sum("@total_value").as("category_total")).reduce(Reducer.avg("@price").as("avg_price"))
 *             .sortBy("category_total", SortDirection.DESC).limit(0, 10).dialect(QueryDialects.DIALECT2).build();
 * }
 * </pre>
 *
 * <h3>Supported Operations:</h3>
 * <ul>
 * <li><strong>LOAD</strong> - Load document attributes from source documents</li>
 * <li><strong>GROUPBY</strong> - Group results by one or more properties with reducers</li>
 * <li><strong>SORTBY</strong> - Sort results by properties with ASC/DESC directions</li>
 * <li><strong>APPLY</strong> - Apply mathematical expressions to create computed fields</li>
 * <li><strong>FILTER</strong> - Filter results using predicate expressions</li>
 * <li><strong>LIMIT</strong> - Limit and paginate results</li>
 * <li><strong>WITHCURSOR</strong> - Use cursor-based pagination for large result sets</li>
 * </ul>
 *
 * <h3>Performance Considerations:</h3>
 * <ul>
 * <li>Attributes used in GROUPBY and SORTBY should be stored as SORTABLE for optimal performance</li>
 * <li>LOAD operations can hurt performance as they require HMGET operations on each record</li>
 * <li>Use SORTBY with MAX for efficient top-N queries</li>
 * <li>Consider using WITHCURSOR for large result sets to avoid memory issues</li>
 * </ul>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @since 6.8
 * @author Tihomir Mateev
 * @see <a href="https://redis.io/docs/latest/commands/ft.aggregate/">FT.AGGREGATE</a>
 * @see <a href="https://redis.io/docs/latest/develop/interact/search-and-query/advanced-concepts/aggregations/">Redis
 *      Aggregations Guide</a>
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class AggregateArgs<K, V> {

    private Optional<Boolean> verbatim = Optional.empty();

    private final List<LoadField<K>> loadFields = new ArrayList<>();

    private Optional<Duration> timeout = Optional.empty();

    /**
     * Ordered list of pipeline operations (GROUPBY, SORTBY, APPLY, FILTER). These operations must be applied in the order
     * specified by the user.
     */
    private final List<PipelineOperation<K, ?>> pipelineOperations = new ArrayList<>();

    private Optional<WithCursor> withCursor = Optional.empty();

    private final Map<K, V> params = new HashMap<>();

    private Optional<V> scorer = Optional.empty();

    private Optional<Boolean> addScores = Optional.empty();

    private QueryDialects dialect = QueryDialects.DIALECT2;

    public static <K, V> Builder<K, V> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link AggregateArgs}.
     *
     * @param <K> Key type.
     * @param <V> Value type.
     */
    public static class Builder<K, V> {

        private final AggregateArgs<K, V> args = new AggregateArgs<>();

        public Builder<K, V> verbatim() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> load(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> load(K field, K alias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> loadAll() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> timeout(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> groupBy(GroupBy<K, V> groupBy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> sortBy(SortBy<K> sortBy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> apply(Apply<K, V> apply) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> limit(long offset, long num) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> filter(V filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> withCursor(WithCursor withCursor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> param(K name, V value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> scorer(V scorer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> addScores() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> dialect(QueryDialects dialect) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SafeVarargs
        public final Builder<K, V> groupBy(K... properties) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> sortBy(K property, SortDirection direction) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> apply(V expression, K name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AggregateArgs<K, V> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<WithCursor> getWithCursor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Interface for pipeline operations that need to be applied in user-specified order. This includes GROUPBY, SORTBY, APPLY,
     * and FILTER operations.
     */
    public interface PipelineOperation<K, V> {

        /**
         * Build the operation arguments into the command args.
         *
         * @param args the command args to build into
         */
        void build(CommandArgs<K, V> args);
    }

    // Helper classes
    public static class LoadField<K> {

        final K field;

        final K alias;

        LoadField(K field, K alias) {
            this.field = field;
            this.alias = alias;
        }
    }

    public static class Limit<K, V> implements PipelineOperation<K, V> {

        final long offset;

        final long num;

        Limit(long offset, long num) {
            this.offset = offset;
            this.num = num;
        }

        @Override
        public void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class WithCursor {

        final Optional<Long> count;

        final Optional<Duration> maxIdle;

        public WithCursor(Long count, Optional<Duration> maxIdle) {
            this.count = Optional.ofNullable(count);
            this.maxIdle = maxIdle;
        }

        public static WithCursor of(Long count, Duration maxIdle) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static WithCursor of(Long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a GROUPBY clause in an aggregation pipeline.
     *
     * <p>
     * Groups the results in the pipeline based on one or more properties. Each group should have at least one reducer function
     * that handles the group entries, either counting them or performing multiple aggregate operations.
     * </p>
     *
     * <h3>Example Usage:</h3>
     *
     * <pre>
     *
     * {
     *     &#64;code
     *     // Group by category and count items
     *     GroupBy<String, String> groupBy = GroupBy.of("category").reduce(Reducer.count().as("item_count"));
     *
     *     // Group by multiple fields with multiple reducers
     *     GroupBy<String, String> complexGroup = GroupBy.of("category", "brand").reduce(Reducer.count().as("count"))
     *             .reduce(Reducer.avg("@price").as("avg_price")).reduce(Reducer.sum("@quantity").as("total_quantity"));
     * }
     * </pre>
     *
     * <h3>Supported Reducers:</h3>
     * <ul>
     * <li><strong>COUNT</strong> - Count the number of records in each group</li>
     * <li><strong>SUM</strong> - Sum numeric values within each group</li>
     * <li><strong>AVG</strong> - Calculate average of numeric values</li>
     * <li><strong>MIN/MAX</strong> - Find minimum/maximum values</li>
     * <li><strong>COUNT_DISTINCT</strong> - Count distinct values</li>
     * </ul>
     *
     * <p>
     * <strong>Performance Note:</strong> Properties used in GROUPBY should be stored as SORTABLE in the index for optimal
     * performance.
     * </p>
     */
    public static class GroupBy<K, V> implements PipelineOperation<K, V> {

        private final List<K> properties;

        private final List<Reducer<K, V>> reducers;

        public GroupBy(List<K> properties) {
            this.properties = new ArrayList<>(properties);
            this.reducers = new ArrayList<>();
        }

        public GroupBy<K, V> reduce(Reducer<K, V> reducer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SafeVarargs
        public static <K, V> GroupBy<K, V> of(K... properties) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a SORTBY clause in an aggregation pipeline.
     *
     * <p>
     * Sorts the pipeline results up until the point of SORTBY, using a list of properties. By default, sorting is ascending,
     * but ASC or DESC can be specified for each property.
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
     *     // Sort with MAX optimization for top-N queries
     *     SortBy<String> topN = SortBy.of("score", SortDirection.DESC).max(100) // Only sort top 100 results
     *             .withCount(); // Include accurate count
     *
     *     // Multiple sort criteria
     *     SortBy<String> multiSort = SortBy.of(new SortProperty<>("category", SortDirection.ASC),
     *             new SortProperty<>("price", SortDirection.DESC));
     * }
     * </pre>
     *
     * <h3>Performance Optimizations:</h3>
     * <ul>
     * <li><strong>MAX</strong> - Optimizes sorting by only processing the top N results</li>
     * <li><strong>WITHCOUNT</strong> - Returns accurate counts but processes all results</li>
     * <li><strong>SORTABLE fields</strong> - Use SORTABLE attribute in index for best performance</li>
     * </ul>
     *
     * <p>
     * <strong>Performance Note:</strong> Use {@code max()} for efficient top-N queries instead of sorting all results and then
     * using LIMIT.
     * </p>
     */
    public static class SortBy<K> implements PipelineOperation<K, Object> {

        private final List<SortProperty<K>> properties;

        private Optional<Long> max = Optional.empty();

        private boolean withCount = false;

        public SortBy(List<SortProperty<K>> properties) {
            this.properties = new ArrayList<>(properties);
        }

        public SortBy<K> max(long max) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SortBy<K> withCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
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

    /**
     * Represents an APPLY clause in an aggregation pipeline.
     *
     * <p>
     * Applies a 1-to-1 transformation on one or more properties and either stores the result as a new property down the
     * pipeline or replaces any property using this transformation. APPLY can perform arithmetic operations on numeric
     * properties or apply functions depending on property types.
     * </p>
     *
     * <h3>Example Usage:</h3>
     *
     * <pre>
     *
     * {
     *     &#64;code
     *     // Calculate total value from price and quantity
     *     Apply<String, String> totalValue = new Apply<>("@price * @quantity", "total_value");
     *
     *     // Mathematical operations
     *     Apply<String, String> discount = new Apply<>("@price * 0.9", "discounted_price");
     *
     *     // String operations
     *     Apply<String, String> fullName = new Apply<>("@first_name + ' ' + @last_name", "full_name");
     *
     *     // Date operations
     *     Apply<String, String> dayOfWeek = new Apply<>("day(@timestamp)", "day");
     * }
     * </pre>
     *
     * <h3>Supported Operations:</h3>
     * <ul>
     * <li><strong>Arithmetic:</strong> +, -, *, /, %, ^</li>
     * <li><strong>Mathematical functions:</strong> sqrt(), log(), abs(), ceil(), floor()</li>
     * <li><strong>String functions:</strong> upper(), lower(), substr()</li>
     * <li><strong>Date functions:</strong> day(), hour(), minute(), month(), year()</li>
     * <li><strong>Geo functions:</strong> geodistance()</li>
     * </ul>
     *
     * <p>
     * The expression is evaluated dynamically for each record in the pipeline and the result is stored as a new property that
     * can be referenced by further operations.
     * </p>
     */
    public static class Apply<K, V> implements PipelineOperation<K, V> {

        private final V expression;

        private final K name;

        public Apply(V expression, K name) {
            this.expression = expression;
            this.name = name;
        }

        @Override
        public void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> Apply<K, V> of(V expression, K name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a REDUCE function in a GROUPBY clause.
     *
     * <p>
     * Reducers handle group entries in a GROUPBY operation, performing aggregate operations like counting, summing, averaging,
     * or finding min/max values. Each reducer can have an optional alias using the AS keyword.
     * </p>
     *
     * <h3>Example Usage:</h3>
     *
     * <pre>
     *
     * {
     *     &#64;code
     *     // Count items in each group
     *     Reducer<String, String> count = Reducer.count().as("item_count");
     *
     *     // Sum numeric values
     *     Reducer<String, String> totalSales = Reducer.sum("@sales").as("total_sales");
     *
     *     // Calculate average
     *     Reducer<String, String> avgPrice = Reducer.avg("@price").as("average_price");
     *
     *     // Find extremes
     *     Reducer<String, String> maxScore = Reducer.max("@score").as("highest_score");
     *     Reducer<String, String> minPrice = Reducer.min("@price").as("lowest_price");
     *
     *     // Count distinct values
     *     Reducer<String, String> uniqueUsers = Reducer.countDistinct("@user_id").as("unique_users");
     * }
     * </pre>
     *
     * <h3>Available Reducer Functions:</h3>
     * <ul>
     * <li><strong>COUNT</strong> - Count the number of records in the group</li>
     * <li><strong>SUM</strong> - Sum all numeric values of a field</li>
     * <li><strong>AVG</strong> - Calculate the average of numeric values</li>
     * <li><strong>MIN</strong> - Find the minimum value</li>
     * <li><strong>MAX</strong> - Find the maximum value</li>
     * <li><strong>COUNT_DISTINCT</strong> - Count unique values of a field</li>
     * </ul>
     *
     * <p>
     * If no alias is provided using {@code as()}, the resulting field name will be the function name combined with the field
     * name (e.g., "count_distinct(@user_id)").
     * </p>
     */
    public static class Reducer<K, V> {

        private final String function;

        private final List<V> args;

        private Optional<K> alias = Optional.empty();

        public Reducer(String function, List<V> args) {
            this.function = function;
            this.args = new ArrayList<>(args);
        }

        public Reducer<K, V> as(K alias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> Reducer<K, V> count() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> Reducer<K, V> sum(V field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> Reducer<K, V> avg(V field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> Reducer<K, V> min(V field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> Reducer<K, V> max(V field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> Reducer<K, V> countDistinct(V field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a FILTER clause in an aggregation pipeline.
     *
     * <p>
     * Filters the results using predicate expressions relating to values in each result. Filters are applied after the query
     * and relate to the current state of the pipeline. This allows filtering on computed fields created by APPLY operations or
     * reducer results.
     * </p>
     */
    public static class Filter<K, V> implements PipelineOperation<K, V> {

        private final V expression;

        public Filter(V expression) {
            this.expression = expression;
        }

        @Override
        public void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a sort property with direction.
     */
    public static class SortProperty<K> {

        final K property;

        final SortDirection direction;

        public SortProperty(K property, SortDirection direction) {
            this.property = property;
            this.direction = direction;
        }
    }

    /**
     * Sort direction enumeration.
     */
    public enum SortDirection {

        ASC, DESC
    }
}
