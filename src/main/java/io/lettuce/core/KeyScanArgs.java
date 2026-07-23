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
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import io.lettuce.core.protocol.CommandArgs;

/**
 * Argument list builder for the Redis {@code SCAN} command. Static import the methods from
 *
 * {@link KeyScanArgs.Builder} and chain the method calls: {@code type("string").limit(2)}.
 * <p>
 * {@link KeyScanArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mykola Makhin
 * @since 6.1
 */
public class KeyScanArgs extends ScanArgs {

    private String type;

    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static KeyScanArgs limit(long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KeyScanArgs matches(String matches) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static KeyScanArgs type(String type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public KeyScanArgs type(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public KeyScanArgs match(String match) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public KeyScanArgs match(String match, Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public KeyScanArgs limit(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
