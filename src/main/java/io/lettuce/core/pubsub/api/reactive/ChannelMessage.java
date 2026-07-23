package io.lettuce.core.pubsub.api.reactive;

/**
 * Message payload for a subscription to a channel.
 *
 * @author Mark Paluch
 */
public class ChannelMessage<K, V> {

    private final K channel;

    private final V message;

    /**
     * @param channel the channel
     * @param message the message
     */
    public ChannelMessage(K channel, V message) {
        this.channel = channel;
        this.message = message;
    }

    public K getChannel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
