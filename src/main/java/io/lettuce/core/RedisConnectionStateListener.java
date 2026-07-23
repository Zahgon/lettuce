package io.lettuce.core;

import java.net.SocketAddress;

/**
 * Simple interface for Redis connection state monitoring.
 *
 * @author ze
 * @author Mark Paluch
 */
public interface RedisConnectionStateListener {

    /**
     * Event handler for successful connection event.
     *
     * @param connection Source connection.
     * @deprecated since 4.4, use {@link RedisConnectionStateListener#onRedisConnected(RedisChannelHandler, SocketAddress)}.
     */
    @Deprecated
    default void onRedisConnected(RedisChannelHandler<?, ?> connection) {
    }

    default void onRedisConnected(RedisChannelHandler<?, ?> connection, SocketAddress socketAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onRedisDisconnected(RedisChannelHandler<?, ?> connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onRedisExceptionCaught(RedisChannelHandler<?, ?> connection, Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
