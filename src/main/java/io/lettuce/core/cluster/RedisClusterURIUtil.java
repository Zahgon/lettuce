package io.lettuce.core.cluster;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import io.lettuce.core.RedisURI;
import io.lettuce.core.internal.HostAndPort;

/**
 * {@link RedisClusterURIUtil} is a collection of {@link RedisURI}-based utility methods for {@link RedisClusterClient} use.
 *
 * @author Mark Paluch
 * @since 4.4
 */
public abstract class RedisClusterURIUtil {

    private RedisClusterURIUtil() {
    }

    public static List<RedisURI> toRedisURIs(URI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void applyUriConnectionSettings(RedisURI from, RedisURI to) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
