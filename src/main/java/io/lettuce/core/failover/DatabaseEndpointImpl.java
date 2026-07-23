package io.lettuce.core.failover;

import java.util.Collection;
import java.util.List;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.protocol.DefaultEndpoint;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.resource.ClientResources;
import io.netty.channel.Channel;

/**
 * Database endpoint implementation for multi-database failover with circuit breaker metrics tracking. Extends DefaultEndpoint
 * and tracks command successes and failures.
 *
 * @author Ali Takavci
 * @since 7.4
 */
class DatabaseEndpointImpl extends DefaultEndpoint implements DatabaseEndpoint, DatabaseCommandTracker.CommandWriter {

    private final DatabaseCommandTracker tracker;

    private CircuitBreaker circuitBreaker;

    public DatabaseEndpointImpl(ClientOptions clientOptions, ClientResources clientResources) {
        super(clientOptions, clientResources);
        this.tracker = new DatabaseCommandTracker(this);
    }

    @Override
    public void bind(CircuitBreaker circuitBreaker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyChannelActive(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void notifyChannelInactive(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CircuitBreaker getCircuitBreaker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V, T> RedisCommand<K, V, T> write(RedisCommand<K, V, T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> Collection<RedisCommand<K, V, ?>> write(Collection<? extends RedisCommand<K, V, ?>> commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<RedisCommand<?, ?, ?>> drainCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V, T> RedisCommand<K, V, T> writeOne(RedisCommand<K, V, T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> Collection<RedisCommand<K, V, ?>> writeMany(Collection<? extends RedisCommand<K, V, ?>> commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
