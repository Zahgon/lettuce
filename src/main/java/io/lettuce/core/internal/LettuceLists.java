package io.lettuce.core.internal;

import java.util.*;

/**
 * Static utility methods for {@link List} instances. This class is part of the internal API and may change without further
 * notice.
 *
 * @author Mark Paluch
 * @since 4.2
 */
@SuppressWarnings("varargs")
public final class LettuceLists {

    /**
     * prevent instances.
     */
    private LettuceLists() {
    }

    @SafeVarargs
    public static <T> List<T> newList(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> newList(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> List<T> newList(Iterator<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> List<T> unmodifiableList(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> List<T> unmodifiableList(Collection<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
