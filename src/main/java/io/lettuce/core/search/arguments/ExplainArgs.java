/*
 * Copyright 2011-2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;

/**
 * Argument list builder for the Redis <a href="https://redis.io/docs/latest/commands/ft.explain/">FT.EXPLAIN</a> command.
 * Static import methods are available.
 * <p>
 * {@link ExplainArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.8
 */
public class ExplainArgs<K, V> {

    private QueryDialects dialect = QueryDialects.DIALECT2;

    /**
     * Builder entry points for {@link ExplainArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static <K, V> ExplainArgs<K, V> dialect(QueryDialects dialect) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ExplainArgs<K, V> dialect(QueryDialects dialect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
