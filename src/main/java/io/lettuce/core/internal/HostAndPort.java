package io.lettuce.core.internal;

/**
 * An immutable representation of a host and port.
 *
 * @author Mark Paluch
 * @author Larry Battle
 * @since 4.2
 */
public class HostAndPort {

    private static final int NO_PORT = -1;

    public final String hostText;

    public final int port;

    /**
     * @param hostText must not be empty or {@code null}.
     * @param port
     */
    private HostAndPort(String hostText, int port) {
        LettuceAssert.notNull(hostText, "HostText must not be null");
        this.hostText = hostText;
        this.port = port;
    }

    public static HostAndPort of(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HostAndPort parse(String hostPortString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static HostAndPort parseCompat(String hostAndPortPart) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getHostText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getPort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parses a bracketed host-port string, throwing IllegalArgumentException if parsing fails.
     *
     * @param hostPortString the full bracketed host-port specification. Post might not be specified.
     * @return an array with 2 strings: host and port, in that order.
     * @throws IllegalArgumentException if parsing the bracketed host-port string fails.
     */
    private static String[] getHostAndPortFromBracketedHost(String hostPortString) {
        LettuceAssert.isTrue(hostPortString.charAt(0) == '[', () -> String.format("Bracketed host-port string must start with a bracket: %s", hostPortString));
        int colonIndex = hostPortString.indexOf(':');
        int closeBracketIndex = hostPortString.lastIndexOf(']');
        LettuceAssert.isTrue(colonIndex > -1 && closeBracketIndex > colonIndex, () -> String.format("Invalid bracketed host/port: %s", hostPortString));
        String host = hostPortString.substring(1, closeBracketIndex);
        if (closeBracketIndex + 1 == hostPortString.length()) {
            return new String[] { host, "" };
        } else {
            LettuceAssert.isTrue(hostPortString.charAt(closeBracketIndex + 1) == ':', "Only a colon may follow a close bracket: " + hostPortString);
            for (int i = closeBracketIndex + 2; i < hostPortString.length(); ++i) {
                LettuceAssert.isTrue(Character.isDigit(hostPortString.charAt(i)), () -> String.format("Port must be numeric: %s", hostPortString));
            }
            return new String[] { host, hostPortString.substring(closeBracketIndex + 2) };
        }
    }

    /**
     * @param port the port number
     * @return {@code true} for valid port numbers.
     */
    private static boolean isValidPort(int port) {
        return port >= 0 && port <= 65535;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
