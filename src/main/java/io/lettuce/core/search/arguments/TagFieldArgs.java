/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;
import java.util.Optional;
import static io.lettuce.core.protocol.CommandKeyword.*;

/**
 * Field arguments for TAG fields in a RediSearch index.
 * <p>
 * Tag fields are used to store textual data that represents a collection of data tags or labels. Tag fields are characterized
 * by their low cardinality, meaning they typically have a limited number of distinct values. Unlike text fields, tag fields are
 * stored as-is without tokenization or stemming. They are useful for organizing and categorizing data, making it easier to
 * filter and retrieve documents based on specific tags.
 *
 * @param <K> Key type
 * @see <a href=
 *      "https://redis.io/docs/latest/develop/interact/search-and-query/basic-constructs/field-and-type-options/#tag-fields">Tag
 *      Fields</a>
 * @since 6.8
 * @author Tihomir Mateev
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class TagFieldArgs<K> extends FieldArgs<K> {

    private Optional<String> separator = Optional.empty();

    private boolean caseSensitive;

    private boolean withSuffixTrie;

    public static <K> Builder<K> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFieldType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getSeparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCaseSensitive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithSuffixTrie() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void buildTypeSpecificArgs(CommandArgs<K, ?> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link TagFieldArgs}.
     *
     * @param <K> Key type
     */
    public static class Builder<K> extends FieldArgs.Builder<K, TagFieldArgs<K>, Builder<K>> {

        public Builder() {
            super(new TagFieldArgs<>());
        }

        public Builder<K> separator(String separator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K> caseSensitive() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K> withSuffixTrie() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
