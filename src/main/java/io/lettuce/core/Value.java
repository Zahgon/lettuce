package io.lettuce.core;

import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;
import io.lettuce.core.internal.LettuceAssert;

/**
 * A value container object which may or may not contain a non-null value. If a value is present, {@code isPresent()} will
 * return {@code true} and {@code get()} will return the value.
 *
 * <p>
 * Additional methods that depend on the presence or absence of a contained value are provided, such as
 * {@link #getValueOrElse(java.lang.Object) getValueOrElse()} (return a default value if value not present).
 *
 * @param <V> Value type.
 * @author Mark Paluch
 */
public class Value<V> implements Serializable {

    private static final Value<Object> EMPTY = new Value<>(null);

    private final V value;

    /**
     * {@link Serializable} constructor.
     */
    protected Value() {
        this.value = null;
    }

    /**
     * @param value the value, may be {@code null}.
     */
    protected Value(V value) {
        this.value = value;
    }

    public static <T extends V, V> Value<V> from(Optional<T> optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends V, V> Value<V> fromNullable(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> Value<V> empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends V, V> Value<V> just(T value) {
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

    public V getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getValueOrElseGet(Supplier<V> otherSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getValueOrElse(V other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <X extends Throwable> V getValueOrElseThrow(Supplier<? extends X> exceptionSupplier) throws X {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <R> Value<R> map(Function<? super V, ? extends R> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ifHasValue(Consumer<? super V> consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ifHasValueOrElse(Consumer<? super V> consumer, Runnable emptyAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ifEmpty(Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<V> optional() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<V> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
