package io.lettuce.core.cluster;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;

/**
 * Accessor for Partitions.
 *
 * @author Mark Paluch
 */
class PartitionAccessor {

    private final Collection<RedisClusterNode> partitions;

    PartitionAccessor(Collection<RedisClusterNode> partitions) {
        this.partitions = partitions;
    }

    List<RedisClusterNode> getUpstream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<RedisClusterNode> getReadCandidates(RedisClusterNode upstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<RedisClusterNode> get(Predicate<RedisClusterNode> test) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
