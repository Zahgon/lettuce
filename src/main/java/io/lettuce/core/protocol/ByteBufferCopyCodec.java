package io.lettuce.core.protocol;

import java.nio.ByteBuffer;
import io.lettuce.core.codec.RedisCodec;

/**
 * {@link RedisCodec} that leaves response data as {@link ByteBuffer} by copying buffers.
 *
 * @author Mark Paluch
 */
enum ByteBufferCopyCodec implements RedisCodec<ByteBuffer, ByteBuffer> {

    INSTANCE;

    @Override
    public ByteBuffer decodeKey(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer decodeValue(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer encodeKey(ByteBuffer key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer encodeValue(ByteBuffer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ByteBuffer copy(ByteBuffer source) {
        ByteBuffer copy = ByteBuffer.allocate(source.remaining());
        copy.put(source);
        copy.flip();
        return copy;
    }
}
