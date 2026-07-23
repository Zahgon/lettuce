package io.lettuce.core.event.command;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import io.lettuce.core.protocol.RedisCommand;

/**
 * Event for succeeded command.
 *
 * @author Mikhael Sokolov
 * @since 6.1
 */
public class CommandSucceededEvent extends CommandBaseEvent {

    // times are in ms
    private final long started;

    private final long completed;

    public CommandSucceededEvent(RedisCommand<Object, Object, Object> command, Map<String, Object> context, long started, long completed) {
        super(command, context);
        this.started = started;
        this.completed = completed;
    }

    public Duration getDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDuration(TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant getStarted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Instant getCompleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
