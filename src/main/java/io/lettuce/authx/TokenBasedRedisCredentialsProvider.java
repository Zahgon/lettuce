/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.authx;

import io.lettuce.core.RedisCredentials;
import io.lettuce.core.RedisCredentialsProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;
import redis.clients.authentication.core.Token;
import redis.clients.authentication.core.TokenAuthConfig;
import redis.clients.authentication.core.TokenListener;
import redis.clients.authentication.core.TokenManager;

/**
 * A {@link RedisCredentialsProvider} implementation that supports token-based authentication for Redis.
 * <p>
 * This provider uses a {@link TokenManager} to manage and renew tokens, ensuring that the Redis client can authenticate with
 * Redis using a dynamically updated token. This is particularly useful in scenarios where Redis access is controlled via
 * token-based authentication, such as when Redis is integrated with an identity provider like EntraID.
 * </p>
 * <p>
 * The provider supports streaming of credentials and automatically emits new credentials whenever a token is renewed. It must
 * be used with {@link io.lettuce.core.ClientOptions.ReauthenticateBehavior#ON_NEW_CREDENTIALS} to automatically re-authenticate
 * connections whenever new tokens are emitted by the provider.
 * </p>
 * <p>
 * The lifecycle of this provider is externally managed. It should be closed when there are no longer any connections using it,
 * to stop the token management process and release resources.
 * </p>
 *
 * @since 6.6
 */
public class TokenBasedRedisCredentialsProvider implements RedisCredentialsProvider, AutoCloseable {

    private static final Logger log = LoggerFactory.getLogger(TokenBasedRedisCredentialsProvider.class);

    private final TokenManager tokenManager;

    private final Sinks.Many<RedisCredentials> credentialsSink = Sinks.many().replay().latest();

    private TokenBasedRedisCredentialsProvider(TokenManager tokenManager) {
        this.tokenManager = tokenManager;
    }

    private void init() {
        TokenListener listener = new TokenListener() {

            @Override
            public void onTokenRenewed(Token token) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onError(Exception exception) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
        try {
            tokenManager.start(listener, false);
        } catch (Exception e) {
            credentialsSink.tryEmitError(e);
            tokenManager.stop();
            throw new RuntimeException("Failed to start TokenManager", e);
        }
    }

    @Override
    public Mono<RedisCredentials> resolveCredentials() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Flux<RedisCredentials> credentials() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean supportsStreaming() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TokenBasedRedisCredentialsProvider create(TokenAuthConfig tokenAuthConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TokenBasedRedisCredentialsProvider create(TokenManager tokenManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
