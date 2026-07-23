package io.lettuce.core.failover.api;

import io.lettuce.core.ClientOptions;
import io.lettuce.core.MaintNotificationsConfig;
import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.failover.health.HealthCheckStrategySupplier;
import io.lettuce.core.failover.health.PingStrategy;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Configuration for a database in a multi-database client. Holds the Redis URI, weight for database/endpoint priority, circuit
 * breaker configuration, and optional health check strategy supplier.
 *
 * <p>
 * Example usage with builder:
 * </p>
 *
 * <pre>
 *
 * DatabaseConfig config = DatabaseConfig.builder(RedisURI.create("redis://localhost:6379")).weight(1.0f)
 *         .circuitBreakerConfig(CircuitBreakerConfig.DEFAULT).healthCheckStrategySupplier(PingStrategy.DEFAULT).build();
 * </pre>
 *
 * @author Ali Takavci
 * @since 7.4
 */
@Experimental
public class DatabaseConfig {

    private static final float DEFAULT_WEIGHT = 1.0f;

    private final ImmutableRedisURI redisURI;

    private final float weight;

    private final ClientOptions clientOptions;

    private final CircuitBreakerConfig circuitBreakerConfig;

    private final HealthCheckStrategySupplier healthCheckStrategySupplier;

    /**
     * Create a new database configuration from a builder.
     *
     * @param builder the builder
     */
    DatabaseConfig(Builder builder) {
        this.redisURI = new ImmutableRedisURI(builder.redisURI);
        this.weight = builder.weight;
        this.clientOptions = builder.clientOptions;
        this.circuitBreakerConfig = builder.circuitBreakerConfig != null ? builder.circuitBreakerConfig : CircuitBreakerConfig.DEFAULT;
        this.healthCheckStrategySupplier = builder.healthCheckStrategySupplier;
    }

    public RedisURI getRedisURI() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public float getWeight() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ClientOptions getClientOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CircuitBreakerConfig getCircuitBreakerConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public HealthCheckStrategySupplier getHealthCheckStrategySupplier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Builder mutate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link DatabaseConfig}.
     *
     * @since 7.4
     */
    public static class Builder {

        private final RedisURI redisURI;

        private float weight = DEFAULT_WEIGHT;

        private ClientOptions clientOptions = MultiDbClientOptions.from(ClientOptions.create());

        private CircuitBreakerConfig circuitBreakerConfig;

        private HealthCheckStrategySupplier healthCheckStrategySupplier = PingStrategy.DEFAULT;

        private Builder(RedisURI redisURI) {
            this.redisURI = redisURI;
        }

        public Builder weight(float weight) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder clientOptions(ClientOptions clientOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder circuitBreakerConfig(CircuitBreakerConfig circuitBreakerConfig) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder healthCheckStrategySupplier(HealthCheckStrategySupplier healthCheckStrategySupplier) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DatabaseConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static class MultiDbClientOptions extends ClientOptions {

            private static final MaintNotificationsConfig DEFAULT_MAINT_NOTIFICATIONS_CONFIG = MaintNotificationsConfig.disabled();

            protected MultiDbClientOptions(ClientOptions original) {
                super(original);
            }

            @Override
            public MaintNotificationsConfig getMaintNotificationsConfig() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            static ClientOptions from(ClientOptions clientOptions) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
    }
}
