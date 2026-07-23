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

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.CommandType;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/migrate">MIGRATE</a> command. Static import the
 * methods from {@link Builder} and chain the method calls: {@code copy().auth("foobar")}.
 * <p>
 * {@link MigrateArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @author dengliming
 */
public class MigrateArgs<K> implements CompositeArgument {

    private boolean copy = false;

    private boolean replace = false;

    List<K> keys = new ArrayList<>();

    private char[] password;

    private char[] username;

    /**
     * Builder entry points for {@link MigrateArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static <K> MigrateArgs<K> copy() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> MigrateArgs<K> replace() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> MigrateArgs<K> key(K key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SafeVarargs
        public static <K> MigrateArgs<K> keys(K... keys) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> MigrateArgs<K> keys(Iterable<K> keys) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> MigrateArgs<K> auth(CharSequence password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> MigrateArgs<K> auth2(CharSequence username, CharSequence password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> MigrateArgs<K> auth(char[] password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public MigrateArgs<K> copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrateArgs<K> replace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrateArgs<K> key(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final MigrateArgs<K> keys(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrateArgs<K> keys(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrateArgs<K> auth(CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrateArgs<K> auth2(CharSequence username, CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MigrateArgs<K> auth(char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
