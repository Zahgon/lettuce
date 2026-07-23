/*
 * Copyright 2018-Present, Redis Ltd. and Contributors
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
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/restore">RESTORE</a> command. Static import the
 * methods from {@link RestoreArgs.Builder} and call the methods: {@code ttl(…)} .
 * <p>
 * {@link RestoreArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @author dengliming
 * @since 5.1
 */
public class RestoreArgs implements CompositeArgument {

    long ttl;

    private boolean replace;

    private boolean absttl;

    private Long frequency;

    private Long idleTime;

    /**
     * Builder entry points for {@link XAddArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static RestoreArgs ttl(long milliseconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static RestoreArgs ttl(Duration ttl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public RestoreArgs ttl(long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RestoreArgs ttl(Duration ttl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RestoreArgs replace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RestoreArgs replace(boolean replace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RestoreArgs absttl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RestoreArgs absttl(boolean absttl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RestoreArgs idleTime(long idleTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RestoreArgs frequency(long frequency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
