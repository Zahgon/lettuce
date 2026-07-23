/*
 * Copyright 2011-2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represents the result of a Redis FT.SPELLCHECK command.
 * <p>
 * Contains a list of misspelled terms from the query, each with their spelling suggestions. The misspelled terms are ordered by
 * their order of appearance in the query.
 * </p>
 *
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.8
 */
public class SpellCheckResult<V> {

    private final List<MisspelledTerm<V>> misspelledTerms = new ArrayList<>();

    public SpellCheckResult() {
    }

    public List<MisspelledTerm<V>> getMisspelledTerms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasMisspelledTerms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMisspelledTermCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addMisspelledTerm(MisspelledTerm<V> vMisspelledTerm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents a misspelled term and its spelling suggestions.
     *
     * @param <V> Value type.
     */
    public static class MisspelledTerm<V> {

        private final V term;

        private final List<Suggestion<V>> suggestions;

        /**
         * Create a new misspelled term.
         *
         * @param term the misspelled term
         * @param suggestions the list of spelling suggestions
         */
        public MisspelledTerm(V term, List<Suggestion<V>> suggestions) {
            this.term = term;
            this.suggestions = suggestions;
        }

        public V getTerm() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<Suggestion<V>> getSuggestions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean hasSuggestions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getSuggestionCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a spelling suggestion with its score.
     *
     * @param <V> Value type.
     */
    public static class Suggestion<V> {

        private final double score;

        private final V suggestion;

        /**
         * Create a new spelling suggestion.
         *
         * @param score the suggestion score
         * @param suggestion the suggested term
         */
        public Suggestion(double score, V suggestion) {
            this.score = score;
            this.suggestion = suggestion;
        }

        public double getScore() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public V getSuggestion() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
