package io.lettuce.core.cluster.topology;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import io.lettuce.core.RedisURI;
import io.lettuce.core.cluster.models.partitions.Partitions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceLists;

/**
 * Comparators for {@link RedisClusterNode} and {@link RedisURI}.
 *
 * @author Mark Paluch
 * @author Alessandro Simi
 */
public class TopologyComparators {

    public static List<RedisClusterNode> predefinedSort(Iterable<RedisClusterNode> clusterNodes, Iterable<RedisURI> fixedOrder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<RedisClusterNode> sortByUri(Iterable<RedisClusterNode> clusterNodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<RedisClusterNode> sortByClientCount(Iterable<RedisClusterNode> clusterNodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<RedisClusterNode> sortByLatency(Iterable<RedisClusterNode> clusterNodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isChanged(Partitions o1, Partitions o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean essentiallyEqualsTo(RedisClusterNode o1, RedisClusterNode o2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean sameFlags(RedisClusterNode base, RedisClusterNode other, RedisClusterNode.NodeFlag flag) {
        if (base.is(flag)) {
            return other.is(flag);
        }
        return !other.is(flag);
    }

    static class PredefinedRedisClusterNodeComparator implements Comparator<RedisClusterNode> {

        private final List<RedisURI> fixedOrder;

        public PredefinedRedisClusterNodeComparator(List<RedisURI> fixedOrder) {
            this.fixedOrder = fixedOrder;
        }

        @Override
        public int compare(RedisClusterNode o1, RedisClusterNode o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Compare {@link RedisClusterNodeSnapshot} based on their latency. Lowest comes first. Objects of type
     * {@link RedisClusterNode} cannot be compared and yield to a result of {@literal 0}.
     */
    enum LatencyComparator implements Comparator<RedisClusterNode> {

        INSTANCE;

        @Override
        public int compare(RedisClusterNode o1, RedisClusterNode o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Compare {@link RedisClusterNodeSnapshot} based on their client count. Lowest comes first. Objects of type
     * {@link RedisClusterNode} cannot be compared and yield to a result of {@literal 0}.
     */
    enum ClientCountComparator implements Comparator<RedisClusterNode> {

        INSTANCE;

        @Override
        public int compare(RedisClusterNode o1, RedisClusterNode o2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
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

    /**
     * Sort action for topology. Defaults to sort by latency. Can be set via {@code io.lettuce.core.topology.sort} system
     * property.
     *
     * @since 4.5
     */
    enum SortAction {

        /**
         * Sort by latency.
         */
        BY_LATENCY {

            @Override
            void sort(Partitions partitions) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Do not sort.
         */
        NONE {

            @Override
            void sort(Partitions partitions) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Randomize nodes.
         */
        RANDOMIZE {

            @Override
            void sort(Partitions partitions) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        abstract void sort(Partitions partitions);

        static SortAction getSortAction() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
