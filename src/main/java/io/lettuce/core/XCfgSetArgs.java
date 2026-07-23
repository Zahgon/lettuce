/*
 * Copyright 2026, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import java.util.Objects;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis XCFGSET command.
 * <p>
 * {@link XCfgSetArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Aleksandar Todorov
 * @since 7.3
 */
public class XCfgSetArgs implements CompositeArgument {

    private Long idmpDuration;

    private Long idmpMaxsize;

    /**
     * Builder entry points for {@link XCfgSetArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static XCfgSetArgs idmpDuration(long duration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XCfgSetArgs idmpMaxsize(long maxsize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public XCfgSetArgs idmpDuration(long duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XCfgSetArgs idmpMaxsize(long maxsize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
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
}
