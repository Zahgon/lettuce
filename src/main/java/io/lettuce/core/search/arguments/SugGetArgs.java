/*
 * Copyright 2011-2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;

/**
 * Arguments for the FT.SUGGET command.
 * <p>
 * This class provides a builder pattern for constructing arguments for getting completion suggestions from an auto-complete
 * dictionary. The FT.SUGGET command retrieves completion suggestions for a prefix from an auto-complete suggestion dictionary.
 * </p>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.8
 */
public class SugGetArgs<K, V> {

    private boolean fuzzy;

    private boolean withScores;

    private boolean withPayloads;

    private Long max;

    /**
     * Builder entry points for {@link SugGetArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static <K, V> SugGetArgs<K, V> fuzzy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> SugGetArgs<K, V> withScores() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> SugGetArgs<K, V> withPayloads() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> SugGetArgs<K, V> max(long max) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SugGetArgs<K, V> fuzzy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SugGetArgs<K, V> withScores() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SugGetArgs<K, V> withPayloads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SugGetArgs<K, V> max(long max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithScores() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithPayloads() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
