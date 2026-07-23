package io.lettuce.core.protocol;

import io.lettuce.core.Limit;
import io.lettuce.core.Range;
import io.lettuce.core.RedisException;
import io.lettuce.core.ScriptOutputType;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.output.*;
import java.nio.ByteBuffer;
import static io.lettuce.core.protocol.CommandKeyword.LIMIT;

/**
 * Common utility methods shared by all implementations of the Redis command builder.
 *
 * @author Mark Paluch
 * @author Tihomir Mateev
 * @since 3.0
 */
public class BaseRedisCommandBuilder<K, V> {

    protected static final String MUST_NOT_CONTAIN_NULL_ELEMENTS = "must not contain null elements";

    protected static final String MUST_NOT_BE_EMPTY = "must not be empty";

    protected static final String MUST_NOT_BE_NULL = "must not be null";

    protected static final byte[] MINUS_BYTES = { '-' };

    protected static final byte[] PLUS_BYTES = { '+' };

    protected final RedisCodec<K, V> codec;

    public BaseRedisCommandBuilder(RedisCodec<K, V> codec) {
        this.codec = codec;
    }

    protected <T> Command<K, V, T> createCommand(CommandType type, CommandOutput<K, V, T> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Command<K, V, T> createCommand(CommandType type, CommandOutput<K, V, T> output, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Command<K, V, T> createCommand(CommandType type, CommandOutput<K, V, T> output, K key, V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Command<K, V, T> createCommand(CommandType type, CommandOutput<K, V, T> output, K key, V[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <T> Command<K, V, T> createCommand(CommandType type, CommandOutput<K, V, T> output, CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected <T> CommandOutput<K, V, T> newScriptOutput(RedisCodec<K, V> codec, ScriptOutputType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean allElementsInstanceOf(Object[] objects, Class<?> expectedAssignableType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected byte[] maxValue(Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected byte[] minValue(Range<? extends V> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notNull(ScoredValueStreamingChannel<?> channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notNull(KeyStreamingChannel<?> channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notNull(ValueStreamingChannel<?> channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notNull(KeyValueStreamingChannel<?, ?> channel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notNullMinMax(String min, String max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void addLimit(CommandArgs<?, ?> args, Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void assertNodeId(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String max(Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static String min(Range<? extends Number> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notEmpty(Object[] keys) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notEmptySlots(int[] slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notEmptyValues(Object[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notNullKey(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void keyAndFieldsProvided(Object key, Object[] fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notNullLimit(Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notNullRange(Range<?> range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void notEmptyRanges(Range<?>[] ranges) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
