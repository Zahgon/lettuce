/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;
import java.util.Optional;
import static io.lettuce.core.protocol.CommandKeyword.*;

/**
 * Field arguments for GEOSHAPE fields in a RediSearch index.
 * <p>
 * Geoshape fields provide more advanced functionality than GEO fields. You can use them to represent locations as points but
 * also to define shapes and query the interactions between points and shapes (for example, to find all points that are
 * contained within an enclosing shape). You can also choose between geographical coordinates (on the surface of a sphere) or
 * standard Cartesian coordinates.
 *
 * @param <K> Key type
 * @see <a href=
 *      "https://redis.io/docs/latest/develop/interact/search-and-query/basic-constructs/field-and-type-options/#geoshape-fields">Geoshape
 *      Fields</a>
 * @since 6.8
 * @author Tihomir Mateev
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class GeoshapeFieldArgs<K> extends FieldArgs<K> {

    /**
     * Coordinate system for geoshape fields.
     */
    public enum CoordinateSystem {

        /**
         * Cartesian (planar) coordinates.
         */
        FLAT,
        /**
         * Spherical (geographical) coordinates. This is the default option.
         */
        SPHERICAL
    }

    private Optional<CoordinateSystem> coordinateSystem = Optional.empty();

    public static <K> Builder<K> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFieldType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<CoordinateSystem> getCoordinateSystem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void buildTypeSpecificArgs(CommandArgs<K, ?> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link GeoshapeFieldArgs}.
     *
     * @param <K> Key type
     */
    public static class Builder<K> extends FieldArgs.Builder<K, GeoshapeFieldArgs<K>, Builder<K>> {

        public Builder() {
            super(new GeoshapeFieldArgs<>());
        }

        public Builder<K> coordinateSystem(CoordinateSystem coordinateSystem) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K> flat() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K> spherical() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
