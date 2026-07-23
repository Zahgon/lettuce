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
package io.lettuce.core.resource;

import java.time.Duration;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Base class for delays and factory class to create particular instances. {@link Delay} can be subclassed to create custom
 * delay implementations based on attempts. Attempts start with {@code 1}.
 * <p>
 * Delays are usually stateless instances that can be shared amongst multiple users (such as connections). Stateful
 * {@link Delay} implementations must implement {@link StatefulDelay} to reset their internal state after the delay is not
 * required anymore.
 *
 * @author Mark Paluch
 * @author Jongyeol Choi
 * @since 4.2
 * @see StatefulDelay
 */
public abstract class Delay {

    private static Duration DEFAULT_LOWER_BOUND = Duration.ZERO;

    private static Duration DEFAULT_UPPER_BOUND = Duration.ofSeconds(30);

    private static int DEFAULT_POWER_OF = 2;

    private static TimeUnit DEFAULT_TIMEUNIT = TimeUnit.MILLISECONDS;

    /**
     * Interface to be implemented by stateful {@link Delay}s. Stateful delays can get reset once a condition (such as
     * successful reconnect) is met. Stateful delays should not be shared by multiple connections but each connection should use
     * its own instance.
     *
     * @see Supplier
     * @see io.lettuce.core.resource.DefaultClientResources.Builder#reconnectDelay(Supplier)
     */
    public interface StatefulDelay {

        /**
         * Reset this delay state. Resetting prepares a stateful delay for its next usage.
         */
        void reset();
    }

    /**
     * Creates a new {@link Delay}.
     */
    protected Delay() {
    }

    /**
     * Calculate a specific delay based on the attempt.
     *
     * This method is to be implemented by the implementations and depending on the params that were set during construction
     * time.
     *
     * @param attempt the attempt to calculate the delay from.
     * @return the calculated delay.
     */
    public abstract Duration createDelay(long attempt);

    public static Delay constant(Duration delay) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a new {@link ConstantDelay}.
     *
     * @param delay the delay, must be greater or equal to 0
     * @param timeUnit the unit of the delay.
     * @return a created {@link ConstantDelay}.
     * @deprecated since 5.0, use {@link #constant(Duration)}
     */
    @Deprecated
    public static Delay constant(int delay, TimeUnit timeUnit) {
        LettuceAssert.notNull(timeUnit, "TimeUnit must not be null");
        return constant(Duration.ofNanos(timeUnit.toNanos(delay)));
    }

    public static Delay exponential() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Delay exponential(Duration lower, Duration upper, int powersOf, TimeUnit targetTimeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Delay exponential(long lower, long upper, TimeUnit unit, int powersOf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Delay equalJitter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Delay equalJitter(Duration lower, Duration upper, long base, TimeUnit targetTimeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Delay equalJitter(long lower, long upper, long base, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Delay fullJitter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Delay fullJitter(Duration lower, Duration upper, long base, TimeUnit targetTimeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Delay fullJitter(long lower, long upper, long base, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Supplier<Delay> decorrelatedJitter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Supplier<Delay> decorrelatedJitter(Duration lower, Duration upper, long base, TimeUnit targetTimeUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Supplier<Delay> decorrelatedJitter(long lower, long upper, long base, TimeUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static long randomBetween(long min, long max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Duration applyBounds(Duration calculatedValue, Duration lower, Duration upper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
