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
 * Base class for field arguments in a RediSearch index.
 * <p>
 * This class contains common options shared by all field types. Specific field types should extend this class and add their
 * type-specific options.
 *
 * @param <K> Key type
 * @see <a href= "https://redis.io/docs/latest/develop/interact/search-and-query/basic-constructs/field-and-type-options/">Field
 *      and type options</a>
 * @since 6.8
 * @author Tihomir Mateev
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public abstract class FieldArgs<K> {

    // Common field properties
    protected K name;

    protected Optional<K> as = Optional.empty();

    protected boolean sortable;

    protected boolean unNormalizedForm;

    protected boolean noIndex;

    protected boolean indexEmpty;

    protected boolean indexMissing;

    /**
     * Returns the field type. Subclasses must implement this method.
     *
     * @return the field type
     */
    public abstract String getFieldType();

    public K getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<K> getAs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSortable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUnNormalizedForm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNoIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIndexEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIndexMissing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void build(CommandArgs<K, ?> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add type-specific arguments to the command. Subclasses should override this method to add their specific arguments.
     *
     * @param args the command arguments to modify
     */
    protected abstract void buildTypeSpecificArgs(CommandArgs<K, ?> args);

    /**
     * Base builder for field arguments.
     *
     * @param <K> Key type
     * @param <T> The concrete field args type
     * @param <B> The concrete builder type
     */
    public abstract static class Builder<K, T extends FieldArgs<K>, B extends Builder<K, T, B>> {

        protected final T instance;

        /**
         * Constructor for subclasses.
         *
         * @param instance the field args instance to build
         */
        protected Builder(T instance) {
            this.instance = instance;
        }

        @SuppressWarnings("unchecked")
        protected B self() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B name(K name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B as(K as) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B sortable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B unNormalizedForm() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B noIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B indexEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public B indexMissing() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
