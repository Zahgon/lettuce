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
 * Argument list builder for the Redis <a href="https://redis.io/commands/xautoclaim">XAUTOCLAIM</a> command. Static import the
 * methods from {@link XAutoClaimArgs.Builder} and call the methods: {@code xautoclaim(…)} .
 * <p>
 * {@link XAutoClaimArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author dengliming
 * @since 6.1
 */
public class XAutoClaimArgs<K> implements CompositeArgument {

    private Consumer<K> consumer;

    private long minIdleTime;

    private String startId;

    private Long count;

    private boolean justid;

    /**
     * Builder entry points for {@link XAutoClaimArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static <K> XAutoClaimArgs<K> justid(Consumer<K> consumer, long minIdleTime, String startId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> XAutoClaimArgs<K> justid(Consumer<K> consumer, Duration minIdleTime, String startId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> XAutoClaimArgs<K> xautoclaim(Consumer<K> consumer, long minIdleTime, String startId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> XAutoClaimArgs<K> xautoclaim(Consumer<K> consumer, Duration minIdleTime, String startId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public XAutoClaimArgs<K> consumer(Consumer<K> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAutoClaimArgs<K> count(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAutoClaimArgs<K> justid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAutoClaimArgs<K> minIdleTime(long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAutoClaimArgs<K> minIdleTime(Duration minIdleTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAutoClaimArgs<K> startId(String startId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJustid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
