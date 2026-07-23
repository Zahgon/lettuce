/*
 * Copyright 2022-Present, Redis Ltd. and Contributors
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

import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/shutdown">SHUTDOWN</a> command. Static import the
 * methods from {@link Builder} and call the methods: {@code now(…)} .
 * <p>
 * {@link ShutdownArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author dengliming
 * @since 6.2
 */
public class ShutdownArgs implements CompositeArgument {

    private boolean save;

    private boolean now;

    private boolean force;

    private boolean abort;

    /**
     * Builder entry points for {@link ShutdownArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static ShutdownArgs save(boolean save) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ShutdownArgs now() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ShutdownArgs force() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ShutdownArgs abort() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ShutdownArgs save(boolean save) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ShutdownArgs now() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ShutdownArgs force() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ShutdownArgs abort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
