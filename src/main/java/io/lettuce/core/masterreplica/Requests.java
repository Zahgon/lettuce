package io.lettuce.core.masterreplica;

import static io.lettuce.core.masterreplica.ReplicaUtils.findNodeByUri;
import static io.lettuce.core.masterreplica.TopologyComparators.LatencyComparator;
import java.util.*;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuples;
import io.lettuce.core.RedisURI;
import io.lettuce.core.masterreplica.TopologyComparators.SortAction;
import io.lettuce.core.models.role.RedisNodeDescription;

/**
 * Encapsulates asynchronously executed commands to multiple {@link RedisURI nodes}.
 *
 * @author Mark Paluch
 */
class Requests extends CompletableEventLatchSupport<Tuple2<RedisURI, TimedAsyncCommand<String, String, String>>, List<RedisNodeDescription>> {

    private final Map<RedisURI, TimedAsyncCommand<String, String, String>> rawViews = new TreeMap<>(ReplicaUtils.RedisURIComparator.INSTANCE);

    private final List<RedisNodeDescription> nodes;

    public Requests(int expectedCount, List<RedisNodeDescription> nodes) {
        super(expectedCount);
        this.nodes = nodes;
    }

    protected void addRequest(RedisURI redisURI, TimedAsyncCommand<String, String, String> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onEmit(Emission<List<RedisNodeDescription>> emission) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Set<RedisURI> nodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TimedAsyncCommand<String, String, String> getRequest(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
