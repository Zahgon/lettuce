package io.lettuce.core;

import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.CommandType;

/**
 * Abstract base for {@code INCREX} arguments. Owns options common to both the integer-bounded variant ({@link IncrexArgs}) and
 * the float-bounded variant ({@link IncrexFloatArgs}): {@code SATURATE}, the
 * {@code EX}/{@code PX}/{@code EXAT}/{@code PXAT}/{@code PERSIST} expiration block, and {@code ENX}.
 * <p>
 * Bounds ({@code LBOUND}/{@code UBOUND}) live on the concrete subclasses so the bound type matches the increment type at
 * compile time &mdash; integer-mode {@code increx} only accepts {@link IncrexArgs}, float-mode {@code increx} only accepts
 * {@link IncrexFloatArgs}.
 *
 * @param <T> the concrete subtype, for fluent method chaining
 * @since 7.6
 */
abstract class BaseIncrexArgs<T extends BaseIncrexArgs<T>> implements CompositeArgument {

    private boolean saturate = false;

    private Long ex;

    private Long px;

    private Long exAt;

    private Long pxAt;

    private boolean persist = false;

    private boolean enx = false;

    @SuppressWarnings("unchecked")
    private T self() {
        return (T) this;
    }

    public T saturate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T ex(long seconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T px(long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T exAt(long timestampSeconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T pxAt(long timestampMilliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T persist() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T enx() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Subclasses emit their typed {@code LBOUND}/{@code UBOUND} here.
     */
    protected abstract <K, V> void buildBounds(CommandArgs<K, V> args);
}
