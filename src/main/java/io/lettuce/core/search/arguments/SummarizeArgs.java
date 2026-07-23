/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 * limitations under the License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Argument list builder for {@code SUMMARIZE} clause.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @see <a href="https://redis.io/docs/latest/develop/interact/search-and-query/advanced-concepts/highlight/">Highlighing</a>
 * @since 6.8
 * @author Tihomir Mateev
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class SummarizeArgs<K, V> {

    private final List<K> fields = new ArrayList<>();

    private Optional<Long> frags = Optional.empty();

    private Optional<Long> len = Optional.empty();

    private Optional<V> separator = Optional.empty();

    public static <K, V> SummarizeArgs.Builder<K, V> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link SummarizeArgs}.
     * <p>
     * As a final step the {@link SummarizeArgs.Builder#build()} method needs to be executed to create the final
     * {@link SortByArgs} instance.
     *
     * @param <K> the key type
     * @see <a href="https://redis.io/docs/latest/commands/ft.create/">FT.CREATE</a>
     */
    public static class Builder<K, V> {

        private final SummarizeArgs<K, V> summarizeArgs = new SummarizeArgs<>();

        public SummarizeArgs.Builder<K, V> field(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SummarizeArgs.Builder<K, V> fragments(long frags) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Set the number of context words each fragment should contain. Context words surround the found term. A higher value
         * will return a larger block of text. If not specified, the default value is 20.
         *
         * @param len the length of the fragments
         * @return the instance of the current {@link SummarizeArgs.Builder} for the purpose of method chaining
         */
        public SummarizeArgs.Builder<K, V> len(long len) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SummarizeArgs.Builder<K, V> separator(V separator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SummarizeArgs<K, V> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
