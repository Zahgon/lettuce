/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.json.arguments;

import io.lettuce.core.CompositeArgument;
import io.lettuce.core.protocol.CommandArgs;

/**
 * Argument list builder for the RedisJSON commands that require ranges. By default, start and end indexes are set to 0.
 * Modifying these values might have different effects depending on the command they are supplied to.
 * <p>
 * {@link JsonRangeArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Tihomir Mateev
 * @since 6.5
 * @see <a href="https://redis.io/docs/latest/commands/json.arrindex/">JSON.ARRINDEX</a>
 * @see <a href="https://redis.io/docs/latest/commands/json.arrtrim/">JSON.ARRTRIM</a>
 */
public class JsonRangeArgs implements CompositeArgument {

    /**
     * Default start index to indicate where to start slicing the array
     */
    public static final int DEFAULT_START_INDEX = 0;

    /**
     * Default end index to indicate where to stop slicing the array
     */
    public static final int DEFAULT_END_INDEX = 0;

    private long start = DEFAULT_START_INDEX;

    private long stop = DEFAULT_END_INDEX;

    /**
     * Builder entry points for {@link JsonRangeArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static JsonRangeArgs start(long start) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static JsonRangeArgs stop(long stop) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static JsonRangeArgs defaults() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public JsonRangeArgs start(long start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonRangeArgs stop(long stop) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
