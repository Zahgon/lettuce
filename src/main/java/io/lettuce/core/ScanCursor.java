package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;

/**
 * Generic Cursor data structure.
 *
 * @author Mark Paluch
 * @since 3.0
 */
public class ScanCursor {

    /**
     * Finished cursor.
     */
    public static final ScanCursor FINISHED = new ImmutableScanCursor("0", true);

    /**
     * Initial cursor.
     */
    public static final ScanCursor INITIAL = new ImmutableScanCursor("0", false);

    private String cursor;

    private boolean finished;

    /**
     * Creates a new {@link ScanCursor}.
     */
    public ScanCursor() {
    }

    /**
     * Creates a new {@link ScanCursor}.
     *
     * @param cursor
     * @param finished
     */
    public ScanCursor(String cursor, boolean finished) {
        this.cursor = cursor;
        this.finished = finished;
    }

    public String getCursor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCursor(String cursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFinished() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFinished(boolean finished) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ScanCursor of(String cursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class ImmutableScanCursor extends ScanCursor {

        public ImmutableScanCursor(String cursor, boolean finished) {
            super(cursor, finished);
        }

        @Override
        public void setCursor(String cursor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setFinished(boolean finished) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
