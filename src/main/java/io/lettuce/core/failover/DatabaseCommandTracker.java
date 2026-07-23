package io.lettuce.core.failover;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import io.lettuce.core.RedisCommandTimeoutException;
import io.lettuce.core.failover.api.RedisCircuitBreakerException;
import io.lettuce.core.protocol.CommandHandler;
import io.lettuce.core.protocol.CompleteableCommand;
import io.lettuce.core.protocol.RedisCommand;
import io.netty.channel.Channel;

/**
 * Tracks command results and records them to the circuit breaker.
 *
 * @author Ali Takavci
 * @since 7.4
 */
class DatabaseCommandTracker {

    private static final Logger log = LoggerFactory.getLogger(DatabaseCommandTracker.class);

    interface CommandWriter {

        <K, V, T> RedisCommand<K, V, T> writeOne(RedisCommand<K, V, T> command);

        <K, V> Collection<RedisCommand<K, V, ?>> writeMany(Collection<? extends RedisCommand<K, V, ?>> commands);
    }

    private final CommandWriter commandWriter;

    private CircuitBreaker circuitBreaker;

    private AtomicReference<Channel> channelRef = new AtomicReference<>();

    public DatabaseCommandTracker(CommandWriter commandWriter) {
        this.commandWriter = commandWriter;
    }

    public void bind(CircuitBreaker cb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void registerHandlerToPipeline() {
        try {
            Channel targetChannel = channelRef.get();
            if (targetChannel == null || circuitBreaker == null) {
                return;
            }
            if (channelRef.compareAndSet(targetChannel, null)) {
                String commandHandlerName = targetChannel.pipeline().context(CommandHandler.class).name();
                targetChannel.pipeline().addAfter(commandHandlerName, MultiDbOutboundHandler.HANDLER_NAME, new MultiDbOutboundHandler(circuitBreaker));
            }
        } catch (Exception e) {
            log.error("Failed to register MultiDbOutboundHandler to pipeline", e);
            throw e;
        }
    }

    public void setChannel(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void resetChannel(Channel channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K, V, T> RedisCommand<K, V, T> write(RedisCommand<K, V, T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K, V> Collection<RedisCommand<K, V, ?>> write(Collection<? extends RedisCommand<K, V, ?>> commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <K, V> void attachRecorder(CircuitBreakerGeneration generation, RedisCommand<K, V, ?> command) {
        if (command instanceof CompleteableCommand) {
            @SuppressWarnings("unchecked")
            CompleteableCommand<Object> completeable = (CompleteableCommand<Object>) command;
            completeable.onComplete((o, e) -> {
                // Only record timeout exceptions
                // Other exceptions are tracked inside the pipeline vioa MultiDbOutboundHandler
                if (e instanceof RedisCommandTimeoutException) {
                    generation.recordResult(e);
                }
            });
        }
    }
}
