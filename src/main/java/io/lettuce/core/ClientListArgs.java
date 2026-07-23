/*
 * Copyright 2023-Present, Redis Ltd. and Contributors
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
import java.util.ArrayList;
import java.util.List;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandType;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/client-list">CLIENT LIST</a> command.
 * <p>
 * {@link ClientListArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mikhael Sokolov
 * @since 6.3
 */
public class ClientListArgs implements CompositeArgument {

    private enum Type {

        NORMAL, MASTER, REPLICA, PUBSUB
    }

    private List<Long> ids;

    private Type type;

    /**
     * Builder entry points for {@link ClientListArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static ClientListArgs ids(long... id) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ClientListArgs typePubsub() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ClientListArgs typeNormal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ClientListArgs typeMaster() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ClientListArgs typeReplica() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ClientListArgs ids(long... ids) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClientListArgs type(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
