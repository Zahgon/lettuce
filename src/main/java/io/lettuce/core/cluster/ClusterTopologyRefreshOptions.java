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
package io.lettuce.core.cluster;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Options to control the Cluster topology refreshing of {@link RedisClusterClient}.
 *
 * @author Mark Paluch
 * @author Tihomir Mateev
 * @since 4.2
 */
public class ClusterTopologyRefreshOptions {

    /**
     * Since Lettuce 7.0 all adaptive triggers are enabled by default
     */
    public static final Set<RefreshTrigger> DEFAULT_ADAPTIVE_REFRESH_TRIGGERS = EnumSet.allOf(RefreshTrigger.class);

    /**
     * Since Lettuce 7.0 the default adaptive refresh timeout is 5 seconds
     */
    public static final long DEFAULT_ADAPTIVE_REFRESH_TIMEOUT = 5;

    @Deprecated
    public static final TimeUnit DEFAULT_ADAPTIVE_REFRESH_TIMEOUT_UNIT = TimeUnit.SECONDS;

    public static final Duration DEFAULT_ADAPTIVE_REFRESH_TIMEOUT_DURATION = Duration.ofSeconds(DEFAULT_ADAPTIVE_REFRESH_TIMEOUT);

    public static final boolean DEFAULT_CLOSE_STALE_CONNECTIONS = true;

    public static final boolean DEFAULT_DYNAMIC_REFRESH_SOURCES = true;

    public static final boolean DEFAULT_PERIODIC_REFRESH_ENABLED = false;

    public static final long DEFAULT_REFRESH_PERIOD = 60;

    @Deprecated
    public static final TimeUnit DEFAULT_REFRESH_PERIOD_UNIT = TimeUnit.SECONDS;

    public static final Duration DEFAULT_REFRESH_PERIOD_DURATION = Duration.ofSeconds(DEFAULT_REFRESH_PERIOD);

    public static final int DEFAULT_REFRESH_TRIGGERS_RECONNECT_ATTEMPTS = 5;

    private final Set<RefreshTrigger> adaptiveRefreshTriggers;

    private final Duration adaptiveRefreshTimeout;

    private final boolean closeStaleConnections;

    private final boolean dynamicRefreshSources;

    private final boolean periodicRefreshEnabled;

    private final Duration refreshPeriod;

    private final int refreshTriggersReconnectAttempts;

    protected ClusterTopologyRefreshOptions(Builder builder) {
        this.adaptiveRefreshTriggers = Collections.unmodifiableSet(new HashSet<>(builder.adaptiveRefreshTriggers));
        this.adaptiveRefreshTimeout = builder.adaptiveRefreshTimeout;
        this.closeStaleConnections = builder.closeStaleConnections;
        this.dynamicRefreshSources = builder.dynamicRefreshSources;
        this.periodicRefreshEnabled = builder.periodicRefreshEnabled;
        this.refreshPeriod = builder.refreshPeriod;
        this.refreshTriggersReconnectAttempts = builder.refreshTriggersReconnectAttempts;
    }

    protected ClusterTopologyRefreshOptions(ClusterTopologyRefreshOptions original) {
        this.adaptiveRefreshTriggers = Collections.unmodifiableSet(new HashSet<>(original.adaptiveRefreshTriggers));
        this.adaptiveRefreshTimeout = original.adaptiveRefreshTimeout;
        this.closeStaleConnections = original.closeStaleConnections;
        this.dynamicRefreshSources = original.dynamicRefreshSources;
        this.periodicRefreshEnabled = original.periodicRefreshEnabled;
        this.refreshPeriod = original.refreshPeriod;
        this.refreshTriggersReconnectAttempts = original.refreshTriggersReconnectAttempts;
    }

    public static ClusterTopologyRefreshOptions copyOf(ClusterTopologyRefreshOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClusterTopologyRefreshOptions.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClusterTopologyRefreshOptions create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClusterTopologyRefreshOptions enabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link ClusterTopologyRefreshOptions}.
     */
    public static class Builder {

        private final Set<RefreshTrigger> adaptiveRefreshTriggers = new HashSet<>(DEFAULT_ADAPTIVE_REFRESH_TRIGGERS);

        private Duration adaptiveRefreshTimeout = DEFAULT_ADAPTIVE_REFRESH_TIMEOUT_DURATION;

        private boolean closeStaleConnections = DEFAULT_CLOSE_STALE_CONNECTIONS;

        private boolean dynamicRefreshSources = DEFAULT_DYNAMIC_REFRESH_SOURCES;

        private boolean periodicRefreshEnabled = DEFAULT_PERIODIC_REFRESH_ENABLED;

        private Duration refreshPeriod = DEFAULT_REFRESH_PERIOD_DURATION;

        private int refreshTriggersReconnectAttempts = DEFAULT_REFRESH_TRIGGERS_RECONNECT_ATTEMPTS;

        private Builder() {
        }

        /**
         * Enables adaptive topology refreshing using one or more {@link RefreshTrigger triggers}. Adaptive refresh triggers
         * initiate topology view updates based on events happened during Redis Cluster operations. Adaptive triggers lead to an
         * immediate topology refresh. Adaptive triggered refreshes are rate-limited using a timeout since events can happen on
         * a large scale. Adaptive refresh triggers are all enabled by default. See also
         * {@link #adaptiveRefreshTriggersTimeout(long, TimeUnit)} and {@link RefreshTrigger}.
         *
         * @param refreshTrigger one or more {@link RefreshTrigger} to enabled
         * @return {@code this}
         * @deprecated Starting from 7.0, this method has no effect as all adaptive triggers are enabled by default.
         * @see #disableAllAdaptiveRefreshTriggers()
         * @see #disableAdaptiveRefreshTrigger(RefreshTrigger...)
         */
        @Deprecated
        public Builder enableAdaptiveRefreshTrigger(RefreshTrigger... refreshTrigger) {
            LettuceAssert.notNull(refreshTrigger, "RefreshTriggers must not be null");
            LettuceAssert.noNullElements(refreshTrigger, "RefreshTriggers must not contain null elements");
            LettuceAssert.notEmpty(refreshTrigger, "RefreshTriggers must contain at least one element");
            adaptiveRefreshTriggers.addAll(Arrays.asList(refreshTrigger));
            return this;
        }

        /**
         * Enables adaptive topology refreshing using all {@link RefreshTrigger triggers}. Adaptive refresh triggers initiate
         * topology view updates based on events happened during Redis Cluster operations. Adaptive triggers lead to an
         * immediate topology refresh. Adaptive triggered refreshes are rate-limited using a timeout since events can happen on
         * a large scale. Adaptive refresh triggers are all enabled by default. See also
         * {@link #adaptiveRefreshTriggersTimeout(long, TimeUnit)} and {@link RefreshTrigger}.
         *
         * @return {@code this}
         * @deprecated Starting from 7.0, this method has no effect as all adaptive triggers are enabled by default.
         * @see #disableAllAdaptiveRefreshTriggers()
         * @see #disableAdaptiveRefreshTrigger(RefreshTrigger...)
         */
        @Deprecated
        public Builder enableAllAdaptiveRefreshTriggers() {
            adaptiveRefreshTriggers.addAll(EnumSet.allOf(RefreshTrigger.class));
            return this;
        }

        public Builder disableAdaptiveRefreshTrigger(RefreshTrigger... refreshTrigger) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder disableAllAdaptiveRefreshTriggers() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder adaptiveRefreshTriggersTimeout(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Set the timeout for adaptive topology updates. This timeout is to rate-limit topology updates initiated by refresh
         * triggers to one topology refresh per timeout. Defaults to {@literal 30 SECONDS}. See {@link #DEFAULT_REFRESH_PERIOD}
         * and {@link #DEFAULT_REFRESH_PERIOD_UNIT}.
         *
         * @param timeout timeout for rate-limit adaptive topology updates
         * @param unit unit for {@code timeout}
         * @return {@code this}
         * @deprecated since 5.0, use {@link #adaptiveRefreshTriggersTimeout(Duration)}.
         */
        @Deprecated
        public Builder adaptiveRefreshTriggersTimeout(long timeout, TimeUnit unit) {
            LettuceAssert.isTrue(timeout > 0, "Triggers timeout must be greater 0");
            LettuceAssert.notNull(unit, "TimeUnit must not be null");
            return adaptiveRefreshTriggersTimeout(Duration.ofNanos(unit.toNanos(timeout)));
        }

        public Builder closeStaleConnections(boolean closeStaleConnections) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder dynamicRefreshSources(boolean dynamicRefreshSources) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder enablePeriodicRefresh() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder enablePeriodicRefresh(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder enablePeriodicRefresh(Duration refreshPeriod) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Enables periodic refresh and sets the refresh period. Defaults to {@literal 60 SECONDS}. See
         * {@link #DEFAULT_REFRESH_PERIOD} and {@link #DEFAULT_REFRESH_PERIOD_UNIT}. This method is a shortcut for
         * {@link #refreshPeriod(long, TimeUnit)} and {@link #enablePeriodicRefresh()}.
         *
         * @param refreshPeriod period for triggering topology updates, must be greater {@literal 0}
         * @param refreshPeriodUnit unit for {@code refreshPeriod}, must not be {@code null}
         * @return {@code this}
         * @deprecated since 5.0, use {@link #enablePeriodicRefresh(Duration)}.
         */
        @Deprecated
        public Builder enablePeriodicRefresh(long refreshPeriod, TimeUnit refreshPeriodUnit) {
            return refreshPeriod(refreshPeriod, refreshPeriodUnit).enablePeriodicRefresh();
        }

        public Builder refreshPeriod(Duration refreshPeriod) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Set the refresh period. Defaults to {@literal 60 SECONDS}. See {@link #DEFAULT_REFRESH_PERIOD} and
         * {@link #DEFAULT_REFRESH_PERIOD_UNIT}.
         *
         * @param refreshPeriod period for triggering topology updates, must be greater {@literal 0}
         * @param refreshPeriodUnit unit for {@code refreshPeriod}, must not be {@code null}
         * @return {@code this}
         * @deprecated since 5.0, use {@link #refreshPeriod(Duration)}.
         */
        @Deprecated
        public Builder refreshPeriod(long refreshPeriod, TimeUnit refreshPeriodUnit) {
            LettuceAssert.isTrue(refreshPeriod > 0, "RefreshPeriod must be greater 0");
            LettuceAssert.notNull(refreshPeriodUnit, "TimeUnit must not be null");
            return refreshPeriod(Duration.ofNanos(refreshPeriodUnit.toNanos(refreshPeriod)));
        }

        public Builder refreshTriggersReconnectAttempts(int refreshTriggersReconnectAttempts) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ClusterTopologyRefreshOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public Set<RefreshTrigger> getAdaptiveRefreshTriggers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getAdaptiveRefreshTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCloseStaleConnections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean useDynamicRefreshSources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPeriodicRefreshEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getRefreshPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRefreshTriggersReconnectAttempts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Available refresh triggers to signal early topology refreshing.
     */
    public enum RefreshTrigger {

        /**
         * Redis responds with a {@code MOVED} redirection to a command.
         */
        MOVED_REDIRECT,
        /**
         * Redis responds with a {@code ASK} redirection to a command.
         */
        ASK_REDIRECT,
        /**
         * Connections to a particular host run into persistent reconnects (more than one attempt).
         */
        PERSISTENT_RECONNECTS,
        /**
         * Attempts to use a slot that is not covered by a known node.
         *
         * @since 5.2
         */
        UNCOVERED_SLOT,
        /**
         * Connection attempts to unknown nodes.
         *
         * @since 5.1
         */
        UNKNOWN_NODE
    }
}
