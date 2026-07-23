package io.lettuce.core.event.command;

import java.util.Map;
import io.lettuce.core.protocol.RedisCommand;

/**
 * Base class for Redis command events.
 *
 * @author Mikhael Sokolov
 * @since 6.1
 */
public abstract class CommandBaseEvent {

    private final RedisCommand<Object, Object, Object> command;

    private final Map<String, Object> context;

    protected CommandBaseEvent(RedisCommand<Object, Object, Object> command, Map<String, Object> context) {
        this.command = command;
        this.context = context;
    }

    public RedisCommand<Object, Object, Object> getCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
