/*
 * Copyright 2020-Present, Redis Ltd. and Contributors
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

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/zunion">ZUNION</a>,
 * <a href="https://redis.io/commands/zunionstore">ZUNIONSTORE</a>, <a href="https://redis.io/commands/zinter">ZINTER</a> and
 * <a href="https://redis.io/commands/zinterstore">ZINTERSTORE</a> commands. Static import the methods from {@link Builder} and
 * chain the method calls: {@code weights(1, 2).max()}.
 *
 * @author Will Glozer
 * @author Xy Ma
 * @author Mark Paluch
 * @author Mikhael Sokolov
 * @since 6.1
 */
public class ZAggregateArgs implements CompositeArgument {

    private enum Aggregate {

        SUM, MIN, MAX, COUNT
    }

    private List<Double> weights;

    private Aggregate aggregate;

    /**
     * Builder entry points for {@link ScanArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        Builder() {
        }

        public static ZAggregateArgs weights(double... weights) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ZAggregateArgs sum() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ZAggregateArgs min() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ZAggregateArgs max() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static ZAggregateArgs count() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ZAggregateArgs weights(double... weights) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZAggregateArgs sum() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZAggregateArgs min() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZAggregateArgs max() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ZAggregateArgs count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
