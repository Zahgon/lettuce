/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.vector;

/**
 * Represents metadata and internal details about a Redis vector set.
 * <p>
 * This class encapsulates information returned by the Redis VINFO command, including size, dimensions, quantization type, and
 * graph structure parameters of a vector set.
 * <p>
 * Vector sets are a Redis data type designed for storing and searching high-dimensional vectors. They support approximate
 * nearest neighbor search using the HNSW (Hierarchical Navigable Small World) algorithm.
 * <p>
 * The metadata provides insights into the configuration and state of a vector set, which can be useful for monitoring,
 * debugging, and understanding the performance characteristics of vector operations.
 *
 * @author Tihomir Mateev
 * @since 6.7
 * @see <a href="https://redis.io/docs/latest/commands/vinfo/">Redis Documentation: VINFO</a>
 * @see <a href="https://redis.io/docs/latest/develop/data-types/vector-sets/">Redis Documentation: Vector Sets</a>
 */
public class VectorMetadata {

    private Integer dimensionality;

    private QuantizationType type;

    private Integer size;

    private Integer maxNodeUid;

    private Integer vSetUid;

    private Integer maxNodes;

    private Integer projectionInputDim;

    private Integer attributesCount;

    private Integer maxLevel;

    /**
     * Creates a new empty {@link VectorMetadata} instance.
     * <p>
     * This constructor creates an empty metadata object. The fields will be populated when the object is used to parse the
     * response from a Redis VINFO command.
     */
    public VectorMetadata() {
        // Default constructor
    }

    public Integer getDimensionality() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QuantizationType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxNodeUid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getvSetUid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxNodes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getProjectionInputDim() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getAttributesCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDimensionality(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setType(QuantizationType value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSize(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxNodeUid(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setvSetUid(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxNodes(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProjectionInputDim(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAttributesCount(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMaxLevel(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
