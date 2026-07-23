/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.internal.NetUtils;
import java.net.SocketAddress;

/**
 * Configuration options for Redis maintenance events notifications.
 * <p>
 * Maintenance events allow clients to receive push notifications about server-side maintenance operations (moving, failing
 * over, migrating) to enable graceful handling of connection disruptions.
 * <p>
 * The options provided by this class are used by Lettuce to determine whether to listen for and process maintenance events, and
 * configure requested endpoint type for maintenance notifications.
 * </p>
 * <h3>Usage Examples:</h3>
 *
 * <pre>
 *
 * {
 *     &#64;code
 *     // Enable maintenance events with endpoint type automatically determined based on connection characteristics.
 *     MaintNotificationsConfig options = MaintNotificationsConfig.enabled();
 *
 *     // Enable maintenance events and force endpoint to external IP addresses
 *     MaintNotificationsConfig options = MaintNotificationsConfig.enabled(EndpointType.EXTERNAL_IP);
 *
 *     // Builder pattern
 *     MaintNotificationsConfig options = MaintNotificationsConfig.builder().enableMaintNotifications()
 *             .autoResolveEndpointType().build();
 * }
 * </pre>
 *
 * @see <a href="https://redislabs.atlassian.net/wiki/spaces/CAE/pages/5071044609">Redis Maintenance Events Specification</a>
 */
public class MaintNotificationsConfig {

    public static final boolean DEFAULT_MAINT_NOTIFICATIONS_ENABLED = true;

    public static final EndpointTypeSource DEFAULT_ENDPOINT_TYPE_SOURCE = new AutoresolveEndpointTypeSource();

    private final boolean maintNotificationsEnabled;

    private final EndpointTypeSource endpointTypeSource;

    protected MaintNotificationsConfig(MaintNotificationsConfig.Builder builder) {
        this.endpointTypeSource = builder.endpointTypeSource;
        this.maintNotificationsEnabled = builder.maintNotificationsEnabled;
    }

    /**
     * Copy constructor for creating a copy of an existing configuration.
     *
     * @param original the configuration to copy
     */
    protected MaintNotificationsConfig(MaintNotificationsConfig original) {
        this.maintNotificationsEnabled = original.maintNotificationsEnabled;
        this.endpointTypeSource = original.endpointTypeSource;
    }

    public static MaintNotificationsConfig.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MaintNotificationsConfig copyOf(MaintNotificationsConfig source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MaintNotificationsConfig create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MaintNotificationsConfig disabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MaintNotificationsConfig enabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MaintNotificationsConfig enabled(EndpointType endpointType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean maintNotificationsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public EndpointTypeSource getEndpointTypeSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private boolean maintNotificationsEnabled = DEFAULT_MAINT_NOTIFICATIONS_ENABLED;

        private EndpointTypeSource endpointTypeSource = DEFAULT_ENDPOINT_TYPE_SOURCE;

        public MaintNotificationsConfig.Builder enableMaintNotifications() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MaintNotificationsConfig.Builder enableMaintNotifications(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder endpointType(EndpointType endpointType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder autoResolveEndpointType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public MaintNotificationsConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Endpoint types for maintenance event notifications.
     * <p>
     * Determines the format of endpoint addresses returned in MOVING notifications.
     *
     * @since 7.0
     */
    public enum EndpointType {

        /**
         * Internal IP address (for private network connections)
         */
        INTERNAL_IP,
        /**
         * Internal fully qualified domain name (for private network connections with TLS)
         */
        INTERNAL_FQDN,
        /**
         * External IP address (for public network connections)
         */
        EXTERNAL_IP,
        /**
         * External fully qualified domain name (for public network connections with TLS)
         */
        EXTERNAL_FQDN,
        /**
         * none indicates that the MOVING message doesn’t need to contain an endpoint. In such a case, the client is expected to
         * schedule a graceful reconnect to its currently configured endpoint after half of the grace period that was
         * communicated by the server is over.
         */
        NONE
    }

    private static class FixedEndpointTypeSource extends EndpointTypeSource {

        private final EndpointType endpointType;

        FixedEndpointTypeSource(EndpointType endpointType) {
            this.endpointType = endpointType;
        }

        @Override
        public EndpointType getEndpointType(SocketAddress socketAddress, boolean sslEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class AutoresolveEndpointTypeSource extends EndpointTypeSource {

        AutoresolveEndpointTypeSource() {
        }

        @Override
        public EndpointType getEndpointType(SocketAddress socketAddress, boolean sslEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Strategy interface for determining the endpoint address type to request in maintenance notifications.
     * <p>
     * Implementations determine what endpoint type to request for maintenance notifications.
     */
    public static abstract class EndpointTypeSource {

        /**
         * Determines the endpoint type based on connection characteristics.
         *
         * @param socketAddress the remote socket address of the connection
         * @param sslEnabled whether TLS/SSL is enabled for the connection
         * @return the {@link EndpointType} type to request, or null if no specific type is needed
         */
        public abstract EndpointType getEndpointType(SocketAddress socketAddress, boolean sslEnabled);
    }
}
