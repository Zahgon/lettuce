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

import java.util.Optional;
import java.util.function.Function;
import io.lettuce.core.internal.LettuceAssert;

/**
 * A key-value container extension to {@link Value}. A {@link KeyValue} requires always a non-null key on construction.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Will Glozer
 * @author Mark Paluch
 */
@SuppressWarnings("serial")
public class KeyValue<K, V> extends Value<V> {

    private final K key;

    /**
     * Serializable constructor.
     */
    protected KeyValue() {
        super(null);
        this.key = null;
    }

    private KeyValue(K key, V value) {
        super(value);
        LettuceAssert.notNull(key, "Key must not be null");
        this.key = key;
    }

    public static <K, T extends V, V> KeyValue<K, V> from(K key, Optional<T> optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, T extends V, V> KeyValue<K, V> fromNullable(K key, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> KeyValue<K, V> empty(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, T extends V, V> KeyValue<K, V> just(K key, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <R> KeyValue<K, R> map(Function<? super V, ? extends R> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
