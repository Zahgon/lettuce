package io.lettuce.core.cluster.topology;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import io.lettuce.core.RedisURI;

/**
 * Encapsulates asynchronously executed commands to multiple {@link RedisURI nodes}.
 *
 * @author Mark Paluch
 */
class Requests {

    private final Map<RedisURI, TimedAsyncCommand<String, String, String>> rawViews;

    protected Requests() {
        rawViews = new TreeMap<>(TopologyComparators.RedisURIComparator.INSTANCE);
    }

    private Requests(Map<RedisURI, TimedAsyncCommand<String, String, String>> rawViews) {
        this.rawViews = rawViews;
    }

    protected void addRequest(RedisURI redisURI, TimedAsyncCommand<String, String, String> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> allCompleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Set<RedisURI> nodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TimedAsyncCommand<String, String, String> getRequest(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Requests mergeWith(Requests requests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
