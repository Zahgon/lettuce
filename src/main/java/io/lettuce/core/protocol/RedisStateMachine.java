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

import static io.lettuce.core.protocol.RedisStateMachine.State.Type.*;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.function.Consumer;
import io.lettuce.core.internal.LettuceStrings;
import io.lettuce.core.output.CommandOutput;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * State machine that decodes redis server responses encoded according to the <a href="https://redis.io/topics/protocol">Unified
 * Request Protocol (RESP)</a>. Supports RESP2 and RESP3. Initialized with protocol discovery.
 *
 * @author Will Glozer
 * @author Mark Paluch
 * @author Helly Guo
 * @author shikharid
 * @author Tihomir Mateev
 */
public class RedisStateMachine {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(RedisStateMachine.class);

    private static final ByteBuffer QUEUED = StandardCharsets.US_ASCII.encode("QUEUED");

    private static final int TERMINATOR_LENGTH = 2;

    private static final int NOT_FOUND = -1;

    private final static State.Type[] TYPE_BY_BYTE_MARKER = new State.Type[Byte.MAX_VALUE + 1];

    static {
        for (State.Type type : values()) {
            if (type == BYTES || type == VERBATIM_STRING) {
                continue;
            }
            if (TYPE_BY_BYTE_MARKER[type.marker] != null) {
                throw new IllegalStateException("Cannot overwrite message marker assignment for '" + new String(new byte[] { type.marker }) + "' with " + type);
            }
            TYPE_BY_BYTE_MARKER[type.marker] = type;
        }
    }

    static class State {

        /**
         * Callback interface to handle a {@link State}.
         */
        @FunctionalInterface
        interface StateHandler {

            Result handle(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler);
        }

        enum Type implements StateHandler {

            /**
             * First byte: {@code +}.
             */
            SINGLE('+', RedisStateMachine::handleSingle),
            /**
             * First byte: {@code -}.
             */
            ERROR('-', RedisStateMachine::handleError),
            /**
             * First byte: {@code :}.
             */
            INTEGER(':', RedisStateMachine::handleInteger),
            /**
             * First byte: {@code ,}.
             *
             * @since 6.0/RESP3
             */
            FLOAT(',', RedisStateMachine::handleFloat),
            /**
             * First byte: {@code #}.
             *
             * @since 6.0/RESP3
             */
            BOOLEAN('#', RedisStateMachine::handleBoolean),
            /**
             * First byte: {@code !}.
             *
             * @since 6.0/RESP3
             */
            BULK_ERROR('!', RedisStateMachine::handleBulkError),
            /**
             * First byte: {@code =}.
             *
             * @since 6.0/RESP3
             */
            VERBATIM('=', RedisStateMachine::handleBulkAndVerbatim),
            VERBATIM_STRING('=', RedisStateMachine::handleVerbatim),
            /**
             * First byte: {@code (}.
             *
             * @since 6.0/RESP3
             */
            BIG_NUMBER('(', RedisStateMachine::handleBigNumber),
            /**
             * First byte: {@code %}.
             *
             * @see #HELLO_V3
             * @since 6.0/RESP3
             */
            MAP('%', RedisStateMachine::handleMap),
            /**
             * First byte: {@code ~}.
             *
             * @see #MULTI
             * @since 6.0/RESP3
             */
            SET('~', RedisStateMachine::handleSet),
            /**
             * First byte: {@code |}.
             *
             * @since 6.0/RESP3
             */
            ATTRIBUTE('|', RedisStateMachine::handleAttribute),
            /**
             * First byte: {@code >}.
             *
             * @see #MULTI
             * @since 6.0/RESP3
             */
            PUSH('>', RedisStateMachine::handlePushAndMulti),
            /**
             * First byte: {@code @}.
             *
             * @see #MAP
             * @since 6.0/RESP3
             */
            HELLO_V3('@', RedisStateMachine::handleHelloV3),
            /**
             * First byte: {@code _}.
             *
             * @since 6.0/RESP3
             */
            NULL('_', RedisStateMachine::handleNull),
            /**
             * First byte: {@code $}.
             */
            BULK('$', RedisStateMachine::handleBulkAndVerbatim),
            /**
             * First byte: {@code *}.
             *
             * @see #SET
             * @see #MAP
             */
            MULTI('*', RedisStateMachine::handlePushAndMulti),
            BYTES('*', RedisStateMachine::handleBytes);

            final byte marker;

            private final StateHandler behavior;

            Type(char marker, StateHandler behavior) {
                this.marker = (byte) marker;
                this.behavior = behavior;
            }

            @Override
            public Result handle(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        enum Result {

            NORMAL_END, BREAK_LOOP, CONTINUE_LOOP
        }

        Type type = null;

        int count = NOT_FOUND;

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void reset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Pre-allocates a State array of given len
         *
         * @param len len of the states array to be created
         * @return array of State's of len size
         */
        private static State[] createStates(int len) {
            final State[] stack = new State[len];
            for (int i = 0; i < len; ++i) {
                stack[i] = new State();
            }
            return stack;
        }
    }

    private final State[] stack = State.createStates(32);

    private final boolean debugEnabled = logger.isDebugEnabled();

    private final Resp2LongProcessor longProcessor = new Resp2LongProcessor();

    private ProtocolVersion protocolVersion = null;

    private int stackElements;

    /**
     * Initialize a new instance.
     *
     * @deprecated since 6.3, {@link ByteBufAllocator no longer required}.
     */
    @Deprecated
    public RedisStateMachine(ByteBufAllocator alloc) {
        this();
    }

    /**
     * Initialize a new instance.
     */
    public RedisStateMachine() {
    }

    public boolean isDiscoverProtocol() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProtocolVersion getProtocolVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProtocolVersion(ProtocolVersion protocolVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean decode(ByteBuf buffer, CommandOutput<?, ?, ?> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean decode(ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean doDecode(ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        boolean resp3Indicator = false;
        State.Result result;
        while (!isEmpty(stack)) {
            State state = peek(stack);
            if (state.type == null) {
                if (!buffer.isReadable()) {
                    break;
                }
                state.type = readReplyType(buffer);
                if (state.type == HELLO_V3 || state.type == MAP) {
                    resp3Indicator = true;
                }
                buffer.markReaderIndex();
            }
            result = state.type.handle(this, state, buffer, output, errorHandler);
            if (State.Result.BREAK_LOOP.equals(result)) {
                break;
            } else if (State.Result.CONTINUE_LOOP.equals(result)) {
                continue;
            }
            buffer.markReaderIndex();
            remove(stack);
            output.complete(size(stack));
        }
        return resp3Indicator;
    }

    static State.Result handleSingle(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleBigNumber(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleError(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleNull(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleInteger(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleBoolean(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleFloat(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleBulkAndVerbatim(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleBulkError(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleHelloV3(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handlePushAndMulti(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleMap(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleSet(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static int readAndMarkReadIdx(RedisStateMachine rsm, State state, ByteBuf buffer, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result returnDependStateCount(RedisStateMachine rsm, State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleVerbatim(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static State.Result handleBytes(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static State.Result handleAttribute(RedisStateMachine rsm, State state, ByteBuf buffer, CommandOutput<?, ?, ?> output, Consumer<Throwable> errorHandler) {
        throw new RedisProtocolException("Not implemented");
    }

    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int findLineEnd(ByteBuf buffer) {
        int index = buffer.forEachByte(ByteProcessor.FIND_LF);
        return (index > 0 && buffer.getByte(index - 1) == '\r') ? index - 1 : NOT_FOUND;
    }

    private State.Type readReplyType(ByteBuf buffer) {
        byte b = buffer.readByte();
        State.Type type = TYPE_BY_BYTE_MARKER[b];
        if (type == null) {
            throw new RedisProtocolException("Invalid first byte: " + b + " (" + new String(new byte[] { b }) + ")" + " at buffer index " + buffer.readerIndex() + " decoding using " + getProtocolVersion());
        }
        return type;
    }

    private long readLong(ByteBuf buffer, int start, int end) {
        return longProcessor.getValue(buffer, start, end);
    }

    private double readFloat(ByteBuf buffer, int start, int end) {
        int valueLength = end - start;
        String value = buffer.toString(start, valueLength, StandardCharsets.US_ASCII);
        buffer.skipBytes(valueLength + TERMINATOR_LENGTH);
        return LettuceStrings.toDouble(value);
    }

    private boolean readBoolean(ByteBuf buffer) {
        byte b = buffer.readByte();
        buffer.skipBytes(TERMINATOR_LENGTH);
        switch(b) {
            case 't':
                return true;
            case 'f':
                return false;
        }
        throw new RedisProtocolException("Unexpected BOOLEAN value: " + b);
    }

    private ByteBuffer readLine(ByteBuf buffer) {
        ByteBuffer bytes = null;
        int end = findLineEnd(buffer);
        if (end > NOT_FOUND) {
            bytes = readBytes0(buffer, end - buffer.readerIndex());
            buffer.skipBytes(TERMINATOR_LENGTH);
            buffer.markReaderIndex();
        }
        return bytes;
    }

    private ByteBuffer readBytes(ByteBuf buffer, int count) {
        if (buffer.readableBytes() >= count) {
            ByteBuffer byteBuffer = readBytes0(buffer, count - TERMINATOR_LENGTH);
            buffer.skipBytes(TERMINATOR_LENGTH);
            buffer.markReaderIndex();
            return byteBuffer;
        }
        return null;
    }

    private ByteBuffer readBytes0(ByteBuf buffer, int count) {
        ByteBuffer byteBuffer = buffer.internalNioBuffer(buffer.readerIndex(), count);
        // advance reader index
        buffer.readerIndex(buffer.readerIndex() + count);
        return byteBuffer;
    }

    /**
     * Remove the head element from the stack.
     *
     * @param stack
     */
    private void remove(State[] stack) {
        stack[--stackElements].reset();
    }

    /**
     * Add the element to the stack to be the new head element.
     *
     * @param stack
     */
    private void addHead(State[] stack) {
        ++stackElements;
    }

    /**
     * Returns the head element without removing it.
     *
     * @param stack
     * @return
     */
    private State peek(State[] stack) {
        return stack[stackElements - 1];
    }

    /**
     * @param stack
     * @return number of stack elements.
     */
    private int size(State[] stack) {
        return stackElements;
    }

    /**
     * @param stack
     * @return true if the stack is empty.
     */
    private boolean isEmpty(State[] stack) {
        return stackElements == 0;
    }

    protected void safeSet(CommandOutput<?, ?, ?> output, boolean value, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeSet(CommandOutput<?, ?, ?> output, long number, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeSet(CommandOutput<?, ?, ?> output, double number, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeSet(CommandOutput<?, ?, ?> output, ByteBuffer bytes, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeSetSingle(CommandOutput<?, ?, ?> output, ByteBuffer bytes, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeSetBigNumber(CommandOutput<?, ?, ?> output, ByteBuffer bytes, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeMultiArray(CommandOutput<?, ?, ?> output, int count, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeMultiPush(CommandOutput<?, ?, ?> output, int count, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeMultiSet(CommandOutput<?, ?, ?> output, int count, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeMultiMap(CommandOutput<?, ?, ?> output, int count, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void safeSetError(CommandOutput<?, ?, ?> output, ByteBuffer bytes, Consumer<Throwable> errorHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unused")
    static class Resp2LongProcessor implements ByteProcessor {

        long result;

        boolean negative;

        boolean first;

        public long getValue(ByteBuf buffer, int start, int end) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean process(byte value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
