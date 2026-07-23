/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;

/**
 * Implementation of the {@link DelegateJsonObject} that delegates most of its functionality to the Jackson {@link ObjectNode}.
 *
 * @author Tihomir Mateev
 * @author Steffen Kreutz
 */
class DelegateJsonObject extends DelegateJsonValue implements JsonObject {

    DelegateJsonObject(ObjectMapper objectMapper) {
        super(new ObjectNode(JsonNodeFactory.instance), objectMapper);
    }

    DelegateJsonObject(JsonNode node, ObjectMapper objectMapper) {
        super(node, objectMapper);
    }

    @Override
    public JsonObject put(String key, JsonValue element) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonValue get(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonValue remove(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JsonObject asJsonObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
