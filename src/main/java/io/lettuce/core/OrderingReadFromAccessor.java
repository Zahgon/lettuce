package io.lettuce.core;

/**
 * Accessor for {@link ReadFrom} ordering. Internal utility class.
 *
 * @author Mark Paluch
 * @since 5.2
 */
public abstract class OrderingReadFromAccessor {

    /**
     * Utility constructor.
     */
    private OrderingReadFromAccessor() {
    }

    public static boolean isOrderSensitive(ReadFrom readFrom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
