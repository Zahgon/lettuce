package io.lettuce.core;

import java.util.Objects;
import io.lettuce.core.internal.LettuceAssert;

/**
 * {@link Range} defines {@literal lower} and {@literal upper} boundaries to retrieve items from a sorted set.
 *
 * @author Mark Paluch
 * @since 4.3
 */
public class Range<T> {

    private Boundary<T> lower;

    private Boundary<T> upper;

    private Range(Boundary<T> lower, Boundary<T> upper) {
        LettuceAssert.notNull(lower, "Lower boundary must not be null");
        LettuceAssert.notNull(upper, "Upper boundary must not be null");
        this.lower = lower;
        this.upper = upper;
    }

    public static <T> Range<T> create(T lower, T upper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Range<T> from(Boundary<T> lower, Boundary<T> upper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Range<T> unbounded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range<T> gte(T lower) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range<T> gt(T lower) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range<T> lte(T upper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Range<T> lt(T upper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUnbounded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boundary<T> getLower() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boundary<T> getUpper() {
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

    /**
     * @author Mark Paluch
     */
    public static class Boundary<T> {

        private static final Boundary<?> UNBOUNDED = new Boundary<>(null, true);

        private final T value;

        private final boolean including;

        private Boundary(T value, boolean including) {
            this.value = value;
            this.including = including;
        }

        @SuppressWarnings("unchecked")
        public static <T> Boundary<T> unbounded() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <T> Boundary<T> including(T value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <T> Boundary<T> excluding(T value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isIncluding() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isUnbounded() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isBounded() {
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
}
