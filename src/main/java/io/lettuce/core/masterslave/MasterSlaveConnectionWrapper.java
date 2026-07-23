package io.lettuce.core.masterslave;

import java.time.Duration;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.ReadFrom;
import io.lettuce.core.RedisConnectionStateListener;
import io.lettuce.core.api.async.RedisAsyncCommands;
import io.lettuce.core.api.push.PushListener;
import io.lettuce.core.api.reactive.RedisReactiveCommands;
import io.lettuce.core.api.sync.RedisCommands;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.masterreplica.StatefulRedisMasterReplicaConnection;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.resource.ClientResources;

/**
 * Connection wrapper for {@link StatefulRedisMasterSlaveConnection}.
 *
 * @author Mark Paluch
 * @since 5.2
 */
class MasterSlaveConnectionWrapper<K, V> implements StatefulRedisMasterSlaveConnection<K, V> {

    private final StatefulRedisMasterReplicaConnection<K, V> delegate;

    public MasterSlaveConnectionWrapper(StatefulRedisMasterReplicaConnection<K, V> delegate) {
        this.delegate = delegate;
    }

    @Override
    public void setReadFrom(ReadFrom readFrom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReadFrom getReadFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMulti() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisCommands<K, V> sync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisAsyncCommands<K, V> async() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisReactiveCommands<K, V> reactive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(RedisConnectionStateListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(RedisConnectionStateListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(PushListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(PushListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTimeout(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Duration getTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisCommand<K, V, T> dispatch(RedisCommand<K, V, T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<RedisCommand<K, V, ?>> dispatch(Collection<? extends RedisCommand<K, V, ?>> redisCommands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> closeAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClientOptions getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClientResources getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAutoFlushCommands(boolean autoFlush) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flushCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisCodec<K, V> getCodec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
