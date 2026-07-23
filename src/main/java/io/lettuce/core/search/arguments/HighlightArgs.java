/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Argument list builder for {@code HIGHLIGHT} clause.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @see <a href=
 *      "https://redis.io/docs/latest/develop/interact/search-and-query/advanced-concepts/highlighting/">Highlighting</a>
 * @since 6.8
 * @author Tihomir Mateev
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class HighlightArgs<K, V> {

    private final List<K> fields = new ArrayList<>();

    private Optional<Tags<V>> tags = Optional.empty();

    public static <K, V> HighlightArgs.Builder<K, V> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link HighlightArgs}.
     * <p>
     * As a final step the {@link HighlightArgs.Builder#build()} method needs to be executed to create the final
     * {@link SortByArgs} instance.
     *
     * @param <K> the key type
     * @see <a href="https://redis.io/docs/latest/commands/ft.create/">FT.CREATE</a>
     */
    public static class Builder<K, V> {

        private final HighlightArgs<K, V> highlightArgs = new HighlightArgs<>();

        public HighlightArgs.Builder<K, V> field(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public HighlightArgs.Builder<K, V> tags(V startTag, V endTag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public HighlightArgs<K, V> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class Tags<V> {

        private final V startTag;

        private final V endTag;

        Tags(V startTag, V endTag) {
            this.startTag = startTag;
            this.endTag = endTag;
        }
    }
}
