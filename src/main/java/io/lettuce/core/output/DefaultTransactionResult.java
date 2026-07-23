package io.lettuce.core.output;

import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import io.lettuce.core.TransactionResult;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Result of a {@code MULTI} transaction.
 *
 * @author Mark Paluch
 * @since 5.0
 */
class DefaultTransactionResult implements Iterable<Object>, TransactionResult {

    private final boolean discarded;

    private final List<Object> result;

    /**
     * Creates a new {@link DefaultTransactionResult}.
     *
     * @param discarded {@code true} if the transaction is discarded.
     * @param result the transaction result, must not be {@code null}.
     */
    public DefaultTransactionResult(boolean discarded, List<Object> result) {
        LettuceAssert.notNull(result, "Result must not be null");
        this.discarded = discarded;
        this.result = result;
    }

    @Override
    public boolean wasDiscarded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Object> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stream<Object> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
