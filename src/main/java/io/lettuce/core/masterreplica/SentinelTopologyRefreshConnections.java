package io.lettuce.core.masterreplica;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import io.lettuce.core.RedisException;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;

/**
 * @author Mark Paluch
 */
class SentinelTopologyRefreshConnections extends CompletableEventLatchSupport<StatefulRedisPubSubConnection<String, String>, SentinelTopologyRefreshConnections> {

    private final List<Throwable> exceptions = new CopyOnWriteArrayList<>();

    private final AtomicInteger success = new AtomicInteger();

    /**
     * Construct a new {@link CompletableEventLatchSupport} class expecting {@code expectedCount} notifications.
     *
     * @param expectedCount
     */
    public SentinelTopologyRefreshConnections(int expectedCount) {
        super(expectedCount);
    }

    @Override
    protected void onAccept(StatefulRedisPubSubConnection<String, String> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onError(Throwable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onEmit(Emission<SentinelTopologyRefreshConnections> emission) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
