package io.lettuce.core;

import java.net.SocketAddress;

/**
 * Exception for connection failures.
 *
 * @author Mark Paluch
 */
@SuppressWarnings("serial")
public class RedisConnectionException extends RedisException {

    /**
     * Create a {@code RedisConnectionException} with the specified detail message.
     *
     * @param msg the detail message.
     */
    public RedisConnectionException(String msg) {
        super(msg);
    }

    /**
     * Create a {@code RedisConnectionException} with the specified detail message and nested exception.
     *
     * @param msg the detail message.
     * @param cause the nested exception.
     */
    public RedisConnectionException(String msg, Throwable cause) {
        super(msg, cause);
    }

    public static RedisConnectionException create(SocketAddress remoteAddress, Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RedisConnectionException create(String remoteAddress, Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RedisConnectionException create(Throwable cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isProtectedMode(String error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
