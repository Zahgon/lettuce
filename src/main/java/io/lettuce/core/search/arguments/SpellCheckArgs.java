/*
 * Copyright 2011-2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import java.util.ArrayList;
import java.util.List;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/docs/latest/commands/ft.spellcheck/">FT.SPELLCHECK</a> command.
 * Static import methods are available.
 * <p>
 * {@link SpellCheckArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.8
 */
public class SpellCheckArgs<K, V> {

    private Long distance;

    private Long dialect;

    private final List<TermsClause<K, V>> termsClauses = new ArrayList<>();

    /**
     * Builder entry points for {@link SpellCheckArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static <K, V> SpellCheckArgs<K, V> distance(long distance) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> SpellCheckArgs<K, V> dialect(long dialect) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SafeVarargs
        public static <K, V> SpellCheckArgs<K, V> termsInclude(K dictionary, V... terms) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SafeVarargs
        public static <K, V> SpellCheckArgs<K, V> termsExclude(K dictionary, V... terms) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SpellCheckArgs<K, V> distance(long distance) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SpellCheckArgs<K, V> dialect(long dialect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final SpellCheckArgs<K, V> termsInclude(K dictionary, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final SpellCheckArgs<K, V> termsExclude(K dictionary, V... terms) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents a TERMS clause (INCLUDE or EXCLUDE).
     */
    private static class TermsClause<K, V> {

        enum Type {

            INCLUDE, EXCLUDE
        }

        private final Type type;

        private final K dictionary;

        private final V[] terms;

        @SafeVarargs
        TermsClause(Type type, K dictionary, V... terms) {
            this.type = type;
            this.dictionary = dictionary;
            this.terms = terms;
        }

        void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
