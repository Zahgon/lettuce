/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments;

import io.lettuce.core.protocol.CommandArgs;

/**
 * Field arguments for NUMERIC fields in a RediSearch index.
 * <p>
 * Numeric fields are used to store non-textual, countable values. They can hold integer or floating-point values. Numeric
 * fields are sortable, meaning you can perform range-based queries and retrieve documents based on specific numeric conditions.
 * For example, you can search for documents with a price between a certain range or retrieve documents with a specific rating
 * value.
 *
 * @param <K> Key type
 * @see <a href=
 *      "https://redis.io/docs/latest/develop/interact/search-and-query/basic-constructs/field-and-type-options/#numeric-fields">Numeric
 *      Fields</a>
 * @since 6.8
 * @author Tihomir Mateev
 */
public class NumericFieldArgs<K> extends FieldArgs<K> {

    public static <K> Builder<K> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getFieldType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void buildTypeSpecificArgs(CommandArgs<K, ?> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link NumericFieldArgs}.
     *
     * @param <K> Key type
     */
    public static class Builder<K> extends FieldArgs.Builder<K, NumericFieldArgs<K>, Builder<K>> {

        public Builder() {
            super(new NumericFieldArgs<>());
        }
    }
}
