package io.lettuce.core;

import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import io.lettuce.core.internal.LettuceAssert;

/**
 * A Geo value extension to {@link Value}.
 *
 * @param <V> Value type.
 * @author Mark Paluch
 * @since 6.1
 */
public class GeoValue<V> extends Value<V> {

    private final GeoCoordinates coordinates;

    /**
     * Serializable constructor.
     */
    protected GeoValue() {
        super(null);
        this.coordinates = null;
    }

    private GeoValue(GeoCoordinates coordinates, V value) {
        super(value);
        this.coordinates = coordinates;
    }

    public static <T extends V, V> Value<V> from(GeoCoordinates coordinates, Optional<T> optional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends V, V> Value<V> fromNullable(GeoCoordinates coordinates, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends V, V> GeoValue<V> just(double longitude, double latitude, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends V, V> GeoValue<V> just(GeoCoordinates coordinates, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoCoordinates getCoordinates() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLongitude() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLatitude() {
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

    @SuppressWarnings("unchecked")
    public <R> GeoValue<R> map(Function<? super V, ? extends R> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GeoValue<V> mapCoordinates(Function<? super GeoCoordinates, ? extends GeoCoordinates> mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
