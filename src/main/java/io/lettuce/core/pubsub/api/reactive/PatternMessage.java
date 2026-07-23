package io.lettuce.core.pubsub.api.reactive;

/**
 * Message payload for a subscription to a pattern.
 *
 * @author Mark Paluch
 */
public class PatternMessage<K, V> {

    private final K pattern;

    private final K channel;

    private final V message;

    /**
     * @param pattern the pattern
     * @param channel the channel
     * @param message the message
     */
    public PatternMessage(K pattern, K channel, V message) {
        this.pattern = pattern;
        this.channel = channel;
        this.message = message;
    }

    public K getPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K getChannel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
