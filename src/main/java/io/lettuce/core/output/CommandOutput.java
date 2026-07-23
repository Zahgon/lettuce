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
package io.lettuce.core.output;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Base class for Redis command outputs.
 *
 * <p>
 * Provides common decode methods and parsing functionality for output handling. Template methods that accept response values
 * throw {@link UnsupportedOperationException} unless overridden by the concrete implementation.
 * <p>
 * Command outputs may accumulate their state until a command is finished or emit partial results during the decode process.
 * Output implementations that wish to emit partial results can implement {@link StreamingOutput} push individual output
 * elements to a {@link StreamingOutput.Subscriber}.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @param <T> Output type.
 * @author Will Glozer
 * @author Mark Paluch
 */
public abstract class CommandOutput<K, V, T> {

    protected final RedisCodec<K, V> codec;

    protected T output;

    protected String error;

    /**
     * Initialize a new instance that encodes and decodes keys and values using the supplied codec.
     *
     * @param codec Codec used to encode/decode keys and values, must not be {@code null}.
     * @param output Initial value of output.
     */
    public CommandOutput(RedisCodec<K, V> codec, T output) {
        LettuceAssert.notNull(codec, "RedisCodec must not be null");
        this.codec = codec;
        this.output = output;
    }

    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSingle(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBigNumber(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(long integer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setError(ByteBuffer error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setError(String error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void complete(int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String decodeString(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void multi(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void multiArray(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void multiPush(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void multiMap(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void multiSet(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
