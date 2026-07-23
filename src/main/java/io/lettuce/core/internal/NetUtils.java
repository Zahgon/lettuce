/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.internal;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

public class NetUtils {

    public static boolean isPrivateIp(SocketAddress socketAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // https://datatracker.ietf.org/doc/html/rfc4193
    private static boolean isUniqueLocalAddress(InetAddress address) {
        if (!(address instanceof Inet6Address)) {
            return false;
        }
        byte[] bytes = address.getAddress();
        // fc00::/7
        return (bytes[0] & (byte) 0xfe) == (byte) 0xfc;
    }
}
