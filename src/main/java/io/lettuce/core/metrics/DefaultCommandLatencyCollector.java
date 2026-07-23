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

import static io.lettuce.core.internal.LettuceClassUtils.*;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.HdrHistogram.Histogram;
import org.LatencyUtils.LatencyStats;
import org.LatencyUtils.PauseDetector;
import org.LatencyUtils.PauseDetectorListener;
import org.LatencyUtils.SimplePauseDetector;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.metrics.CommandMetrics.CommandLatency;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ProtocolKeyword;
import io.netty.channel.local.LocalAddress;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Default implementation of a {@link CommandLatencyCollector} for command latencies.
 *
 * @author Mark Paluch
 * @author Bryce J. Fisher
 */
public class DefaultCommandLatencyCollector implements CommandLatencyCollector {

    private static final AtomicReferenceFieldUpdater<DefaultCommandLatencyCollector, PauseDetectorWrapper> PAUSE_DETECTOR_UPDATER = AtomicReferenceFieldUpdater.newUpdater(DefaultCommandLatencyCollector.class, PauseDetectorWrapper.class, "pauseDetectorWrapper");

    private static final boolean LATENCY_UTILS_AVAILABLE = isPresent("org.LatencyUtils.PauseDetector");

    private static final boolean HDR_UTILS_AVAILABLE = isPresent("org.HdrHistogram.Histogram");

    private static final PauseDetectorWrapper GLOBAL_PAUSE_DETECTOR = PauseDetectorWrapper.create();

    private static final PauseDetectorWrapper GLOBAL_NO_PAUSE_DETECTOR = PauseDetectorWrapper.noop();

    private static final long MIN_LATENCY = 1000;

    private static final long MAX_LATENCY = TimeUnit.MINUTES.toNanos(5);

    private final CommandLatencyCollectorOptions options;

    private final AtomicReference<Map<CommandLatencyId, Latencies>> latencyMetricsRef = new AtomicReference<>(createNewLatencyMap());

    // Updated via PAUSE_DETECTOR_UPDATER
    private volatile PauseDetectorWrapper pauseDetectorWrapper;

    private volatile boolean stopped;

    public DefaultCommandLatencyCollector(CommandLatencyCollectorOptions options) {
        LettuceAssert.notNull(options, "CommandLatencyCollectorOptions must not be null");
        this.options = options;
    }

    @Override
    public void recordCommandLatency(SocketAddress local, SocketAddress remote, ProtocolKeyword commandType, long firstResponseLatency, long completionLatency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CommandLatencyId createId(SocketAddress local, SocketAddress remote, ProtocolKeyword commandType) {
        return CommandLatencyId.create(options.localDistinction() ? local : LocalAddress.ANY, remote, commandType);
    }

    private long rangify(long latency) {
        return Math.max(MIN_LATENCY, Math.min(MAX_LATENCY, latency));
    }

    @Override
    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<CommandLatencyId, CommandMetrics> retrieveMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<CommandLatencyId, CommandMetrics> getMetrics(Map<CommandLatencyId, Latencies> latencyMetrics) {
        Map<CommandLatencyId, CommandMetrics> result = new TreeMap<>();
        for (Map.Entry<CommandLatencyId, Latencies> entry : latencyMetrics.entrySet()) {
            Latencies latencies = entry.getValue();
            Histogram firstResponse = latencies.getFirstResponseHistogram();
            Histogram completion = latencies.getCompletionHistogram();
            if (firstResponse.getTotalCount() == 0 && completion.getTotalCount() == 0) {
                continue;
            }
            CommandLatency firstResponseLatency = getMetric(firstResponse);
            CommandLatency completionLatency = getMetric(completion);
            CommandMetrics metrics = new CommandMetrics(firstResponse.getTotalCount(), options.targetUnit(), firstResponseLatency, completionLatency);
            result.put(entry.getKey(), metrics);
        }
        return result;
    }

    private CommandLatency getMetric(Histogram histogram) {
        Map<Double, Long> percentiles = getPercentiles(histogram);
        TimeUnit timeUnit = options.targetUnit();
        return new CommandLatency(timeUnit.convert(histogram.getMinValue(), TimeUnit.NANOSECONDS), timeUnit.convert(histogram.getMaxValue(), TimeUnit.NANOSECONDS), percentiles);
    }

    private Map<Double, Long> getPercentiles(Histogram histogram) {
        Map<Double, Long> percentiles = new TreeMap<>();
        for (double targetPercentile : options.targetPercentiles()) {
            percentiles.put(targetPercentile, options.targetUnit().convert(histogram.getValueAtPercentile(targetPercentile), TimeUnit.NANOSECONDS));
        }
        return percentiles;
    }

    public static boolean isAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ConcurrentHashMap<CommandLatencyId, Latencies> createNewLatencyMap() {
        return new ConcurrentHashMap<>(CommandType.values().length);
    }

    public static CommandLatencyCollector disabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class Latencies {

        private final LatencyStats firstResponse;

        private final LatencyStats completion;

        Latencies(PauseDetector pauseDetector) {
            firstResponse = LatencyStats.Builder.create().pauseDetector(pauseDetector).build();
            completion = LatencyStats.Builder.create().pauseDetector(pauseDetector).build();
        }

        public Histogram getFirstResponseHistogram() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Histogram getCompletionHistogram() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void stop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class CummulativeLatencies extends Latencies {

        private final Histogram firstResponse;

        private final Histogram completion;

        CummulativeLatencies(PauseDetector pauseDetector) {
            super(pauseDetector);
            firstResponse = super.firstResponse.getIntervalHistogram();
            completion = super.completion.getIntervalHistogram();
        }

        @Override
        public Histogram getFirstResponseHistogram() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Histogram getCompletionHistogram() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * No-operation {@link PauseDetector} implementation.
     */
    static class NoPauseDetector extends PauseDetector {

        protected static final NoPauseDetector INSTANCE = new NoPauseDetector();

        private NoPauseDetector() {
            super();
            super.shutdown();
        }

        @Override
        protected void notifyListeners(long pauseLengthNsec, long pauseEndTimeNsec) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void addListener(PauseDetectorListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void addListener(PauseDetectorListener listener, boolean isHighPriority) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void removeListener(PauseDetectorListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void shutdown() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * No-op implementation of {@link PauseDetectorWrapper}.
     */
    enum NoOpPauseDetectorWrapper implements PauseDetectorWrapper {

        INSTANCE;

        @Override
        public void retain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void release() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getPauseDetector() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Wrapper for initialization of {@link PauseDetector}. Encapsulates absence of LatencyUtils.
     */
    interface PauseDetectorWrapper {

        static PauseDetectorWrapper create() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static PauseDetectorWrapper noop() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Retain reference to {@link PauseDetectorWrapper} and increment reference counter.
         */
        void retain();

        /**
         * Release reference to {@link PauseDetectorWrapper} and decrement reference counter.
         */
        void release();

        /**
         * Obtain the current {@link PauseDetector}. Requires a call to {@link #retain()} first. Using {@code Object} to avoid
         * static code paths to optional libraries.
         */
        Object getPauseDetector();
    }

    /**
     * Reference-counted wrapper for {@link PauseDetector} instances.
     */
    static class DefaultPauseDetectorWrapper implements PauseDetectorWrapper {

        private static final AtomicLong instanceCounter = new AtomicLong();

        private final AtomicLong counter = new AtomicLong();

        private final Lock lock = new ReentrantLock();

        private volatile PauseDetector pauseDetector;

        private volatile Thread shutdownHook;

        @Override
        public PauseDetector getPauseDetector() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void retain() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void release() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
