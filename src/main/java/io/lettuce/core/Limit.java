package io.lettuce.core;

/**
 * Value object for a slice of data (offset/count).
 *
 * @author Mark Paluch
 * @since 4.2
 */
public class Limit {

    private static final Limit UNLIMITED = new Limit(null, null);

    private final Long offset;

    private final Long count;

    protected Limit(Long offset, Long count) {
        this.offset = offset;
        this.count = count;
    }

    public static Limit unlimited() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Limit create(long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Limit from(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLimited() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
