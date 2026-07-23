/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/lcs">LCS</a> command. Static import the methods from
 * {@link LcsArgs.Builder} and call the methods: {@code keys(…)} .
 * <p>
 * {@link LcsArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Seonghwan Lee
 * @since 6.6
 * @see <a href="https://redis.io/commands/lcs">LCS command refference</a>
 */
public class LcsArgs implements CompositeArgument {

    private boolean justLen;

    private int minMatchLen;

    private boolean withMatchLen;

    private boolean withIdx;

    private String[] keys;

    /**
     * Builder entry points for {@link LcsArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static LcsArgs keys(String... keys) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public LcsArgs minMatchLen(int minMatchLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LcsArgs justLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LcsArgs withMatchLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LcsArgs withIdx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LcsArgs by(String... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithIdx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
