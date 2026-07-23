package io.lettuce.core.cluster;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import io.lettuce.core.codec.CRC16;
import io.lettuce.core.codec.RedisCodec;

/**
 * Utility to calculate the slot from a key.
 *
 * @author Mark Paluch
 * @since 3.0
 */
public class SlotHash {

    /**
     * Constant for a subkey start.
     */
    public static final byte SUBKEY_START = (byte) '{';

    /**
     * Constant for a subkey end.
     */
    public static final byte SUBKEY_END = (byte) '}';

    /**
     * Number of redis cluster slot hashes.
     */
    public static final int SLOT_COUNT = 16384;

    private SlotHash() {
    }

    public static int getSlot(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getSlot(byte[] key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getSlot(ByteBuffer key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int indexOf(ByteBuffer haystack, byte needle) {
        return indexOf(haystack, haystack.position(), needle);
    }

    private static int indexOf(ByteBuffer haystack, int start, byte needle) {
        for (int i = start; i < haystack.remaining(); i++) {
            if (haystack.get(i) == needle) {
                return i;
            }
        }
        return -1;
    }

    public static <K, V> Map<Integer, List<K>> partition(RedisCodec<K, V> codec, Iterable<K> keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <S extends Number, K> Map<K, S> getSlots(Map<S, ? extends Iterable<K>> partitioned) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
