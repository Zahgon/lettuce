package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;

/**
 * Utility to create {@link GeoPredicate} and {@link GeoRef} objects to be used with {@code GEOSEARCH}.
 *
 * @author Mark Paluch
 * @since 6.1
 */
public final class GeoSearch {

    // TODO: Should be V
    public static <K> GeoRef<K> fromMember(K member) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K> GeoRef<K> fromCoordinates(double longitude, double latitude) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeoPredicate byRadius(double distance, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GeoPredicate byBox(double width, double height, GeoArgs.Unit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Geo reference specifying a search starting point.
     *
     * @param <K>
     */
    public interface GeoRef<K> extends CompositeArgument {
    }

    static class FromMember<K> implements GeoRef<K> {

        final K member;

        public FromMember(K member) {
            this.member = member;
        }

        @Override
        @SuppressWarnings("unchecked")
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class FromCoordinates implements GeoRef<Object> {

        final double longitude, latitude;

        public FromCoordinates(double longitude, double latitude) {
            this.longitude = longitude;
            this.latitude = latitude;
        }

        @Override
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Geo predicate specifying a search scope.
     */
    public interface GeoPredicate extends CompositeArgument {
    }

    static class Radius implements GeoPredicate {

        final double distance;

        final GeoArgs.Unit unit;

        public Radius(double distance, GeoArgs.Unit unit) {
            this.distance = distance;
            this.unit = unit;
        }

        @Override
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Box implements GeoPredicate {

        final double width, height;

        final GeoArgs.Unit unit;

        public Box(double width, double height, GeoArgs.Unit unit) {
            this.width = width;
            this.height = height;
            this.unit = unit;
        }

        @Override
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
