package io.lettuce.core.output;

import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import io.lettuce.core.StreamMessage;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceAssert;

/**
 * {@link List} of {@link StreamMessage}s.
 *
 * @author Mark Paluch
 * @since 5.1
 */
public class StreamMessageListOutput<K, V> extends CommandOutput<K, V, List<StreamMessage<K, V>>> implements StreamingOutput<StreamMessage<K, V>> {

    private final K stream;

    private boolean initialized;

    private Subscriber<StreamMessage<K, V>> subscriber;

    private K key;

    private String id;

    private Map<K, V> body;

    public StreamMessageListOutput(RedisCodec<K, V> codec, K stream) {
        super(codec, Collections.emptyList());
        setSubscriber(ListSubscriber.instance());
        this.stream = stream;
    }

    @Override
    public void set(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multi(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void complete(int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSubscriber(Subscriber<StreamMessage<K, V>> subscriber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Subscriber<StreamMessage<K, V>> getSubscriber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
