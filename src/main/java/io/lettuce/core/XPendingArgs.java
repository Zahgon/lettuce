/*
 * Copyright 2021-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 *
 * This file contains contributions from third-party contributors
 * licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.lettuce.core;

import java.time.Duration;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/xpending">XPENDING</a> command. Static import the
 * methods from {@link XPendingArgs.Builder} and call the methods: {@code block(…)} .
 * <p>
 * {@link XPendingArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author dengliming
 * @since 6.1
 */
public class XPendingArgs<K> implements CompositeArgument {

    private K group;

    private K consumer;

    private Range<String> range;

    private Limit limit;

    private Long idle;

    /**
     * Builder entry points for {@link XPendingArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static <K> XPendingArgs<K> xpending(Consumer<K> consumer, Range<String> range, Limit limit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> XPendingArgs<K> xpending(K group, Range<String> range, Limit limit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public XPendingArgs<K> range(Range<String> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XPendingArgs<K> consumer(Consumer<K> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XPendingArgs<K> group(K group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XPendingArgs<K> limit(Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XPendingArgs<K> idle(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XPendingArgs<K> idle(long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
