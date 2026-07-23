package io.lettuce.core.event.connection;

import java.net.SocketAddress;

/**
 * Event fired on failed reconnect caused either by I/O issues or during connection initialization.
 *
 * @author Mark Paluch
 * @since 5.2
 */
public class ReconnectFailedEvent extends ConnectionEventSupport {

    private final Throwable cause;

    private final int attempt;

    public ReconnectFailedEvent(String redisUri, String epId, SocketAddress local, SocketAddress remote, Throwable cause, int attempt) {
        super(redisUri, epId, null, local, remote);
        this.cause = cause;
        this.attempt = attempt;
    }

    public ReconnectFailedEvent(SocketAddress local, SocketAddress remote, Throwable cause, int attempt) {
        super(local, remote);
        this.cause = cause;
        this.attempt = attempt;
    }

    public Throwable getCause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getAttempt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
