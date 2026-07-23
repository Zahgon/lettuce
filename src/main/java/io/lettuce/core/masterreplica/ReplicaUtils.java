package io.lettuce.core.masterreplica;

import java.util.Collection;
import java.util.Comparator;
import io.lettuce.core.RedisURI;
import io.lettuce.core.models.role.RedisNodeDescription;

/**
 * @author Mark Paluch
 */
class ReplicaUtils {

    private ReplicaUtils() {
        // No Instances.
    }

    static boolean isChanged(Collection<RedisNodeDescription> o1, Collection<RedisNodeDescription> o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RedisNodeDescription findNodeByUri(Collection<RedisNodeDescription> nodes, RedisURI lookupUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RedisNodeDescription findNodeByHostAndPort(Collection<RedisNodeDescription> nodes, String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean essentiallyEqualsTo(RedisNodeDescription o1, RedisNodeDescription o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compare {@link RedisURI} based on their host and port representation.
     */
    enum RedisURIComparator implements Comparator<RedisURI> {

        INSTANCE;

        @Override
        public int compare(RedisURI o1, RedisURI o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
