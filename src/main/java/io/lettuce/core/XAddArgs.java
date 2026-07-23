/*
 * Copyright 2026, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import java.nio.charset.StandardCharsets;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/xadd">XADD</a> command. Static import the methods from
 * {@link Builder} and call the methods: {@code maxlen(…)} .
 * <p>
 * {@link XAddArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @author dengliming
 * @since 5.1
 */
public class XAddArgs implements CompositeArgument {

    private String id;

    private Long maxlen;

    private boolean approximateTrimming;

    private boolean exactTrimming;

    private boolean nomkstream;

    private String minid;

    private Long limit;

    private StreamDeletionPolicy trimmingMode;

    private byte[] producerId;

    private byte[] idempotentId;

    private boolean autoIdempotent;

    /**
     * Builder entry points for {@link XAddArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static XAddArgs maxlen(long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XAddArgs nomkstream() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XAddArgs minId(String minid) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XAddArgs idmp(byte[] producerId, byte[] idempotentId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XAddArgs idmp(String producerId, String idempotentId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XAddArgs idmpAuto(byte[] producerId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XAddArgs idmpAuto(String producerId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public XAddArgs id(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs maxlen(long maxlen) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs minId(String minid) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs limit(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs trimmingMode(StreamDeletionPolicy trimmingMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs approximateTrimming() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs approximateTrimming(boolean approximateTrimming) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs exactTrimming() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs exactTrimming(boolean exactTrimming) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs nomkstream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs nomkstream(boolean nomkstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs idmp(byte[] producerId, byte[] idempotentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs idmp(String producerId, String idempotentId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs idmpAuto(byte[] producerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XAddArgs idmpAuto(String producerId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
