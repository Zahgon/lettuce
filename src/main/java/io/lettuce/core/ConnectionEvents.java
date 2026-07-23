package io.lettuce.core;

import java.net.SocketAddress;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Close Events Facility. Can register/unregister CloseListener and fire a closed event to all registered listeners. This class
 * is part of the internal API and may change without further notice.
 *
 * @author Mark Paluch
 * @since 3.0
 */
public class ConnectionEvents {

    private final Set<RedisConnectionStateListener> listeners = ConcurrentHashMap.newKeySet();

    void fireEventRedisConnected(RedisChannelHandler<?, ?> connection, SocketAddress socketAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void fireEventRedisDisconnected(RedisChannelHandler<?, ?> connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void fireEventRedisExceptionCaught(RedisChannelHandler<?, ?> connection, Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addListener(RedisConnectionStateListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeListener(RedisConnectionStateListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal event when a channel is closed.
     */
    public static class Reset {
    }

    /**
     * Internal event when a reconnect is initiated.
     */
    public static class Reconnect {

        private final int attempt;

        public Reconnect(int attempt) {
            this.attempt = attempt;
        }

        public int getAttempt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static ConnectionEvents of(ConnectionEvents... delegates) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class MergedConnectionEvents extends ConnectionEvents {

        private final ConnectionEvents[] delegates;

        MergedConnectionEvents(ConnectionEvents[] delegates) {
            this.delegates = delegates;
        }

        @Override
        void fireEventRedisConnected(RedisChannelHandler<?, ?> connection, SocketAddress socketAddress) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void fireEventRedisDisconnected(RedisChannelHandler<?, ?> connection) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        void fireEventRedisExceptionCaught(RedisChannelHandler<?, ?> connection, Throwable cause) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void addListener(RedisConnectionStateListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void removeListener(RedisConnectionStateListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
