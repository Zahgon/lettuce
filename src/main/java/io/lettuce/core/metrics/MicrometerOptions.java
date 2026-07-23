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

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.RedisCommand;
import io.micrometer.core.instrument.Tags;

/**
 * Configuration options for {@link MicrometerCommandLatencyRecorder}.
 *
 * @author Steven Sheehy
 * @author Mark Paluch
 * @author André Tibola
 * @since 6.1
 */
public class MicrometerOptions {

    public static final boolean DEFAULT_ENABLED = true;

    public static final boolean DEFAULT_HISTOGRAM = false;

    public static final boolean DEFAULT_LOCAL_DISTINCTION = false;

    public static final Duration DEFAULT_MAX_LATENCY = Duration.ofMinutes(5L);

    public static final Duration DEFAULT_MIN_LATENCY = Duration.ofMillis(1L);

    public static final double[] DEFAULT_TARGET_PERCENTILES = new double[] { 0.50, 0.90, 0.95, 0.99, 0.999 };

    private static final MicrometerOptions DISABLED = builder().disable().build();

    private final Builder builder;

    private final boolean enabled;

    private final boolean histogram;

    private final boolean localDistinction;

    private final Duration maxLatency;

    private final Duration minLatency;

    private final Predicate<RedisCommand<?, ?, ?>> metricsFilter;

    private final Tags tags;

    private final double[] targetPercentiles;

    protected MicrometerOptions(Builder builder) {
        this.builder = builder;
        this.enabled = builder.enabled;
        this.histogram = builder.histogram;
        this.localDistinction = builder.localDistinction;
        this.metricsFilter = builder.metricsFilter;
        this.maxLatency = builder.maxLatency;
        this.minLatency = builder.minLatency;
        this.tags = builder.tags;
        this.targetPercentiles = builder.targetPercentiles;
    }

    public static MicrometerOptions create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MicrometerOptions disabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MicrometerOptions.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MicrometerOptions.Builder mutate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link MicrometerOptions}.
     */
    public static class Builder {

        private boolean enabled = DEFAULT_ENABLED;

        private boolean histogram = DEFAULT_HISTOGRAM;

        private boolean localDistinction = DEFAULT_LOCAL_DISTINCTION;

        private Predicate<RedisCommand<?, ?, ?>> metricsFilter = command -> true;

        private Duration maxLatency = DEFAULT_MAX_LATENCY;

        private Duration minLatency = DEFAULT_MIN_LATENCY;

        private Tags tags = Tags.empty();

        private double[] targetPercentiles = DEFAULT_TARGET_PERCENTILES;

        private Builder() {
        }

        public Builder disable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder enable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder histogram(boolean histogram) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder localDistinction(boolean localDistinction) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder enabledCommands(CommandType... commands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder metricsFilter(Predicate<RedisCommand<?, ?, ?>> filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxLatency(Duration maxLatency) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder minLatency(Duration minLatency) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tags(Tags tags) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder targetPercentiles(double[] targetPercentiles) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MicrometerOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isHistogram() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean localDistinction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Predicate<RedisCommand<?, ?, ?>> getMetricsFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration maxLatency() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration minLatency() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Tags tags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] targetPercentiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
