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

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/xadd">XTRIM</a> command. Static import the methods
 * from {@link Builder} and call the methods: {@code maxlen(…)} .
 * <p>
 * {@link XTrimArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author dengliming
 * @since 6.1
 */
public class XTrimArgs implements CompositeArgument {

    private Long maxlen;

    private boolean approximateTrimming;

    private boolean exactTrimming;

    private String minId;

    private Long limit;

    private StreamDeletionPolicy trimmingMode;

    /**
     * Builder entry points for {@link XTrimArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static XTrimArgs maxlen(long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XTrimArgs minId(String minid) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public XTrimArgs maxlen(long maxlen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XTrimArgs minId(String minid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XTrimArgs limit(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XTrimArgs approximateTrimming() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XTrimArgs approximateTrimming(boolean approximateTrimming) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XTrimArgs exactTrimming() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XTrimArgs exactTrimming(boolean exactTrimming) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XTrimArgs trimmingMode(StreamDeletionPolicy trimmingMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
