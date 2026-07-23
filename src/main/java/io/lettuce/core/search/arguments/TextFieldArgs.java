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
 * Field arguments for TEXT fields in a RediSearch index.
 * <p>
 * Text fields are specifically designed for storing human language text. When indexing text fields, Redis performs several
 * transformations to optimize search capabilities. The text is transformed to lowercase, allowing case-insensitive searches.
 * The data is tokenized, meaning it is split into individual words or tokens, which enables efficient full-text search
 * functionality.
 *
 * @param <K> Key type
 * @see <a href=
 *      "https://redis.io/docs/latest/develop/interact/search-and-query/basic-constructs/field-and-type-options/#text-fields">Text
 *      Fields</a>
 * @since 6.8
 * @author Tihomir Mateev
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class TextFieldArgs<K> extends FieldArgs<K> {

    /**
     * Phonetic matchers for text fields.
     */
    public enum PhoneticMatcher {

        ENGLISH("dm:en"), FRENCH("dm:fr"), PORTUGUESE("dm:pt"), SPANISH("dm:es");

        private final String matcher;

        PhoneticMatcher(String matcher) {
            this.matcher = matcher;
        }

        public String getMatcher() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private Optional<Long> weight = Optional.empty();

    private boolean noStem;

    private Optional<PhoneticMatcher> phonetic = Optional.empty();

    private boolean withSuffixTrie;

    public static <K> Builder<K> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFieldType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Long> getWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNoStem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<PhoneticMatcher> getPhonetic() {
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
     * Builder for {@link TextFieldArgs}.
     *
     * @param <K> Key type
     */
    public static class Builder<K> extends FieldArgs.Builder<K, TextFieldArgs<K>, Builder<K>> {

        public Builder() {
            super(new TextFieldArgs<>());
        }

        public Builder<K> weight(long weight) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K> noStem() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K> phonetic(PhoneticMatcher matcher) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K> withSuffixTrie() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
