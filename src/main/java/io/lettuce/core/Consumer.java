package io.lettuce.core;

import java.util.Objects;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Value object representing a Stream consumer within a consumer group. Group name and consumer name are encoded as keys.
 *
 * @author Mark Paluch
 * @since 5.1
 * @see io.lettuce.core.codec.RedisCodec
 */
public class Consumer<K> {

    final K group;

    final K name;

    private Consumer(K group, K name) {
        this.group = group;
        this.name = name;
    }

    public static <K> Consumer<K> from(K group, K name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K getGroup() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K getName() {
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
