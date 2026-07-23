/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import java.time.Duration;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/hotkeys">HOTKEYS START</a> command. Static import the
 * methods from {@link Builder} and chain the method calls: {@code metrics(Metric.CPU, Metric.NET).count(20)}.
 * <p>
 * {@link HotkeysArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Aleksandar Todorov
 * @since 7.4
 */
@Experimental
public class HotkeysArgs implements CompositeArgument {

    /**
     * Metrics to track for hotkeys.
     */
    public enum Metric {

        CPU(CommandKeyword.CPU), NET(CommandKeyword.NET);

        private final CommandKeyword keyword;

        Metric(CommandKeyword keyword) {
            this.keyword = keyword;
        }

        public CommandKeyword getKeyword() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Minimum value for COUNT option.
     */
    public static final int COUNT_MIN = 10;

    /**
     * Maximum value for COUNT option.
     */
    public static final int COUNT_MAX = 64;

    /**
     * Minimum value for DURATION option (seconds). 0 means no auto-stop.
     */
    public static final long DURATION_MIN = 0;

    /**
     * Minimum value for SAMPLE option.
     */
    public static final int SAMPLE_MIN = 1;

    /**
     * Minimum slot number (inclusive).
     */
    public static final int SLOT_MIN = 0;

    /**
     * Maximum slot number (inclusive).
     */
    public static final int SLOT_MAX = 16383;

    /**
     * Maximum number of slots that can be specified.
     */
    public static final int SLOTS_MAX_COUNT = 16384;

    private Set<Metric> metrics;

    private Integer count;

    private Long duration;

    private Integer sample;

    private List<Integer> slots;

    /**
     * Builder entry points for {@link HotkeysArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static HotkeysArgs metrics(Metric... metrics) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static HotkeysArgs count(int count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static HotkeysArgs duration(long duration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static HotkeysArgs duration(Duration duration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static HotkeysArgs sample(int ratio) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static HotkeysArgs slots(int... slots) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public HotkeysArgs metrics(Metric... metrics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HotkeysArgs count(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HotkeysArgs duration(long duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HotkeysArgs duration(Duration duration) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HotkeysArgs sample(int ratio) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HotkeysArgs slots(int... slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
