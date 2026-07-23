package io.lettuce.core;

/**
 * Geo element within a certain radius. Contains:
 * <ul>
 * <li>the member</li>
 * <li>the distance from the reference point (if requested)</li>
 * <li>the geohash (if requested)</li>
 * <li>the coordinates (if requested)</li>
 * </ul>
 *
 * @param <V> Value type.
 * @author Mark Paluch
 */
public class GeoWithin<V> {

    private final V member;

    private final Double distance;

    private final Long geohash;

    private final GeoCoordinates coordinates;

    /**
     * Creates a new {@link GeoWithin}.
     *
     * @param member the member.
     * @param distance the distance, may be {@code null}.
     * @param geohash the geohash, may be {@code null}.
     * @param coordinates the coordinates, may be {@code null}.
     */
    public GeoWithin(V member, Double distance, Long geohash, GeoCoordinates coordinates) {
        this.member = member;
        this.distance = distance;
        this.geohash = geohash;
        this.coordinates = coordinates;
    }

    public V getMember() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Double getDistance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getGeohash() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoCoordinates getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoValue<V> toValue() {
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
