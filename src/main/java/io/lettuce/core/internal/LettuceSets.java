package io.lettuce.core.internal;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Static utility methods for {@link Set} instances. This class is part of the internal API and may change without further
 * notice.
 *
 * @author Mark Paluch
 * @since 4.2
 */
@SuppressWarnings("varargs")
public final class LettuceSets {

    /**
     * prevent instances.
     */
    private LettuceSets() {
    }

    public static <T> Set<T> newHashSet(Collection<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Set<T> newHashSet(Iterable<? extends T> elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Set<T> newHashSet(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public static <T> Set<T> unmodifiableSet(T... elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
