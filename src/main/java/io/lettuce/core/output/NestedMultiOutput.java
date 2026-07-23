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
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.codec.StringCodec;
import io.lettuce.core.internal.LettuceFactories;

/**
 * {@link List} of flat arrays, possibly deeply nested. Decodes simple strings through {@link StringCodec#UTF8}.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Will Glozer
 * @author Mark Paluch
 * @author Julien Ruaux
 */
public class NestedMultiOutput<K, V> extends CommandOutput<K, V, List<Object>> {

    private final Deque<List<Object>> stack;

    private int depth;

    private boolean initialized;

    public NestedMultiOutput(RedisCodec<K, V> codec) {
        super(codec, Collections.emptyList());
        stack = LettuceFactories.newSpScQueue();
        depth = 0;
    }

    @Override
    public void set(long integer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSingle(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void complete(int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multi(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
