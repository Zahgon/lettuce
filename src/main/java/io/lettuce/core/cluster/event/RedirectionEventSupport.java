package io.lettuce.core.cluster.event;

import io.lettuce.core.event.Event;

/**
 * @author Mark Paluch
 */
public class RedirectionEventSupport implements Event {

    private final String command;

    private final String key;

    private final int slot;

    private final String message;

    public RedirectionEventSupport(String command, String key, int slot, String message) {
        this.command = command;
        this.key = key;
        this.slot = slot;
        this.message = message;
    }

    public String getCommand() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSlot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
