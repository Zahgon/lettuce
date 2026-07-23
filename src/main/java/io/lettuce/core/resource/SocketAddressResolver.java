package io.lettuce.core.resource;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import io.lettuce.core.RedisURI;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Resolves a {@link io.lettuce.core.RedisURI} to a {@link java.net.SocketAddress}.
 *
 * @author Mark Paluch
 * @see MappingSocketAddressResolver
 */
public class SocketAddressResolver {

    private final DnsResolver dnsResolver;

    /**
     * Create a new {@link SocketAddressResolver}.
     *
     * @since 6.1
     */
    protected SocketAddressResolver() {
        this(DnsResolver.unresolved());
    }

    /**
     * Create a new {@link SocketAddressResolver} given {@link DnsResolver}.
     *
     * @param dnsResolver must not be {@code null}.
     * @since 5.1
     */
    protected SocketAddressResolver(DnsResolver dnsResolver) {
        LettuceAssert.notNull(dnsResolver, "DnsResolver must not be null");
        this.dnsResolver = dnsResolver;
    }

    public static SocketAddressResolver create(DnsResolver dnsResolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SocketAddress resolve(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SocketAddress resolve(RedisURI redisURI, DnsResolver dnsResolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static SocketAddress getDomainSocketAddress(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
