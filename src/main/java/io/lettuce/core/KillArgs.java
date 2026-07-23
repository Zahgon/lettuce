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
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandType;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/client-kill">CLIENT KILL</a> command. Static import
 * the methods from {@link Builder} and chain the method calls: {@code id(1).skipme()}.
 * <p>
 * {@link KillArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @author dengliming
 * @since 3.0
 */
public class KillArgs implements CompositeArgument {

    private enum Type {

        NORMAL, MASTER, SLAVE, PUBSUB
    }

    private Boolean skipme;

    private String addr;

    private String laddr;

    private Long id;

    private Type type;

    private String username;

    private Long maxAge;

    /**
     * Builder entry points for {@link KillArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static KillArgs skipme() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KillArgs addr(String addr) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KillArgs laddr(String laddr) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KillArgs id(long id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KillArgs typePubsub() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KillArgs typeNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KillArgs typeMaster() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KillArgs typeSlave() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KillArgs user(String username) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KillArgs maxAge(Long maxAge) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public KillArgs skipme() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KillArgs skipme(boolean state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KillArgs addr(String addr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KillArgs laddr(String laddr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KillArgs id(long id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KillArgs type(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KillArgs maxAge(Long maxAge) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KillArgs user(String username) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
