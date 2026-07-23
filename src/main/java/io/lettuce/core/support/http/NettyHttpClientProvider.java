/*
 * Copyright 2026-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.support.http;

import io.lettuce.core.annotations.Experimental;
import io.netty.util.concurrent.DefaultThreadFactory;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.concurrent.ThreadFactory;

/**
 * Default {@link HttpClientProvider} that creates Netty-based HTTP clients.
 *
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
@Experimental
public class NettyHttpClientProvider implements HttpClientProvider {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(NettyHttpClientProvider.class);

    private static final int MIN_HTTP_IO_THREADS = 2;

    private static final int DEFAULT_HTTP_IO_THREADS;

    static {
        int threads = Math.max(1, SystemPropertyUtil.getInt("io.lettuce.http.eventLoopThreads", Math.max(MIN_HTTP_IO_THREADS, Runtime.getRuntime().availableProcessors())));
        DEFAULT_HTTP_IO_THREADS = threads;
        if (logger.isDebugEnabled()) {
            logger.debug("-Dio.lettuce.http.eventLoopThreads: {}", threads);
        }
    }

    @Override
    public HttpClient createHttpClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPriority() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
