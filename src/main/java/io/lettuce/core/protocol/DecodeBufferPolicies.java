package io.lettuce.core.protocol;

import io.netty.buffer.ByteBuf;

/**
 * Utility class to construct commonly used {@link DecodeBufferPolicy} objects.
 *
 * @author Mark Paluch
 * @since 6.0
 */
public abstract class DecodeBufferPolicies {

    private static final DecodeBufferPolicy ALWAYS = new DecodeBufferPolicy() {

        @Override
        public void afterPartialDecode(ByteBuf buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void afterCommandDecoded(ByteBuf buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void afterDecoding(ByteBuf buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private static final DecodeBufferPolicy ALWAYS_SOME = new DecodeBufferPolicy() {

        @Override
        public void afterPartialDecode(ByteBuf buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void afterCommandDecoded(ByteBuf buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void afterDecoding(ByteBuf buffer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    private DecodeBufferPolicies() {
    }

    public static DecodeBufferPolicy ratio(float bufferUsageRatio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DecodeBufferPolicy always() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DecodeBufferPolicy alwaysSome() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
