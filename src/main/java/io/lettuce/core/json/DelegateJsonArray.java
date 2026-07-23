/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import io.lettuce.core.internal.LettuceAssert;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Implementation of the {@link DelegateJsonArray} that delegates most of its' functionality to the Jackson {@link ArrayNode}.
 *
 * @author Tihomir Mateev
 * @author Steffen Kreutz
 * @author Ko Su
 */
class DelegateJsonArray extends DelegateJsonValue implements JsonArray {

    DelegateJsonArray(ObjectMapper objectMapper) {
        super(new ArrayNode(JsonNodeFactory.instance), objectMapper);
    }

    DelegateJsonArray(JsonNode node, ObjectMapper objectMapper) {
        super(node, objectMapper);
    }

    @Override
    public JsonArray add(JsonValue element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addAll(JsonArray element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<JsonValue> asList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonValue get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonValue getFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<JsonValue> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonValue remove(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonValue replace(int index, JsonValue newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonArray swap(int index, JsonValue newElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonArray asJsonArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
