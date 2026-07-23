/*
 * Copyright 2011-2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;

/**
 * Arguments for the FT.SUGADD command.
 * <p>
 * This class provides a builder pattern for constructing arguments for adding suggestions to an auto-complete dictionary. The
 * FT.SUGADD command adds a suggestion string to an auto-complete suggestion dictionary with a specified score.
 * </p>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.8
 */
public class SugAddArgs<K, V> {

    private boolean incr;

    private V payload;

    /**
     * Builder entry points for {@link SugAddArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static <K, V> SugAddArgs<K, V> incr() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K, V> SugAddArgs<K, V> payload(V payload) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SugAddArgs<K, V> incr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SugAddArgs<K, V> payload(V payload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
