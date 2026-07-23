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

import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.function.Predicate;
import java.util.function.Supplier;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.json.JsonParser;
import io.lettuce.core.json.RedisJsonException;
import io.lettuce.core.protocol.DecodeBufferPolicies;
import io.lettuce.core.protocol.DecodeBufferPolicy;
import io.lettuce.core.protocol.ProtocolVersion;
import io.lettuce.core.protocol.ReadOnlyCommands;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.resource.ClientResources;
import reactor.core.publisher.Mono;

/**
 * Client Options to control the behavior of {@link RedisClient}.
 *
 * @author Mark Paluch
 * @author Gavin Cook
 * @author Jim Brunner
 */
@SuppressWarnings("serial")
public class ClientOptions implements Serializable {

    public static final boolean DEFAULT_AUTO_RECONNECT = true;

    public static final MaintNotificationsConfig DEFAULT_MAINT_NOTIFICATIONS_CONFIG = MaintNotificationsConfig.enabled();

    protected static final MaintNotificationsConfig MAINT_NOTIFICATIONS_CONFIG_INITIAL = MaintNotificationsConfig.copyOf(DEFAULT_MAINT_NOTIFICATIONS_CONFIG);

    public static final Predicate<RedisCommand<?, ?, ?>> DEFAULT_REPLAY_FILTER = (cmd) -> false;

    public static final int DEFAULT_BUFFER_USAGE_RATIO = 3;

    public static final DisconnectedBehavior DEFAULT_DISCONNECTED_BEHAVIOR = DisconnectedBehavior.DEFAULT;

    public static final ReauthenticateBehavior DEFAULT_REAUTHENTICATE_BEHAVIOUR = ReauthenticateBehavior.DEFAULT;

    public static final boolean DEFAULT_PUBLISH_ON_SCHEDULER = false;

    public static final boolean DEFAULT_PING_BEFORE_ACTIVATE_CONNECTION = true;

    public static final ProtocolVersion DEFAULT_PROTOCOL_VERSION = ProtocolVersion.newestSupported();

    public static final ReadOnlyCommands.ReadOnlyPredicate DEFAULT_READ_ONLY_COMMANDS = ReadOnlyCommands.asPredicate();

    public static final int DEFAULT_REQUEST_QUEUE_SIZE = Integer.MAX_VALUE;

    public static final Charset DEFAULT_SCRIPT_CHARSET = StandardCharsets.UTF_8;

    public static final SocketOptions DEFAULT_SOCKET_OPTIONS = SocketOptions.create();

    public static final Supplier<JsonParser> DEFAULT_JSON_PARSER = () -> {
        try {
            Iterator<JsonParser> services = ServiceLoader.load(JsonParser.class).iterator();
            return services.hasNext() ? services.next() : null;
        } catch (ServiceConfigurationError e) {
            throw new RedisJsonException("Could not load JsonParser, please consult the guide" + "at https://redis.github.io/lettuce/user-guide/redis-json/", e);
        }
    };

    public static final SslOptions DEFAULT_SSL_OPTIONS = SslOptions.create();

    public static final boolean DEFAULT_SUSPEND_RECONNECT_PROTO_FAIL = false;

    public static final TimeoutOptions DEFAULT_TIMEOUT_OPTIONS = TimeoutOptions.enabled();

    public static final boolean DEFAULT_USE_HASH_INDEX_QUEUE = true;

    private final boolean autoReconnect;

    private final MaintNotificationsConfig maintNotificationsConfig;

    private final Predicate<RedisCommand<?, ?, ?>> replayFilter;

    private final DecodeBufferPolicy decodeBufferPolicy;

    private final DisconnectedBehavior disconnectedBehavior;

    private final ReauthenticateBehavior reauthenticateBehavior;

    private final boolean publishOnScheduler;

    private final boolean pingBeforeActivateConnection;

    private final ProtocolVersion protocolVersion;

    private final ReadOnlyCommands.ReadOnlyPredicate readOnlyCommands;

    private final int requestQueueSize;

    private final Charset scriptCharset;

    private final Supplier<JsonParser> jsonParser;

    private final SocketOptions socketOptions;

    private final SslOptions sslOptions;

    private final boolean suspendReconnectOnProtocolFailure;

    private final TimeoutOptions timeoutOptions;

    private final boolean useHashIndexedQueue;

    protected ClientOptions(Builder builder) {
        this.autoReconnect = builder.autoReconnect;
        this.maintNotificationsConfig = builder.maintNotificationsConfig;
        this.replayFilter = builder.replayFilter;
        this.decodeBufferPolicy = builder.decodeBufferPolicy;
        this.disconnectedBehavior = builder.disconnectedBehavior;
        this.reauthenticateBehavior = builder.reauthenticateBehavior;
        this.publishOnScheduler = builder.publishOnScheduler;
        this.pingBeforeActivateConnection = builder.pingBeforeActivateConnection;
        this.protocolVersion = builder.protocolVersion;
        this.readOnlyCommands = builder.readOnlyCommands;
        this.requestQueueSize = builder.requestQueueSize;
        this.scriptCharset = builder.scriptCharset;
        this.jsonParser = builder.jsonParser;
        this.socketOptions = builder.socketOptions;
        this.sslOptions = builder.sslOptions;
        this.suspendReconnectOnProtocolFailure = builder.suspendReconnectOnProtocolFailure;
        this.timeoutOptions = builder.timeoutOptions;
        this.useHashIndexedQueue = builder.useHashIndexedQueue;
    }

    protected ClientOptions(ClientOptions original) {
        this.autoReconnect = original.isAutoReconnect();
        this.maintNotificationsConfig = original.getMaintNotificationsConfig();
        this.replayFilter = original.getReplayFilter();
        this.decodeBufferPolicy = original.getDecodeBufferPolicy();
        this.disconnectedBehavior = original.getDisconnectedBehavior();
        this.reauthenticateBehavior = original.getReauthenticateBehaviour();
        this.publishOnScheduler = original.isPublishOnScheduler();
        this.pingBeforeActivateConnection = original.isPingBeforeActivateConnection();
        this.protocolVersion = original.getConfiguredProtocolVersion();
        this.readOnlyCommands = original.getReadOnlyCommands();
        this.requestQueueSize = original.getRequestQueueSize();
        this.scriptCharset = original.getScriptCharset();
        this.jsonParser = original.getJsonParser();
        this.socketOptions = original.getSocketOptions();
        this.sslOptions = original.getSslOptions();
        this.suspendReconnectOnProtocolFailure = original.isSuspendReconnectOnProtocolFailure();
        this.timeoutOptions = original.getTimeoutOptions();
        this.useHashIndexedQueue = original.isUseHashIndexedQueue();
    }

    public static ClientOptions copyOf(ClientOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClientOptions.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ClientOptions create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link ClientOptions}.
     */
    public static class Builder {

        private boolean autoReconnect = DEFAULT_AUTO_RECONNECT;

        private MaintNotificationsConfig maintNotificationsConfig = MAINT_NOTIFICATIONS_CONFIG_INITIAL;

        private Predicate<RedisCommand<?, ?, ?>> replayFilter = DEFAULT_REPLAY_FILTER;

        private DecodeBufferPolicy decodeBufferPolicy = DecodeBufferPolicies.ratio(DEFAULT_BUFFER_USAGE_RATIO);

        private DisconnectedBehavior disconnectedBehavior = DEFAULT_DISCONNECTED_BEHAVIOR;

        private boolean pingBeforeActivateConnection = DEFAULT_PING_BEFORE_ACTIVATE_CONNECTION;

        private ProtocolVersion protocolVersion;

        private boolean publishOnScheduler = DEFAULT_PUBLISH_ON_SCHEDULER;

        private ReadOnlyCommands.ReadOnlyPredicate readOnlyCommands = DEFAULT_READ_ONLY_COMMANDS;

        private int requestQueueSize = DEFAULT_REQUEST_QUEUE_SIZE;

        private Charset scriptCharset = DEFAULT_SCRIPT_CHARSET;

        private Supplier<JsonParser> jsonParser = DEFAULT_JSON_PARSER;

        private SocketOptions socketOptions = DEFAULT_SOCKET_OPTIONS;

        private SslOptions sslOptions = DEFAULT_SSL_OPTIONS;

        private boolean suspendReconnectOnProtocolFailure = DEFAULT_SUSPEND_RECONNECT_PROTO_FAIL;

        private TimeoutOptions timeoutOptions = DEFAULT_TIMEOUT_OPTIONS;

        private ReauthenticateBehavior reauthenticateBehavior = DEFAULT_REAUTHENTICATE_BEHAVIOUR;

        private boolean useHashIndexedQueue = DEFAULT_USE_HASH_INDEX_QUEUE;

        protected Builder() {
        }

        public Builder autoReconnect(boolean autoReconnect) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder maintNotificationsConfig(MaintNotificationsConfig maintNotificationsConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder replayFilter(Predicate<RedisCommand<?, ?, ?>> replayFilter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder decodeBufferPolicy(DecodeBufferPolicy policy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder disconnectedBehavior(DisconnectedBehavior disconnectedBehavior) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder reauthenticateBehavior(ReauthenticateBehavior reauthenticateBehavior) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder pingBeforeActivateConnection(boolean pingBeforeActivateConnection) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder protocolVersion(ProtocolVersion protocolVersion) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder publishOnScheduler(boolean publishOnScheduler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder readOnlyCommands(ReadOnlyCommands.ReadOnlyPredicate readOnlyCommands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder requestQueueSize(int requestQueueSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder scriptCharset(Charset scriptCharset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder jsonParser(Supplier<JsonParser> parser) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder socketOptions(SocketOptions socketOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder sslOptions(SslOptions sslOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder suspendReconnectOnProtocolFailure(boolean suspendReconnectOnProtocolFailure) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder timeoutOptions(TimeoutOptions timeoutOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("JavadocReference")
        public Builder useHashIndexQueue(boolean useHashIndexedQueue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ClientOptions build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public ClientOptions.Builder mutate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAutoReconnect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MaintNotificationsConfig getMaintNotificationsConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Predicate<RedisCommand<?, ?, ?>> getReplayFilter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DecodeBufferPolicy getDecodeBufferPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DisconnectedBehavior getDisconnectedBehavior() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReauthenticateBehavior getReauthenticateBehaviour() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReadOnlyCommands.ReadOnlyPredicate getReadOnlyCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getRequestQueueSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPingBeforeActivateConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProtocolVersion getProtocolVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProtocolVersion getConfiguredProtocolVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPublishOnScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSuspendReconnectOnProtocolFailure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Charset getScriptCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Supplier<JsonParser> getJsonParser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SocketOptions getSocketOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SslOptions getSslOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeoutOptions getTimeoutOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Defines the re-authentication behavior of the Redis client.
     * <p/>
     * Certain implementations of the {@link RedisCredentialsProvider} could emit new credentials at runtime. This setting
     * controls how the driver reacts to these newly emitted credentials.
     */
    public enum ReauthenticateBehavior {

        /**
         * This is the default behavior. The client will fetch current credentials from the underlying
         * {@link RedisCredentialsProvider} only when the driver needs to, e.g. when the connection is first established or when
         * it is re-established after a disconnect.
         * <p/>
         * <p>
         * No re-authentication is performed when new credentials are emitted by a {@link RedisCredentialsProvider} that
         * supports streaming. The client does not subscribe to or react to any updates in the credential stream provided by
         * {@link RedisCredentialsProvider#credentials()}.
         * </p>
         */
        DEFAULT,
        /**
         * Automatically triggers re-authentication whenever new credentials are emitted by a {@link RedisCredentialsProvider}
         * that supports streaming, as indicated by {@link RedisCredentialsProvider#supportsStreaming()}.
         *
         * <p>
         * When this behavior is enabled, the client subscribes to the credential stream provided by
         * {@link RedisCredentialsProvider#credentials()} and issues an {@code AUTH} command to the Redis server each time new
         * credentials are received. This behavior supports dynamic credential scenarios, such as token-based authentication, or
         * credential rotation where credentials are refreshed periodically to maintain access.
         * </p>
         *
         * <p>
         * Note: {@code AUTH} commands issued as part of this behavior may interleave with user-submitted commands, as the
         * client performs re-authentication independently of user command flow.
         * </p>
         */
        ON_NEW_CREDENTIALS
    }

    public boolean isUseHashIndexedQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Behavior of connections in disconnected state.
     */
    public enum DisconnectedBehavior {

        /**
         * Accept commands when auto-reconnect is enabled, reject commands when auto-reconnect is disabled.
         */
        DEFAULT,
        /**
         * Accept commands in disconnected state.
         */
        ACCEPT_COMMANDS,
        /**
         * Reject commands in disconnected state.
         */
        REJECT_COMMANDS
    }
}
