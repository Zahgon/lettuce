package io.lettuce.core.protocol;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/**
 * Strategy defining the approach to discard bytes from the response aggregation {@link ByteBuf buffer} in
 * {@link CommandHandler#decode(ChannelHandlerContext ctx, ByteBuf buffer)} to reclaim memory after various response decoding
 * phases.
 *
 * @since 6.0
 * @author Shaphan
 * @author Mark Paluch
 */
public interface DecodeBufferPolicy {

    default void afterPartialDecode(ByteBuf buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterCommandDecoded(ByteBuf buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void afterDecoding(ByteBuf buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
