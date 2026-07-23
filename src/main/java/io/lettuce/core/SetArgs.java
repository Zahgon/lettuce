/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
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

import static io.lettuce.core.protocol.CommandKeyword.*;
import java.time.Duration;
import java.time.Instant;
import java.util.Date;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/set">SET</a> command starting from Redis 2.6.12.
 * Static import the methods from {@link Builder} and chain the method calls: {@code ex(10).nx()}.
 * <p>
 * {@link SetArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Will Glozer
 * @author Vincent Rischmann
 * @author Mark Paluch
 */
public class SetArgs implements CompositeArgument {

    private Long ex;

    private Long exAt;

    private Long px;

    private Long pxAt;

    private boolean nx = false;

    private boolean xx = false;

    private boolean keepttl = false;

    @Experimental
    private CompareCondition<?> compareCondition;

    /**
     * Builder entry points for {@link SetArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static SetArgs ex(long timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs ex(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs exAt(long timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs exAt(Date timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs exAt(Instant timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs px(long timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs px(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs pxAt(long timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs pxAt(Date timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs pxAt(Instant timestamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs nx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs xx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SetArgs keepttl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Experimental
        public static SetArgs compareCondition(CompareCondition condition) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SetArgs ex(long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs ex(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs exAt(long timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs exAt(Date timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs exAt(Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs px(long timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs px(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs pxAt(long timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs pxAt(Date timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs pxAt(Instant timestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs nx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs keepttl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SetArgs xx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Experimental
    public <V> SetArgs compareCondition(CompareCondition<V> compareCondition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
