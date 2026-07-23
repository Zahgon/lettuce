/*
 * Copyright 2026-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.support.http;

import io.lettuce.core.internal.LettuceAssert;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Default implementation of {@link HttpClient.Response}.
 *
 * @author Ivo Gaydazhiev
 * @since 7.4
 */
class DefaultHttpResponse implements HttpClient.Response {

    private final int statusCode;

    private final ByteBuffer body;

    private final Map<String, String> headers;

    /**
     * Creates a new HTTP response.
     *
     * @param statusCode the HTTP status code.
     * @param body the response body as a {@link ByteBuffer}.
     * @param headers the response headers (header names are case-insensitive).
     */
    DefaultHttpResponse(int statusCode, ByteBuffer body, Map<String, String> headers) {
        LettuceAssert.notNull(body, "Body must not be null");
        LettuceAssert.notNull(headers, "Headers must not be null");
        this.statusCode = statusCode;
        this.body = body.asReadOnlyBuffer();
        this.headers = Collections.unmodifiableMap(new HashMap<>(headers));
    }

    @Override
    public int getStatusCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getResponseBody(Charset charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getHeader(CharSequence name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link DefaultHttpResponse}.
     */
    static class Builder {

        private int statusCode;

        private ByteBuffer body;

        private Map<String, String> headers = Collections.emptyMap();

        Builder statusCode(int statusCode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Builder body(ByteBuffer body) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Builder headers(Map<String, String> headers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        DefaultHttpResponse build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
