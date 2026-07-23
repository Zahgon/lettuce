/*
 * Copyright 2026-Present, Redis Ltd. and Contributors
 * 
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.failover.health;

import io.lettuce.core.RedisCredentials;
import io.lettuce.core.RedisException;
import io.lettuce.core.RedisURI;
import io.lettuce.core.SslOptions;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.support.http.HttpClient;
import io.lettuce.core.support.http.HttpClientResources;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.URI;
import java.time.Duration;
import java.util.List;
import java.util.function.Supplier;

/**
 * Health check strategy that uses the Redis Enterprise REST API database availability endpoint.
 * <p>
 * This strategy uses the {@code /v1/bdbs/<database_id>/availability} REST API to verify whether the database is available to
 * perform read and write operations and can respond to queries from client applications.
 * </p>
 *
 * <h2>Health Check Process</h2>
 * <ol>
 * <li>Resolves the BDB (database) ID by matching the endpoint host against known database endpoints</li>
 * <li>Caches the BDB ID for subsequent health checks to avoid repeated lookups</li>
 * <li>Calls the availability API to check if the database is healthy</li>
 * </ol>
 *
 * <h2>Lag-Aware Availability Checks</h2>
 * <p>
 * When {@link Config#isExtendedCheckEnabled()} is {@code true}, performs a lag-aware availability check using the
 * {@code extend_check=lag} query parameter.
 * </p>
 * <p>
 * The lag tolerance threshold can be configured via {@link Config#getAvailabilityLagTolerance()} (default: 100ms).
 * </p>
 *
 * @author Ivo Gaydazhiev
 * @since 7.4
 * @see <a href="https://redis.io/docs/latest/operate/rs/monitoring/db-availability/">Redis Enterprise Database Availability
 *      API</a>
 */
@Experimental
public class LagAwareStrategy implements HealthCheckStrategy {

    private static final InternalLogger log = InternalLoggerFactory.getInstance(LagAwareStrategy.class);

    private final LagAwareStrategy.Config config;

    private final RedisRestClient redisRestClient;

    private final HttpClient httpClient;

    private Long cachedBdbId;

    public LagAwareStrategy(LagAwareStrategy.Config config) {
        this(config, null);
    }

    public LagAwareStrategy(LagAwareStrategy.Config config, HttpClient httpClient) {
        this.config = config;
        if (httpClient != null) {
            this.httpClient = httpClient;
        } else {
            this.httpClient = HttpClientResources.get();
        }
        this.redisRestClient = createRedisRestClient(config, this.httpClient);
    }

    @Override
    public int getInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getNumProbes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ProbingPolicy getPolicy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDelayInBetweenProbes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public HealthStatus doHealthCheck(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    RedisRestClient createRedisRestClient(LagAwareStrategy.Config config, HttpClient httpClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    HttpClient getHttpClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Config extends HealthCheckStrategy.Config {

        public static final boolean EXTENDED_CHECK_DEFAULT = true;

        public static final Duration AVAILABILITY_LAG_TOLERANCE_DEFAULT = Duration.ofMillis(5000);

        private final URI restEndpoint;

        private final Supplier<RedisCredentials> credentialsSupplier;

        // SSL configuration for HTTPS connections to Redis Enterprise REST API
        private final SslOptions sslOptions;

        // Maximum acceptable lag in milliseconds (default: 5000);
        private final Duration availabilityLagTolerance;

        // Enable extended lag checking (default: true - performs lag validation in addition to standard
        // datapath validation )
        private final boolean extendedCheckEnabled;

        public Config(URI restEndpoint, Supplier<RedisCredentials> credentialsSupplier) {
            this(builder(restEndpoint, credentialsSupplier).availabilityLagTolerance(AVAILABILITY_LAG_TOLERANCE_DEFAULT).extendedCheckEnabled(EXTENDED_CHECK_DEFAULT));
        }

        private Config(Builder builder) {
            super(builder);
            this.restEndpoint = builder.restEndpoint;
            this.credentialsSupplier = builder.credentialsSupplier;
            this.sslOptions = builder.sslOptions;
            this.availabilityLagTolerance = builder.availabilityLagTolerance;
            this.extendedCheckEnabled = builder.extendedCheckEnabled;
        }

        public URI getRestEndpoint() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Supplier<RedisCredentials> getCredentialsSupplier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SslOptions getSslOptions() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Duration getAvailabilityLagTolerance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isExtendedCheckEnabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Builder builder(URI restEndpoint, Supplier<RedisCredentials> credentialsSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Builder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Config create(URI restEndpoint, Supplier<RedisCredentials> credentialsSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Config databaseAvailability(URI restEndpoint, Supplier<RedisCredentials> credentialsSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Config lagAware(URI restEndpoint, Supplier<RedisCredentials> credentialsSupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Config lagAwareWithTolerance(URI restEndpoint, Supplier<RedisCredentials> credentialsSupplier, Duration availabilityLagTolerance) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builder for LagAwareStrategy.Config.
         */
        public static class Builder extends HealthCheckStrategy.Config.Builder<Builder, Config> {

            private URI restEndpoint;

            private Supplier<RedisCredentials> credentialsSupplier;

            // SSL configuration for HTTPS connections
            private SslOptions sslOptions;

            // Maximum acceptable lag in milliseconds (default: 100);
            private Duration availabilityLagTolerance = AVAILABILITY_LAG_TOLERANCE_DEFAULT;

            // Enable extended lag checking
            private boolean extendedCheckEnabled = EXTENDED_CHECK_DEFAULT;

            private Builder() {
            }

            public Builder restEndpoint(URI restEndpoint) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder credentialsSupplier(Supplier<RedisCredentials> credentialsSupplier) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder sslOptions(SslOptions sslOptions) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder availabilityLagTolerance(Duration availabilityLagTolerance) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            public Builder extendedCheckEnabled(boolean extendedCheckEnabled) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Config build() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
