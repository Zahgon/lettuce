/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.json;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.lettuce.core.internal.LettuceAssert;
import java.nio.ByteBuffer;

/**
 * Implementation of the {@link JsonValue} that delegates most of its functionality to the Jackson {@link JsonNode}.
 *
 * @author Tihomir Mateev
 * @author Steffen Kreutz
 */
class DelegateJsonValue implements JsonValue {

    protected JsonNode node;

    protected final ObjectMapper objectMapper;

    DelegateJsonValue(JsonNode node, ObjectMapper objectMapper) {
        this.node = node;
        this.objectMapper = objectMapper;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ByteBuffer asByteBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isJsonArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonArray asJsonArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isJsonObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonObject asJsonObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String asString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean asBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Number asNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected JsonNode getNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T toObject(Class<T> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static JsonValue wrap(JsonNode root, ObjectMapper objectMapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
