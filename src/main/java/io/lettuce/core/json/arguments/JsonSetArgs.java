/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.json.arguments;

import io.lettuce.core.CompositeArgument;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/docs/latest/commands/json.set/">JSON.SET</a> command.
 * <p>
 * {@link JsonSetArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 6.5
 */
public class JsonSetArgs implements CompositeArgument {

    private boolean nx;

    private boolean xx;

    private FphaType fphaType;

    /**
     * Floating-point homogeneous array type for the {@literal FPHA} block of the {@literal JSON.SET} command.
     *
     * @since 7.6
     */
    public enum FphaType {

        FP16(CommandKeyword.FP16), BF16(CommandKeyword.BF16), FP32(CommandKeyword.FP32), FP64(CommandKeyword.FP64);

        private final CommandKeyword keyword;

        FphaType(CommandKeyword keyword) {
            this.keyword = keyword;
        }
    }

    /**
     * Builder entry points for {@link JsonSetArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static JsonSetArgs nx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static JsonSetArgs xx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static JsonSetArgs fpha(FphaType fphaType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static JsonSetArgs defaults() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public JsonSetArgs nx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonSetArgs xx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonSetArgs fpha(FphaType fphaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonSetArgs defaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
