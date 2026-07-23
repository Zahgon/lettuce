package io.lettuce.core;

import java.util.Map;
import java.util.Objects;

/**
 * A stream message and its id.
 *
 * @author Mark Paluch
 * @since 5.1
 */
public class StreamMessage<K, V> {

    private final K stream;

    private final String id;

    private final Map<K, V> body;

    private final Long millisElapsedFromDelivery;

    private final Long deliveredCount;

    /**
     * Create a new {@link StreamMessage}.
     *
     * @param stream the stream.
     * @param id the message id.
     * @param body map containing the message body.
     */
    public StreamMessage(K stream, String id, Map<K, V> body) {
        this.stream = stream;
        this.id = id;
        this.body = body;
        this.millisElapsedFromDelivery = null;
        this.deliveredCount = null;
    }

    /**
     * Create a new {@link StreamMessage}.
     *
     * @param stream the stream.
     * @param id the message id.
     * @param millisElapsedFromDelivery the milliseconds since last delivery when CLAIM was used.
     * @param deliveredCount the number of prior deliveries when CLAIM was used.
     * @param body map containing the message body.
     * @since 7.1
     */
    public StreamMessage(K stream, String id, Map<K, V> body, long millisElapsedFromDelivery, long deliveredCount) {
        this.stream = stream;
        this.id = id;
        this.body = body;
        this.millisElapsedFromDelivery = millisElapsedFromDelivery;
        this.deliveredCount = deliveredCount;
    }

    public K getStream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<K, V> getBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getMillisElapsedFromDelivery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getDeliveredCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClaimed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
