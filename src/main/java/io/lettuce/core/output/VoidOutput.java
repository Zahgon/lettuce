package io.lettuce.core.output;

import java.nio.ByteBuffer;
import io.lettuce.core.codec.RedisCodec;

/**
 * {@link Void} command output to consume data silently without actually processing it. Creating {@link VoidCodec} through its
 * constructor will preserve its error decoding since decoding errors is stateful. Obtaining {@link VoidOutput} through
 * {@link #create()} will return an instance that does not decode errors.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Mark Paluch
 * @since 6.0.2
 */
public class VoidOutput<K, V> extends CommandOutput<K, V, Void> {

    private static final VoidOutput<Void, Void> INSTANCE = new VoidOutput<Void, Void>(VoidCodec.INSTANCE) {

        @Override
        public void setError(String error) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setError(ByteBuffer error) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    /**
     * Initialize a new instance that decodes errors.
     */
    @SuppressWarnings("unchecked")
    public VoidOutput() {
        this((RedisCodec<K, V>) VoidCodec.INSTANCE);
    }

    /**
     * Initialize a new instance that decodes errors.
     *
     * @param codec used for type inference, must not be {@code null}.
     */
    public VoidOutput(RedisCodec<K, V> codec) {
        super(codec, null);
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    public static <K, V> VoidOutput<K, V> create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(long integer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSingle(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setBigNumber(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    enum VoidCodec implements RedisCodec<Void, Void> {

        INSTANCE;

        @Override
        public Void decodeKey(ByteBuffer bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void decodeValue(ByteBuffer bytes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer encodeKey(Void key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ByteBuffer encodeValue(Void value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
