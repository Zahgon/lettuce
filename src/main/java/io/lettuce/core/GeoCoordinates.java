package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;

/**
 * A tuple consisting of numerical geo data points to describe geo coordinates (longitude/latitude coordinates according to
 * WGS84).
 *
 * @author Mark Paluch
 */
public class GeoCoordinates {

    private final Number x;

    private final Number y;

    /**
     * Creates new {@link GeoCoordinates}.
     *
     * @param x the longitude, must not be {@code null}.
     * @param y the latitude, must not be {@code null}.
     */
    public GeoCoordinates(Number x, Number y) {
        LettuceAssert.notNull(x, "X must not be null");
        LettuceAssert.notNull(y, "Y must not be null");
        this.x = x;
        this.y = y;
    }

    public static GeoCoordinates create(Number x, Number y) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Number getX() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Number getY() {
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
