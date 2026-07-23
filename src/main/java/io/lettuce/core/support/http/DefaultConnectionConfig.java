/*
 * Copyright 2026-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.support.http;

import io.lettuce.core.SslOptions;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Default implementation of {@link HttpClient.ConnectionConfig}.
 *
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
class DefaultConnectionConfig implements HttpClient.ConnectionConfig {

    static final DefaultConnectionConfig DEFAULTS = new DefaultConnectionConfig(new Builder());

    private final int connectionTimeout;

    private final int readTimeout;

    private final SslOptions sslOptions;

    private DefaultConnectionConfig(Builder builder) {
        this.connectionTimeout = builder.connectionTimeout;
        this.readTimeout = builder.readTimeout;
        this.sslOptions = builder.sslOptions;
    }

    @Override
    public int getConnectionTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getReadTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SslOptions getSslOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link DefaultConnectionConfig}.
     */
    static class Builder implements HttpClient.ConnectionConfig.Builder {

        // 5 seconds default
        private int connectionTimeout = 5000;

        // 5 seconds default
        private int readTimeout = 5000;

        private SslOptions sslOptions;

        @Override
        public Builder connectionTimeout(int timeoutMs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder readTimeout(int timeoutMs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder sslOptions(SslOptions sslOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public HttpClient.ConnectionConfig build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
