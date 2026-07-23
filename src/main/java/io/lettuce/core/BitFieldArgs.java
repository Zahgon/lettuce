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

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ProtocolKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/bitfield">BITFIELD</a> command.
 * <p>
 * {@link BitFieldArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @author Ian Pojman
 * @since 4.2
 */
public class BitFieldArgs implements CompositeArgument {

    private List<SubCommand> commands;

    /**
     * Creates a new {@link BitFieldArgs} instance.
     */
    public BitFieldArgs() {
        this(new ArrayList<>());
    }

    private BitFieldArgs(List<SubCommand> commands) {
        LettuceAssert.notNull(commands, "Commands must not be null");
        this.commands = commands;
    }

    /**
     * Builder entry points for {@link BitFieldArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static BitFieldArgs get(BitFieldType bitFieldType, int offset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static BitFieldArgs get(BitFieldType bitFieldType, Offset offset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static BitFieldArgs set(BitFieldType bitFieldType, int offset, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static BitFieldArgs set(BitFieldType bitFieldType, Offset offset, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static BitFieldArgs incrBy(BitFieldType bitFieldType, int offset, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static BitFieldArgs incrBy(BitFieldType bitFieldType, Offset offset, long value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static BitFieldArgs overflow(OverflowType overflowType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static BitFieldType signed(int bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BitFieldType unsigned(int bits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Offset offset(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Offset typeWidthBasedOffset(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a new {@link SubCommand} to the {@code BITFIELD} execution.
     *
     * @param subCommand must not be {@code null}.
     */
    private BitFieldArgs addSubCommand(SubCommand subCommand) {
        LettuceAssert.notNull(subCommand, "SubCommand must not be null");
        commands.add(subCommand);
        return this;
    }

    public BitFieldArgs get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs get(BitFieldType bitFieldType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs get(BitFieldType bitFieldType, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs get(BitFieldType bitFieldType, Offset offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs get(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs set(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs set(BitFieldType bitFieldType, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs set(int offset, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs set(BitFieldType bitFieldType, int offset, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs set(BitFieldType bitFieldType, Offset offset, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs incrBy(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs incrBy(BitFieldType bitFieldType, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs incrBy(int offset, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs incrBy(BitFieldType bitFieldType, int offset, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs incrBy(BitFieldType bitFieldType, Offset offset, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitFieldArgs overflow(OverflowType overflowType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BitFieldType previousFieldType() {
        List<SubCommand> list = new ArrayList<>(commands);
        Collections.reverse(list);
        for (SubCommand command : list) {
            if (command instanceof Get) {
                return ((Get) command).bitFieldType;
            }
            if (command instanceof Set) {
                return ((Set) command).bitFieldType;
            }
            if (command instanceof IncrBy) {
                return ((IncrBy) command).bitFieldType;
            }
        }
        throw new IllegalStateException("No previous field type found");
    }

    /**
     * Representation for the {@code SET} subcommand for {@code BITFIELD}.
     */
    private static class Set extends SubCommand {

        private final BitFieldType bitFieldType;

        private final boolean bitOffset;

        private final int offset;

        private final long value;

        private Set(BitFieldType bitFieldType, boolean bitOffset, int offset, long value) {
            LettuceAssert.notNull(bitFieldType, "BitFieldType must not be null");
            this.bitFieldType = bitFieldType;
            this.bitOffset = bitOffset;
            this.offset = offset;
            this.value = value;
        }

        @Override
        <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Representation for the {@code GET} subcommand for {@code BITFIELD}.
     */
    private static class Get extends SubCommand {

        private final BitFieldType bitFieldType;

        private final boolean bitOffset;

        private final int offset;

        private Get(BitFieldType bitFieldType, boolean bitOffset, int offset) {
            LettuceAssert.notNull(bitFieldType, "BitFieldType must not be null");
            this.bitFieldType = bitFieldType;
            this.bitOffset = bitOffset;
            this.offset = offset;
        }

        @Override
        <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Representation for the {@code INCRBY} subcommand for {@code BITFIELD}.
     */
    private static class IncrBy extends SubCommand {

        private final BitFieldType bitFieldType;

        private final boolean bitOffset;

        private final int offset;

        private final long value;

        private IncrBy(BitFieldType bitFieldType, boolean offsetWidthMultiplier, int offset, long value) {
            LettuceAssert.notNull(bitFieldType, "BitFieldType must not be null");
            this.bitFieldType = bitFieldType;
            this.bitOffset = offsetWidthMultiplier;
            this.offset = offset;
            this.value = value;
        }

        @Override
        <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Representation for the {@code INCRBY} subcommand for {@code BITFIELD}.
     */
    private static class Overflow extends SubCommand {

        private final OverflowType overflowType;

        private Overflow(OverflowType overflowType) {
            LettuceAssert.notNull(overflowType, "OverflowType must not be null");
            this.overflowType = overflowType;
        }

        @Override
        <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Base class for bitfield subcommands.
     */
    private abstract static class SubCommand {

        abstract <K, V> void build(CommandArgs<K, V> args);
    }

    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Represents the overflow types for the {@code OVERFLOW} subcommand argument.
     */
    public enum OverflowType implements ProtocolKeyword {

        WRAP, SAT, FAIL;

        public final byte[] bytes;

        OverflowType() {
            bytes = name().getBytes(StandardCharsets.US_ASCII);
        }

        @Override
        public byte[] getBytes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a bit field type with details about signed/unsigned and the number of bits.
     */
    public static class BitFieldType {

        private final boolean signed;

        private final int bits;

        private BitFieldType(boolean signed, int bits) {
            LettuceAssert.isTrue(bits > 0, "Bits must be greater 0");
            if (signed) {
                LettuceAssert.isTrue(bits < 65, "Signed integers support only up to 64 bits");
            } else {
                LettuceAssert.isTrue(bits < 64, "Unsigned integers support only up to 63 bits");
            }
            this.signed = signed;
            this.bits = bits;
        }

        public boolean isSigned() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getBits() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private String asString() {
            return (signed ? "i" : "u") + bits;
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents a bit field offset. Offset supports up to {@code 2^32-1} using {@link Integer#toUnsignedString(int)}. See also
     * <a href="https://redis.io/commands/bitfield#bits-and-positional-offsets">Bits and positional offsets</a>
     *
     * @since 4.3
     */
    public static class Offset {

        private final boolean multiplyByTypeWidth;

        private final int offset;

        private Offset(boolean multiplyByTypeWidth, int offset) {
            this.multiplyByTypeWidth = multiplyByTypeWidth;
            this.offset = offset;
        }

        public boolean isMultiplyByTypeWidth() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getOffset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
