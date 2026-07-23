package io.lettuce.core.output;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Command output that can transform the output from an underlying command output by applying a mapping function.
 *
 * @author Mark Paluch
 * @since 6.3
 */
public class TransformingOutput<K, V, S, T> extends CommandOutput<K, V, T> {

    private final CommandOutput<K, V, S> delegate;

    private final Function<TransformingAccessor, T> mappingFunction;

    private final TransformingAccessor accessor;

    private TransformingOutput(CommandOutput<K, V, S> delegate, Function<TransformingAccessor, T> mappingFunction) {
        super(delegate.codec, null);
        this.delegate = delegate;
        this.mappingFunction = mappingFunction;
        this.accessor = new TransformingAccessor(delegate);
    }

    public static <K, V, S, T> CommandOutput<K, V, T> transform(CommandOutput<K, V, S> delegate, Function<TransformingAccessor, T> mappingFunction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(ByteBuffer bytes) {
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
    public void set(long integer) {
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

    @Override
    public void setError(ByteBuffer error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setError(String error) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void complete(int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multi(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multiArray(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multiPush(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multiMap(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multiSet(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Accessor for the underlying output.
     */
    @SuppressWarnings("unchecked")
    public static class TransformingAccessor {

        private final CommandOutput<?, ?, ?> delegate;

        private TransformingAccessor(CommandOutput<?, ?, ?> delegate) {
            this.delegate = delegate;
        }

        public <T> T get() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <K, V> Map<K, V> map() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <T> List<T> list() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <T> T item(int index) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
