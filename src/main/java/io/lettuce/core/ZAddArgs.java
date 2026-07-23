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
import io.lettuce.core.protocol.CommandArgs;

/**
 * Argument list builder for the improved Redis <a href="https://redis.io/commands/zadd">ZADD</a> command starting from Redis
 * 3.0.2. Static import the methods from {@link Builder} and call the methods: {@code xx()} or {@code nx()} .
 * <p>
 * {@link ZAddArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @author dengliming
 */
public class ZAddArgs implements CompositeArgument {

    private boolean nx = false;

    private boolean xx = false;

    private boolean ch = false;

    private boolean lt = false;

    private boolean gt = false;

    /**
     * Builder entry points for {@link ScanArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static ZAddArgs nx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ZAddArgs xx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ZAddArgs ch() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ZAddArgs gt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ZAddArgs lt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ZAddArgs nx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZAddArgs xx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZAddArgs ch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZAddArgs gt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZAddArgs lt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
