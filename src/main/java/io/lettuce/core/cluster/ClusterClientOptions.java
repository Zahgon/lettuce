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

import java.nio.charset.Charset;
import java.time.Duration;
import java.util.function.Predicate;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.SocketOptions;
import io.lettuce.core.SslOptions;
import io.lettuce.core.TimeoutOptions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.DecodeBufferPolicy;
import io.lettuce.core.protocol.ProtocolVersion;
import io.lettuce.core.protocol.ReadOnlyCommands;

/**
 * Client Options to control the behavior of {@link RedisClusterClient}.
 *
 * @author Mark Paluch
 */
@SuppressWarnings("serial")
public class ClusterClientOptions extends ClientOptions {

    public static final boolean DEFAULT_CLOSE_STALE_CONNECTIONS = true;

    public static final ReadOnlyCommands.ReadOnlyPredicate DEFAULT_READ_ONLY_COMMANDS = ClusterReadOnlyCommands.asPredicate();

    public static final int DEFAULT_MAX_REDIRECTS = 5;

    public static final boolean DEFAULT_REFRESH_CLUSTER_VIEW = false;

    public static final long DEFAULT_REFRESH_PERIOD = 60;

    public static final Duration DEFAULT_REFRESH_PERIOD_DURATION = Duration.ofSeconds(DEFAULT_REFRESH_PERIOD);

    /**
     * Since Lettuce 7.0 validation is by default disabled.
     */
    public static final boolean DEFAULT_VALIDATE_CLUSTER_MEMBERSHIP = false;

    public static final Predicate<RedisClusterNode> DEFAULT_NODE_FILTER = node -> true;

    private final int maxRedirects;

    private final ClusterTopologyRefreshOptions topologyRefreshOptions;

    private final boolean validateClusterNodeMembership;

    private final Predicate<RedisClusterNode> nodeFilter;

    protected ClusterClientOptions(Builder builder) {
        super(builder);
        ClusterTopologyRefreshOptions refreshOptions = builder.topologyRefreshOptions;
        if (refreshOptions == null) {
            refreshOptions = //
            ClusterTopologyRefreshOptions.builder().enablePeriodicRefresh(//
            DEFAULT_REFRESH_CLUSTER_VIEW).refreshPeriod(//
            DEFAULT_REFRESH_PERIOD_DURATION).closeStaleConnections(//
            builder.closeStaleConnections).build();
        }
        this.topologyRefreshOptions = refreshOptions;
        this.maxRedirects = builder.maxRedirects;
        this.validateClusterNodeMembership = builder.validateClusterNodeMembership;
        this.nodeFilter = builder.nodeFilter;
    }

    protected ClusterClientOptions(ClusterClientOptions original) {
        super(original);
        this.maxRedirects = original.maxRedirects;
        this.topologyRefreshOptions = original.topologyRefreshOptions;
        this.validateClusterNodeMembership = original.validateClusterNodeMembership;
        this.nodeFilter = original.nodeFilter;
    }

    public static ClusterClientOptions copyOf(ClusterClientOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClusterClientOptions.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClusterClientOptions.Builder builder(ClientOptions clientOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClusterClientOptions create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link ClusterClientOptions}.
     */
    public static class Builder extends ClientOptions.Builder {

        private boolean closeStaleConnections = DEFAULT_CLOSE_STALE_CONNECTIONS;

        private int maxRedirects = DEFAULT_MAX_REDIRECTS;

        private boolean validateClusterNodeMembership = DEFAULT_VALIDATE_CLUSTER_MEMBERSHIP;

        private Predicate<RedisClusterNode> nodeFilter = DEFAULT_NODE_FILTER;

        private ClusterTopologyRefreshOptions topologyRefreshOptions = null;

        protected Builder() {
            readOnlyCommands(DEFAULT_READ_ONLY_COMMANDS);
        }

        @Override
        public Builder autoReconnect(boolean autoReconnect) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder decodeBufferPolicy(DecodeBufferPolicy decodeBufferPolicy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder disconnectedBehavior(DisconnectedBehavior disconnectedBehavior) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder reauthenticateBehavior(ReauthenticateBehavior reauthenticateBehavior) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maxRedirects(int maxRedirects) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder pingBeforeActivateConnection(boolean pingBeforeActivateConnection) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder protocolVersion(ProtocolVersion protocolVersion) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder suspendReconnectOnProtocolFailure(boolean suspendReconnectOnProtocolFailure) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder publishOnScheduler(boolean publishOnScheduler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder readOnlyCommands(ReadOnlyCommands.ReadOnlyPredicate readOnlyCommands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder requestQueueSize(int requestQueueSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder scriptCharset(Charset scriptCharset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder socketOptions(SocketOptions socketOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder sslOptions(SslOptions sslOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder timeoutOptions(TimeoutOptions timeoutOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder topologyRefreshOptions(ClusterTopologyRefreshOptions topologyRefreshOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder validateClusterNodeMembership(boolean validateClusterNodeMembership) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder nodeFilter(Predicate<RedisClusterNode> nodeFilter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ClusterClientOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ClusterClientOptions.Builder mutate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCloseStaleConnections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMaxRedirects() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRefreshClusterView() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Duration getRefreshPeriod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClusterTopologyRefreshOptions getTopologyRefreshOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValidateClusterNodeMembership() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Predicate<RedisClusterNode> getNodeFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
