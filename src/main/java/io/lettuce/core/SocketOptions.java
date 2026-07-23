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
package io.lettuce.core;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.resource.ExtendedKeepAliveSupport;

/**
 * Options to configure low-level socket options for the connections kept to Redis servers.
 *
 * @author Mark Paluch
 * @author Bodong Ybd
 * @since 4.3
 */
public class SocketOptions {

    public static final long DEFAULT_CONNECT_TIMEOUT = 10;

    public static final TimeUnit DEFAULT_CONNECT_TIMEOUT_UNIT = TimeUnit.SECONDS;

    public static final Duration DEFAULT_CONNECT_TIMEOUT_DURATION = Duration.ofSeconds(DEFAULT_CONNECT_TIMEOUT);

    public static final boolean DEFAULT_SO_KEEPALIVE = true;

    public static final boolean DEFAULT_TCP_USER_TIMEOUT_ENABLED = false;

    public static final boolean DEFAULT_SO_NO_DELAY = true;

    private final Duration connectTimeout;

    private final KeepAliveOptions keepAlive;

    private final TcpUserTimeoutOptions tcpUserTimeout;

    private final boolean extendedKeepAlive;

    private final boolean tcpNoDelay;

    protected SocketOptions(Builder builder) {
        this.connectTimeout = builder.connectTimeout;
        this.keepAlive = builder.keepAlive;
        this.extendedKeepAlive = builder.extendedKeepAlive;
        this.tcpNoDelay = builder.tcpNoDelay;
        this.tcpUserTimeout = builder.tcpUserTimeout;
    }

    protected SocketOptions(SocketOptions original) {
        this.connectTimeout = original.getConnectTimeout();
        this.keepAlive = original.getKeepAlive();
        this.extendedKeepAlive = original.isExtendedKeepAlive();
        this.tcpNoDelay = original.isTcpNoDelay();
        this.tcpUserTimeout = original.getTcpUserTimeout();
    }

    public static SocketOptions copyOf(SocketOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SocketOptions.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SocketOptions create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link SocketOptions}.
     */
    public static class Builder {

        private Duration connectTimeout = DEFAULT_CONNECT_TIMEOUT_DURATION;

        private KeepAliveOptions keepAlive = KeepAliveOptions.builder().enable(DEFAULT_SO_KEEPALIVE).build();

        private TcpUserTimeoutOptions tcpUserTimeout = TcpUserTimeoutOptions.builder().enable(DEFAULT_TCP_USER_TIMEOUT_ENABLED).build();

        private boolean tcpNoDelay = DEFAULT_SO_NO_DELAY;

        private boolean extendedKeepAlive = ExtendedKeepAliveSupport.isSupported();

        private Builder() {
        }

        public Builder connectTimeout(Duration connectTimeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Set connection timeout. Defaults to {@literal 10 SECONDS}. See {@link #DEFAULT_CONNECT_TIMEOUT} and
         * {@link #DEFAULT_CONNECT_TIMEOUT_UNIT}.
         *
         * @param connectTimeout connection timeout, must be greater {@literal 0}.
         * @param connectTimeoutUnit unit for {@code connectTimeout}, must not be {@code null}.
         * @return {@code this}
         * @deprecated since 5.0, use {@link #connectTimeout(Duration)}
         */
        @Deprecated
        public Builder connectTimeout(long connectTimeout, TimeUnit connectTimeoutUnit) {
            LettuceAssert.isTrue(connectTimeout > 0, "Connect timeout must be greater 0");
            LettuceAssert.notNull(connectTimeoutUnit, "Connect timeout unit must not be null");
            return connectTimeout(Duration.ofNanos(connectTimeoutUnit.toNanos(connectTimeout)));
        }

        public Builder keepAlive(boolean keepAlive) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder keepAlive(KeepAliveOptions keepAlive) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tcpUserTimeout(TcpUserTimeoutOptions tcpUserTimeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder tcpNoDelay(boolean tcpNoDelay) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SocketOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SocketOptions.Builder mutate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getConnectTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isKeepAlive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KeepAliveOptions getKeepAlive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isExtendedKeepAlive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTcpNoDelay() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isEnableTcpUserTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TcpUserTimeoutOptions getTcpUserTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extended Keep-Alive options (idle, interval, count). Extended options should not be used in code intended to be portable
     * as options are applied only when using NIO sockets with Java 11 or newer epoll sockets, or io_uring sockets. Not
     * applicable for kqueue in general or NIO sockets using Java 10 or earlier.
     * <p>
     * The time granularity of {@link #getIdle()} and {@link #getInterval()} is seconds.
     * <p>
     * Default values are chosen so that {@code idle + (interval × count)} is close to
     * {@link RedisURI#DEFAULT_TIMEOUT_DURATION}. {@link TcpUserTimeoutOptions#DEFAULT_TCP_USER_TIMEOUT} is derived from these
     * values.
     *
     * @since 6.1
     * @see TcpUserTimeoutOptions#DEFAULT_TCP_USER_TIMEOUT
     */
    public static class KeepAliveOptions {

        public static final int DEFAULT_COUNT = 3;

        public static final Duration DEFAULT_IDLE = Duration.ofSeconds(13);

        public static final Duration DEFAULT_INTERVAL = Duration.ofSeconds(13);

        private final int count;

        private final boolean enabled;

        private final Duration idle;

        private final Duration interval;

        private KeepAliveOptions(KeepAliveOptions.Builder builder) {
            this.count = builder.count;
            this.enabled = builder.enabled;
            this.idle = builder.idle;
            this.interval = builder.interval;
        }

        public static KeepAliveOptions.Builder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builder for {@link KeepAliveOptions}.
         */
        public static class Builder {

            private int count = DEFAULT_COUNT;

            private boolean enabled = DEFAULT_SO_KEEPALIVE;

            private Duration idle = DEFAULT_IDLE;

            private Duration interval = DEFAULT_INTERVAL;

            private Builder() {
            }

            public KeepAliveOptions.Builder count(int count) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public KeepAliveOptions.Builder enable() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public KeepAliveOptions.Builder disable() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public KeepAliveOptions.Builder enable(boolean enabled) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public KeepAliveOptions.Builder idle(Duration idle) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public KeepAliveOptions.Builder interval(Duration interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public KeepAliveOptions build() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        public KeepAliveOptions.Builder mutate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Duration getIdle() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Duration getInterval() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * TCP_USER_TIMEOUT comes from <a href="https://datatracker.ietf.org/doc/html/rfc5482">RFC5482</a> , configuring this
     * parameter can allow the user TCP to initiate a reconnection to solve this problem when the network is abnormal.
     * <p>
     * The timeout is currently only supported with epoll and io_uring native transports.
     *
     * @since 6.2.7
     */
    public static class TcpUserTimeoutOptions {

        /**
         * Recommended default: TCP_KEEPIDLE + TCP_KEEPINTVL * TCP_KEEPCNT.
         */
        public static final Duration DEFAULT_TCP_USER_TIMEOUT = KeepAliveOptions.DEFAULT_IDLE.plus(KeepAliveOptions.DEFAULT_INTERVAL.multipliedBy(KeepAliveOptions.DEFAULT_COUNT));

        private final Duration tcpUserTimeout;

        private final boolean enabled;

        private TcpUserTimeoutOptions(TcpUserTimeoutOptions.Builder builder) {
            this.tcpUserTimeout = builder.tcpUserTimeout;
            this.enabled = builder.enabled;
        }

        public static TcpUserTimeoutOptions.Builder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builder class for {@link TcpUserTimeoutOptions}.
         */
        public static class Builder {

            private Duration tcpUserTimeout = DEFAULT_TCP_USER_TIMEOUT;

            private boolean enabled = DEFAULT_TCP_USER_TIMEOUT_ENABLED;

            private Builder() {
            }

            public TcpUserTimeoutOptions.Builder enable() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public TcpUserTimeoutOptions.Builder disable() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public TcpUserTimeoutOptions.Builder enable(boolean enabled) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public TcpUserTimeoutOptions.Builder tcpUserTimeout(Duration tcpUserTimeout) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public TcpUserTimeoutOptions build() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        public TcpUserTimeoutOptions.Builder mutate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Duration getTcpUserTimeout() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
