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
package io.lettuce.core.protocol;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.codec.StringCodec;
import io.lettuce.core.codec.ToByteBufEncoder;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceStrings;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.UnpooledByteBufAllocator;

/**
 * Redis command arguments. {@link CommandArgs} is a container for multiple singular arguments. Key and Value arguments are
 * encoded using the {@link RedisCodec} to their byte representation. {@link CommandArgs} provides a fluent style of adding
 * multiple arguments. A {@link CommandArgs} instance can be reused across multiple commands and invocations.
 *
 * <h3>Example</h3>
 *
 * <pre class="code">
 * new CommandArgs&lt;&gt;(codec).addKey(key).addValue(value).add(CommandKeyword.FORCE);
 * </pre>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Will Glozer
 * @author Mark Paluch
 * @author shikharid
 */
public class CommandArgs<K, V> {

    static final byte[] CRLF = "\r\n".getBytes(StandardCharsets.UTF_8);

    protected final RedisCodec<K, V> codec;

    final List<SingularArgument> singularArguments = new ArrayList<>(10);

    /**
     * @param codec Codec used to encode/decode keys and values, must not be {@code null}.
     */
    public CommandArgs(RedisCodec<K, V> codec) {
        LettuceAssert.notNull(codec, "RedisCodec must not be null");
        this.codec = codec;
    }

    public int count() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> addKey(K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> addKeys(Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final CommandArgs<K, V> addKeys(K... keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> addValue(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> addValues(Iterable<V> values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public final CommandArgs<K, V> addValues(V... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(Map<K, V> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(char[] cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(double n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(byte[] value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(CommandKeyword keyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(CommandType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(ProtocolKeyword keyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> add(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CommandArgs<K, V> addAll(CommandArgs<?, ?> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String toCommandString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the first integer argument.
     *
     * @return the first integer argument or {@code null}.
     */
    @Deprecated
    public Long getFirstInteger() {
        return CommandArgsAccessor.getFirstInteger(this);
    }

    /**
     * Returns the first string argument.
     *
     * @return the first string argument or {@code null}.
     */
    @Deprecated
    public String getFirstString() {
        return CommandArgsAccessor.getFirstString(this);
    }

    public ByteBuffer getFirstEncodedKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void encode(ByteBuf buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Single argument wrapper that can be encoded.
     */
    static abstract class SingularArgument {

        /**
         * Encode the argument and write it to the {@code buffer}.
         *
         * @param buffer
         */
        abstract void encode(ByteBuf buffer);
    }

    static class BytesArgument extends SingularArgument {

        final byte[] val;

        private BytesArgument(byte[] val) {
            this.val = val;
        }

        static BytesArgument of(byte[] val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void encode(ByteBuf buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static void writeBytes(ByteBuf buffer, byte[] value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ProtocolKeywordArgument extends BytesArgument {

        private final ProtocolKeyword protocolKeyword;

        private ProtocolKeywordArgument(ProtocolKeyword protocolKeyword) {
            super(protocolKeyword.getBytes());
            this.protocolKeyword = protocolKeyword;
        }

        static BytesArgument of(ProtocolKeyword protocolKeyword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class CommandTypeCache {

        static final ProtocolKeywordArgument[] cache;

        static {
            CommandType[] values = CommandType.values();
            cache = new ProtocolKeywordArgument[values.length];
            for (int i = 0; i < cache.length; i++) {
                cache[i] = new ProtocolKeywordArgument(values[i]);
            }
        }
    }

    static class CommandKeywordCache {

        static final ProtocolKeywordArgument[] cache;

        static {
            CommandKeyword[] values = CommandKeyword.values();
            cache = new ProtocolKeywordArgument[values.length];
            for (int i = 0; i < cache.length; i++) {
                cache[i] = new ProtocolKeywordArgument(values[i]);
            }
        }
    }

    static class ByteBufferArgument {

        static void writeByteBuffer(ByteBuf target, ByteBuffer value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static void writeByteBuf(ByteBuf target, ByteBuf value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class IntegerArgument extends SingularArgument {

        final long val;

        private IntegerArgument(long val) {
            this.val = val;
        }

        static IntegerArgument of(long val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void encode(ByteBuf target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static void writeInteger(ByteBuf target, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class IntegerCache {

        static final IntegerArgument[] cache;

        static final IntegerArgument[] negativeCache;

        static {
            int high = Integer.getInteger("io.lettuce.core.CommandArgs.IntegerCache", 128);
            cache = new IntegerArgument[high];
            negativeCache = new IntegerArgument[high];
            for (int i = 0; i < high; i++) {
                cache[i] = new IntegerArgument(i);
                negativeCache[i] = new IntegerArgument(-i);
            }
        }
    }

    static class DoubleArgument extends SingularArgument {

        final double val;

        private DoubleArgument(double val) {
            this.val = val;
        }

        static DoubleArgument of(double val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void encode(ByteBuf target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class StringArgument extends SingularArgument {

        final String val;

        private StringArgument(String val) {
            this.val = val;
        }

        static StringArgument of(String val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void encode(ByteBuf target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static void writeString(ByteBuf target, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class CharArrayArgument extends SingularArgument {

        final char[] val;

        private CharArrayArgument(char[] val) {
            this.val = val;
        }

        static CharArrayArgument of(char[] val) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void encode(ByteBuf target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static void writeString(ByteBuf target, char[] value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class KeyArgument<K, V> extends SingularArgument {

        final K key;

        final RedisCodec<K, V> codec;

        private KeyArgument(K key, RedisCodec<K, V> codec) {
            this.key = key;
            this.codec = codec;
        }

        static <K, V> KeyArgument<K, V> of(K key, RedisCodec<K, V> codec) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        void encode(ByteBuf target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class ValueArgument<K, V> extends SingularArgument {

        final V val;

        final RedisCodec<K, V> codec;

        private ValueArgument(V val, RedisCodec<K, V> codec) {
            this.val = val;
            this.codec = codec;
        }

        static <K, V> ValueArgument<K, V> of(V val, RedisCodec<K, V> codec) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        void encode(ByteBuf target) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static <T> void encode(ByteBuf target, ToByteBufEncoder<T, T> encoder, T item, EncodeFunction<T> encodeFunction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface EncodeFunction<T> {

        void encode(ToByteBufEncoder<T, T> encoder, T item, ByteBuf target);
    }
}
