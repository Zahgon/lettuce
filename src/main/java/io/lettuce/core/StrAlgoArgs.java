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

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/stralgo">STRALGO</a> command. Static import the
 * methods from {@link StrAlgoArgs.Builder} and call the methods: {@code keys(…)} .
 * <p>
 * {@link StrAlgoArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author dengliming
 * @deprecated As of 6.6 in favor of {@link LcsArgs}
 * @see <a href="https://redis.io/commands/lcs">LCS command refference</a>
 * @since 6.0
 */
@Deprecated
public class StrAlgoArgs implements CompositeArgument {

    private boolean justLen;

    private int minMatchLen;

    private boolean withMatchLen;

    private boolean withIdx;

    private By by = By.STRINGS;

    private String[] keys;

    private Charset charset = StandardCharsets.UTF_8;

    /**
     * Builder entry points for {@link StrAlgoArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static StrAlgoArgs keys(String... keys) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static StrAlgoArgs strings(String... strings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static StrAlgoArgs strings(Charset charset, String... strings) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public StrAlgoArgs minMatchLen(int minMatchLen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StrAlgoArgs justLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StrAlgoArgs withMatchLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StrAlgoArgs withIdx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StrAlgoArgs by(By by, String... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWithIdx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StrAlgoArgs charset(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum By {

        STRINGS, KEYS
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
