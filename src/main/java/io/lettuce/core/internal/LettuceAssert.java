package io.lettuce.core.internal;

import java.util.Collection;
import java.util.function.Supplier;

/**
 * Assertion utility class that assists in validating arguments. This class is part of the internal API and may change without
 * further notice.
 *
 * @author Mark Paluch
 */
public class LettuceAssert {

    /**
     * prevent instances.
     */
    private LettuceAssert() {
    }

    public static void notEmpty(CharSequence string, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void notEmpty(CharSequence string, Supplier<String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void notNull(Object object, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void notNull(Object object, Supplier<String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void notEmpty(Object[] array, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void notEmpty(Object[] array, Supplier<String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void notEmpty(int[] array, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void noNullElements(Object[] array, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void noNullElements(Object[] array, Supplier<String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void noNullElements(Collection<?> c, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void noNullElements(Collection<?> c, Supplier<String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void isTrue(boolean value, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void isTrue(boolean value, Supplier<String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void assertState(boolean condition, String message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void assertState(boolean condition, Supplier<String> messageSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
