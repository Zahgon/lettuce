/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import static io.lettuce.core.protocol.CommandKeyword.NX;
import static io.lettuce.core.protocol.CommandKeyword.XX;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/msetex">MSETEX</a> command starting from Redis 8.4
 * Static import the methods from {@link Builder} and chain the method calls: {@code ex(10).nx()}.
 * <p>
 * {@link MSetExArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Aleksandar Todorov
 * @since 7.1
 */
public class MSetExArgs implements CompositeArgument {

    private Long ex;

    private Long exAt;

    private Long px;

    private Long pxAt;

    private boolean nx = false;

    private boolean xx = false;

    private boolean keepttl = false;

    /**
     * Builder entry points for {@link MSetExArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static MSetExArgs ex(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static MSetExArgs exAt(Instant timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static MSetExArgs px(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static MSetExArgs pxAt(Instant timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static MSetExArgs nx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static MSetExArgs xx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static MSetExArgs keepttl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public MSetExArgs ex(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MSetExArgs exAt(Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MSetExArgs px(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MSetExArgs pxAt(Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MSetExArgs nx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MSetExArgs keepttl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MSetExArgs xx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
