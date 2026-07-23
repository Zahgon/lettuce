/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments.hybrid;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.CommandType;

/**
 * Arguments for the VSIM clause in FT.HYBRID command. Configures vector similarity search including field, vector data, search
 * method (KNN or RANGE), filters, and score aliasing.
 *
 * @param <K> Key type
 * @param <V> Value type
 * @author Aleksandar Todorov
 * @since 7.2
 * @see VectorSearchMethod
 * @see Knn
 * @see Range
 */
@Experimental
public class HybridVectorArgs<K, V> {

    private final K fieldName;

    private final V vectorData;

    private final VectorSearchMethod method;

    private final List<String> filters;

    private final K scoreAlias;

    private HybridVectorArgs(Builder<K, V> builder) {
        this.fieldName = builder.fieldName;
        this.vectorData = builder.vectorData;
        this.method = builder.method;
        this.filters = new ArrayList<>(builder.filters);
        this.scoreAlias = builder.scoreAlias;
    }

    public static <K, V> Builder<K, V> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public K getFieldName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getVectorData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<VectorSearchMethod> getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getFilters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<K> getScoreAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder<K, V> {

        private K fieldName;

        private V vectorData;

        private VectorSearchMethod method;

        private final List<String> filters = new ArrayList<>();

        private K scoreAlias;

        public Builder<K, V> field(K fieldName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> vector(V vectorData) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> method(VectorSearchMethod method) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> filter(String expression) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> scoreAlias(K alias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public HybridVectorArgs<K, V> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Interface for vector search methods used in VSIM clause.
     * <p>
     * Defines how vector similarity search is performed - either by finding K nearest neighbors (KNN) or by finding all vectors
     * within a certain distance range.
     * </p>
     */
    public interface VectorSearchMethod {

        /**
         * Build the method arguments into the command.
         *
         * @param args command arguments
         * @param <K> key type
         * @param <V> value type
         */
        <K, V> void build(CommandArgs<K, V> args);
    }

    /**
     * KNN (K-Nearest Neighbors) search method implementation.
     * <p>
     * Finds the K most similar vectors to the query vector. This is the default and most common vector search method.
     * </p>
     */
    public static class Knn implements VectorSearchMethod {

        private final int k;

        private Integer efRuntime;

        /**
         * Creates a new KNN search method.
         *
         * @param k number of nearest neighbors to return
         */
        private Knn(int k) {
            LettuceAssert.isTrue(k > 0, "K must be positive");
            this.k = k;
        }

        public static Knn of(int k) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Knn efRuntime(int efRuntime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Range-based search method implementation.
     * <p>
     * Finds all vectors within a specified distance radius from the query vector.
     * </p>
     */
    public static class Range implements VectorSearchMethod {

        private final double radius;

        private Double epsilon;

        /**
         * Creates a new Range search method.
         *
         * @param radius maximum distance from query vector
         */
        private Range(double radius) {
            LettuceAssert.isTrue(radius > 0, "Radius must be positive");
            this.radius = radius;
        }

        public static Range of(double radius) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Range epsilon(double epsilon) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
