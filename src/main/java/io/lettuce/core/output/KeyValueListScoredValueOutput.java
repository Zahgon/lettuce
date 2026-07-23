package io.lettuce.core.output;

import static java.lang.Double.*;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import io.lettuce.core.KeyValue;
import io.lettuce.core.ScoredValue;
import io.lettuce.core.codec.RedisCodec;

/**
 * Output for multiple [B]ZMPOP result items.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Mark Paluch
 * @since 6.3
 */
public class KeyValueListScoredValueOutput<K, V> extends CommandOutput<K, V, KeyValue<K, List<ScoredValue<V>>>> {

    private K key;

    private V value;

    private double score;

    private List<ScoredValue<V>> items = new ArrayList<>();

    public KeyValueListScoredValueOutput(RedisCodec<K, V> codec, K defaultKey) {
        super(codec, KeyValue.empty(defaultKey));
    }

    @Override
    public void set(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void complete(int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
