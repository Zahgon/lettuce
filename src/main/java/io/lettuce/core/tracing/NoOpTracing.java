/*
 * Copyright 2018-Present, Redis Ltd. and Contributors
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
package io.lettuce.core.tracing;

import io.lettuce.core.protocol.RedisCommand;
import java.net.SocketAddress;

/**
 * No-Op {@link Tracing} support that does not trace at all.
 *
 * @author Mark Paluch
 * @author Daniel Albuquerque
 * @since 5.1
 */
enum NoOpTracing implements Tracing, TraceContextProvider, TracerProvider {

    INSTANCE;

    private final Endpoint NOOP_ENDPOINT = new Endpoint() {
    };

    @Override
    public TraceContext getTraceContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Tracer getTracer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TracerProvider getTracerProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TraceContextProvider initialTraceContextProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean includeCommandArgsInSpanTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Endpoint createEndpoint(SocketAddress socketAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class NoOpTracer extends Tracer {

        static final Tracer INSTANCE = new NoOpTracer();

        @Override
        public Span nextSpan(TraceContext traceContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Span nextSpan() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class NoOpSpan extends Tracer.Span {

        static final NoOpSpan INSTANCE = new NoOpSpan();

        @Override
        public Tracer.Span start(RedisCommand<?, ?, ?> command) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Tracer.Span name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Tracer.Span annotate(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Tracer.Span tag(String key, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Tracer.Span error(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Tracer.Span remoteEndpoint(Tracing.Endpoint endpoint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void finish() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
