/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.aggregateutils;

import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * LIMIT post-processing operation. Limits the number of results for pagination.
 *
 * <h3>Example Usage:</h3>
 *
 * <pre>
 *
 * {
 *     &#64;code
 *     // Get first 10 results
 *     Limit<String, String> limit = Limit.of(0, 10);
 *
 *     // Get results 50-100
 *     Limit<String, String> paginated = Limit.of(50, 50);
 * }
 * </pre>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Aleksandar Todorov
 * @since 7.5
 * @see PostProcessingOperation
 */
@Experimental
public class Limit<K, V> implements PostProcessingOperation<K, V> {

    private final long offset;

    private final long num;

    /**
     * Creates a new LIMIT operation.
     *
     * @param offset the zero-based starting index
     * @param num the maximum number of results to return
     */
    public Limit(long offset, long num) {
        this.offset = offset;
        this.num = num;
    }

    public static <K, V> Limit<K, V> of(long offset, long num) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getNum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
