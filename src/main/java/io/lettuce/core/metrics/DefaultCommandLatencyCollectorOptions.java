/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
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
package io.lettuce.core.metrics;

import java.util.concurrent.TimeUnit;
import io.lettuce.core.internal.LettuceAssert;

/**
 * The default implementation of {@link CommandLatencyCollectorOptions}.
 *
 * @author Mark Paluch
 */
public class DefaultCommandLatencyCollectorOptions implements CommandLatencyCollectorOptions {

    public static final TimeUnit DEFAULT_TARGET_UNIT = TimeUnit.MICROSECONDS;

    public static final double[] DEFAULT_TARGET_PERCENTILES = new double[] { 50.0, 90.0, 95.0, 99.0, 99.9 };

    public static final boolean DEFAULT_RESET_LATENCIES_AFTER_EVENT = true;

    public static final boolean DEFAULT_LOCAL_DISTINCTION = false;

    public static final boolean DEFAULT_ENABLED = true;

    public static final boolean DEFAULT_USE_NO_PAUSE_DETECTOR = false;

    private static final DefaultCommandLatencyCollectorOptions DISABLED = builder().disable().build();

    private final TimeUnit targetUnit;

    private final double[] targetPercentiles;

    private final boolean resetLatenciesAfterEvent;

    private final boolean localDistinction;

    private final boolean enabled;

    private final boolean usePauseDetector;

    private final Builder builder;

    protected DefaultCommandLatencyCollectorOptions(Builder builder) {
        this.targetUnit = builder.targetUnit;
        this.targetPercentiles = builder.targetPercentiles;
        this.resetLatenciesAfterEvent = builder.resetLatenciesAfterEvent;
        this.localDistinction = builder.localDistinction;
        this.enabled = builder.enabled;
        this.usePauseDetector = builder.usePauseDetector;
        this.builder = builder;
    }

    public static DefaultCommandLatencyCollectorOptions create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultCommandLatencyCollectorOptions disabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DefaultCommandLatencyCollectorOptions.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DefaultCommandLatencyCollectorOptions.Builder mutate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link DefaultCommandLatencyCollectorOptions}.
     */
    public static class Builder implements CommandLatencyCollectorOptions.Builder {

        private TimeUnit targetUnit = DEFAULT_TARGET_UNIT;

        private double[] targetPercentiles = DEFAULT_TARGET_PERCENTILES;

        private boolean resetLatenciesAfterEvent = DEFAULT_RESET_LATENCIES_AFTER_EVENT;

        private boolean localDistinction = DEFAULT_LOCAL_DISTINCTION;

        private boolean enabled = DEFAULT_ENABLED;

        private boolean usePauseDetector = DEFAULT_USE_NO_PAUSE_DETECTOR;

        private Builder() {
        }

        @Override
        public Builder disable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder enable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder usePauseDetector() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder useNoPauseDetector() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder targetUnit(TimeUnit targetUnit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder targetPercentiles(double[] targetPercentiles) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder resetLatenciesAfterEvent(boolean resetLatenciesAfterEvent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder localDistinction(boolean localDistinction) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public DefaultCommandLatencyCollectorOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public TimeUnit targetUnit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double[] targetPercentiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean resetLatenciesAfterEvent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean localDistinction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean usePauseDetector() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
