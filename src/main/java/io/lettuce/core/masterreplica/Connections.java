package io.lettuce.core.masterreplica;

import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import reactor.core.publisher.Mono;
import reactor.util.function.Tuple2;
import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.AsyncCloseable;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.codec.StringCodec;
import io.lettuce.core.internal.Futures;
import io.lettuce.core.models.role.RedisNodeDescription;
import io.lettuce.core.output.StatusOutput;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.CommandType;

/**
 * Connection collector with non-blocking synchronization. This synchronizer emits itself through a {@link Mono} as soon as it
 * gets synchronized via either receiving connects/exceptions from all connections or timing out.
 * <p>
 * It can be used only once via {@link #getOrTimeout(Duration, ScheduledExecutorService)}.
 * <p>
 * Synchronizer uses a gate to determine whether it was already emitted or awaiting incoming events (exceptions, successful
 * connects). Connections arriving after closing the gate are discarded.
 *
 * @author Mark Paluch
 */
class Connections extends CompletableEventLatchSupport<Tuple2<RedisURI, StatefulRedisConnection<String, String>>, Connections> implements AsyncCloseable {

    private final Lock lock = new ReentrantLock();

    private final Map<RedisURI, StatefulRedisConnection<String, String>> connections = new TreeMap<>(ReplicaUtils.RedisURIComparator.INSTANCE);

    private final List<Throwable> exceptions = new CopyOnWriteArrayList<>();

    private final List<RedisNodeDescription> nodes;

    private volatile boolean closed = false;

    public Connections(int expectedConnectionCount, List<RedisNodeDescription> nodes) {
        super(expectedConnectionCount);
        this.nodes = nodes;
    }

    @Override
    protected void onAccept(Tuple2<RedisURI, StatefulRedisConnection<String, String>> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onError(Throwable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onDrop(Tuple2<RedisURI, StatefulRedisConnection<String, String>> value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onDrop(Throwable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void onEmit(Emission<Connections> emission) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * Initiate {@code PING} on all connections and return the {@link Requests}.
     * @return the {@link Requests}.
     */
    public Requests requestPing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CompletableFuture<Void> closeAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
