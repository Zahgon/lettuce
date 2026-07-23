/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for {@code SORTBY} clause.
 *
 * @param <K> Key type.
 * @see <a href="https://redis.io/docs/latest/develop/interact/search-and-query/advanced-concepts/sorting/">Sorting</a>
 * @since 6.8
 * @author Tihomir Mateev
 */
public class SortByArgs<K> {

    private K attribute;

    private boolean isDescending;

    private boolean withCount;

    public static <K> SortByArgs.Builder<K> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link SortByArgs}.
     * <p>
     * As a final step the {@link SortByArgs.Builder#build()} method needs to be executed to create the final {@link SortByArgs}
     * instance.
     *
     * @param <K> the key type
     * @see <a href="https://redis.io/docs/latest/commands/ft.create/">FT.CREATE</a>
     */
    public static class Builder<K> {

        private final SortByArgs<K> sortByArgs = new SortByArgs<>();

        public SortByArgs.Builder<K> attribute(K attribute) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SortByArgs.Builder<K> descending() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SortByArgs.Builder<K> withCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SortByArgs<K> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void build(CommandArgs<K, ?> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
