/*
 * Copyright 2017-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 *
 * This file contains contributions from third-party contributors
 * licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.lettuce.core.support;

/**
 * Configuration for asynchronous pooling using {@link BoundedAsyncPool}. Instances can be created through a {@link #builder()}.
 *
 * @author Mark Paluch
 * @since 5.1
 * @see BoundedAsyncPool
 */
public class BoundedPoolConfig extends BasePoolConfig {

    /**
     * The default value for the {@code maxTotal} configuration attribute.
     */
    public static final int DEFAULT_MAX_TOTAL = 8;

    /**
     * The default value for the {@code maxIdle} configuration attribute.
     */
    public static final int DEFAULT_MAX_IDLE = 8;

    /**
     * The default value for the {@code minIdle} configuration attribute.
     */
    public static final int DEFAULT_MIN_IDLE = 0;

    private final int maxTotal;

    private final int maxIdle;

    private final int minIdle;

    protected BoundedPoolConfig(boolean testOnCreate, boolean testOnAcquire, boolean testOnRelease, int maxTotal, int maxIdle, int minIdle) {
        super(testOnCreate, testOnAcquire, testOnRelease);
        this.maxTotal = maxTotal;
        this.maxIdle = maxIdle;
        this.minIdle = minIdle;
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BoundedPoolConfig create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxTotal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxIdle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMinIdle() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link BoundedPoolConfig}.
     */
    public static class Builder extends BasePoolConfig.Builder {

        private int maxTotal = DEFAULT_MAX_TOTAL;

        private int maxIdle = DEFAULT_MAX_IDLE;

        private int minIdle = DEFAULT_MIN_IDLE;

        protected Builder() {
        }

        @Override
        public Builder testOnCreate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder testOnCreate(boolean testOnCreate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder testOnAcquire() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder testOnAcquire(boolean testOnAcquire) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder testOnRelease() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder testOnRelease(boolean testOnRelease) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxTotal(int maxTotal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxIdle(int maxIdle) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder minIdle(int minIdle) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BoundedPoolConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
