package io.lettuce.core;

import java.util.Objects;

/**
 * Result of the {@code INCREX} command, containing the new value and the actual increment applied.
 *
 * @param <T> Number type — {@link Long} for integer mode, {@link Double} for float mode.
 * @since 7.6
 */
public class IncrexValue<T extends Number> {

    private final T value;

    private final T increment;

    public IncrexValue(T value, T increment) {
        this.value = value;
        this.increment = increment;
    }

    public T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getIncrement() {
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
