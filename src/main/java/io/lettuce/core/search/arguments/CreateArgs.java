/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalLong;
import static io.lettuce.core.protocol.CommandKeyword.*;

/**
 * Argument list builder for {@code FT.CREATE}.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @see <a href="https://redis.io/docs/latest/commands/ft.create/">FT.CREATE</a>
 * @since 6.8
 * @author Tihomir Mateev
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class CreateArgs<K, V> {

    /**
     * Possible target types for the index.
     */
    public enum TargetType {

        HASH, JSON
    }

    private Optional<TargetType> on = Optional.of(TargetType.HASH);

    private final List<K> prefixes = new ArrayList<>();

    private Optional<V> filter = Optional.empty();

    private Optional<DocumentLanguage> defaultLanguage = Optional.empty();

    private Optional<K> languageField = Optional.empty();

    private OptionalDouble defaultScore = OptionalDouble.empty();

    private Optional<K> scoreField = Optional.empty();

    private Optional<K> payloadField = Optional.empty();

    private boolean maxTextFields = false;

    private OptionalLong temporary = OptionalLong.empty();

    private boolean noOffsets = false;

    private boolean noHighlight = false;

    private boolean noFields = false;

    private boolean noFrequency = false;

    private boolean skipInitialScan = false;

    private Optional<List<V>> stopWords = Optional.empty();

    public static <K, V> Builder<K, V> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link CreateArgs}.
     * <p>
     * As a final step the {@link Builder#build()} method needs to be executed to create the final {@link CreateArgs} instance.
     *
     * @param <K> the key type
     * @param <V> the value type
     * @see <a href="https://redis.io/docs/latest/commands/ft.create/">FT.CREATE</a>
     */
    public static class Builder<K, V> {

        private final CreateArgs<K, V> instance = new CreateArgs<>();

        public Builder<K, V> on(TargetType targetType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> withPrefix(K prefix) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> withPrefixes(List<K> prefixes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> filter(V filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> defaultLanguage(DocumentLanguage language) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> languageField(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> defaultScore(double score) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> scoreField(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> payloadField(K field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> maxTextFields() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> temporary(long seconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> noOffsets() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> noHighlighting() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> noFields() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> noFrequency() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> skipInitialScan() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> stopWords(List<V> stopWords) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CreateArgs<K, V> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public Optional<TargetType> getOn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<K> getPrefixes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<V> getFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<DocumentLanguage> getDefaultLanguage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<K> getLanguageField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OptionalDouble getDefaultScore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<K> getScoreField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<K> getPayloadField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMaxTextFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OptionalLong getTemporary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNoOffsets() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNoHighlight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNoFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNoFrequency() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSkipInitialScan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<List<V>> getStopWords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
