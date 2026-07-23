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

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import reactor.core.publisher.Mono;
import brave.Span;
import brave.propagation.TraceContextOrSamplingFlags;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CompleteableCommand;
import io.lettuce.core.protocol.RedisCommand;

/**
 * {@link Tracing} integration with OpenZipkin's Brave {@link brave.Tracer}. This implementation creates Brave
 * {@link brave.Span}s that are optionally associated with a {@link TraceContext}.
 *
 * <h3>{@link TraceContext} Propagation</h3> Redis commands can use a parent trace context to create a
 * {@link io.lettuce.core.tracing.Tracer.Span} to trace the actual command. A parent {@link brave.Span} is picked up for
 * imperative (synchronous/asynchronous) API usage from {@link brave.Tracing#currentTracer()}. The context is not propagated
 * across asynchronous call chains resulting from {@link java.util.concurrent.CompletionStage} chaining.
 * <p>
 * Reactive API usage leverages Reactor's {@link reactor.util.context.Context} so that subscribers can register one of the
 * following objects (using their {@link Class} as context key):
 *
 * <ol>
 * <li>A {@link TraceContextProvider}</li>
 * <li>A Brave {@link Span}: Commands extract the {@link brave.propagation.TraceContext}</li>
 * <li>A Brave {@link brave.propagation.TraceContext}</li>
 * </ol>
 *
 * If one of the context objects above is found, it's used to determine the parent context for the command {@link Span}.
 *
 * @author Mark Paluch
 * @author Daniel Albuquerque
 * @see brave.Tracer
 * @see brave.Tracing#currentTracer()
 * @see BraveTraceContextProvider
 * @see #builder()
 * @since 5.1
 */
public class BraveTracing implements Tracing {

    private final BraveTracer tracer;

    private final BraveTracingOptions tracingOptions;

    private final boolean includeCommandArgsInSpanTags;

    /**
     * Create a new {@link BraveTracing} instance.
     *
     * @param builder the {@link BraveTracing.Builder}.
     */
    private BraveTracing(Builder builder) {
        LettuceAssert.notNull(builder.tracing, "Tracing must not be null");
        LettuceAssert.notNull(builder.serviceName, "Service name must not be null");
        this.tracingOptions = new BraveTracingOptions(builder.serviceName, builder.endpointCustomizer, builder.spanCustomizer);
        this.tracer = new BraveTracer(builder.tracing, this.tracingOptions, builder.includeCommandArgsInSpanTags);
        this.includeCommandArgsInSpanTags = builder.includeCommandArgsInSpanTags;
    }

    public static BraveTracing create(brave.Tracing tracing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static BraveTracing.Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link BraveTracing}.
     *
     * @since 5.2
     */
    public static class Builder {

        private brave.Tracing tracing;

        private String serviceName = "redis";

        private Consumer<zipkin2.Endpoint.Builder> endpointCustomizer = it -> {
        };

        private BiConsumer<RedisCommand<Object, Object, Object>, Span> spanCustomizer = (command, span) -> {
        };

        private boolean includeCommandArgsInSpanTags = true;

        private Builder() {
        }

        public Builder tracing(brave.Tracing tracing) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder serviceName(String serviceName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder excludeCommandArgsFromSpanTags() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder includeCommandArgsInSpanTags(boolean includeCommandArgsInSpanTags) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder endpointCustomizer(Consumer<zipkin2.Endpoint.Builder> endpointCustomizer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder spanCustomizer(Consumer<brave.Span> spanCustomizer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder spanCustomizer(BiConsumer<RedisCommand<Object, Object, Object>, brave.Span> spanCustomizer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BraveTracing build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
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
    public TracerProvider getTracerProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TraceContextProvider initialTraceContextProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Endpoint createEndpoint(SocketAddress socketAddress) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Brave-specific implementation of {@link Tracer}.
     */
    static class BraveTracer extends Tracer {

        private final brave.Tracing tracing;

        private final BraveTracingOptions tracingOptions;

        private final boolean includeCommandArgsInSpanTags;

        BraveTracer(brave.Tracing tracing, BraveTracingOptions tracingOptions, boolean includeCommandArgsInSpanTags) {
            this.tracing = tracing;
            this.tracingOptions = tracingOptions;
            this.includeCommandArgsInSpanTags = includeCommandArgsInSpanTags;
        }

        @Override
        public Span nextSpan() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Span nextSpan(TraceContext traceContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Span postProcessSpan(brave.Span span) {
            if (span == null || span.isNoop()) {
                return NoOpTracing.NoOpSpan.INSTANCE;
            }
            return new BraveSpan(span.kind(brave.Span.Kind.CLIENT), this.tracingOptions, includeCommandArgsInSpanTags);
        }
    }

    /**
     * Brave-specific {@link io.lettuce.core.tracing.Tracer.Span}.
     */
    static class BraveSpan extends Tracer.Span {

        private final brave.Span span;

        private final BraveTracingOptions tracingOptions;

        private final boolean includeCommandArgsInSpanTags;

        BraveSpan(Span span, BraveTracingOptions tracingOptions, boolean includeCommandArgsInSpanTags) {
            this.span = span;
            this.tracingOptions = tracingOptions;
            this.includeCommandArgsInSpanTags = includeCommandArgsInSpanTags;
        }

        @Override
        public BraveSpan start(RedisCommand<?, ?, ?> command) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BraveSpan name(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BraveSpan annotate(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BraveSpan tag(String key, String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BraveSpan error(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BraveSpan remoteEndpoint(Endpoint endpoint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void finish() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public brave.Span getSpan() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * {@link Endpoint} implementation for Zipkin's {@link zipkin2.Endpoint}.
     */
    public static class BraveEndpoint implements Endpoint {

        final zipkin2.Endpoint endpoint;

        public BraveEndpoint(zipkin2.Endpoint endpoint) {
            this.endpoint = endpoint;
        }
    }

    /**
     * {@link TraceContext} implementation for Brave's {@link brave.propagation.TraceContext}.
     */
    public static class BraveTraceContext implements TraceContext {

        final brave.propagation.TraceContext traceContext;

        private BraveTraceContext(brave.propagation.TraceContext traceContext) {
            this.traceContext = traceContext;
        }

        public static BraveTraceContext create(brave.propagation.TraceContext traceContext) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    enum BraveTraceContextProvider implements TraceContextProvider {

        INSTANCE;

        @Override
        public TraceContext getTraceContext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Mono<TraceContext> getTraceContextLater() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Value object encapsulating tracing options.
     *
     * @author Mark Paluch
     * @since 5.2
     */
    static class BraveTracingOptions {

        private final String serviceName;

        private final Consumer<zipkin2.Endpoint.Builder> endpointCustomizer;

        private final BiConsumer<RedisCommand<Object, Object, Object>, brave.Span> spanCustomizer;

        BraveTracingOptions(String serviceName, Consumer<zipkin2.Endpoint.Builder> endpointCustomizer, BiConsumer<RedisCommand<Object, Object, Object>, brave.Span> spanCustomizer) {
            this.serviceName = serviceName;
            this.endpointCustomizer = endpointCustomizer;
            this.spanCustomizer = spanCustomizer;
        }

        void customizeEndpoint(zipkin2.Endpoint.Builder builder) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        void customizeSpan(RedisCommand<?, ?, ?> command, brave.Span span) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
