/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.json;

import io.lettuce.core.codec.StringCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * A wrapper around any of the implementations of the {@link JsonValue} provided by the implementation of the {@link JsonParser}
 * that is currently being used. The purpose of this class is to provide a lazy initialization mechanism and avoid any
 * deserialization in the event loop that processes the data coming from the Redis server.
 * <p>
 * This class is thread-safe and can be used in a multi-threaded environment.
 *
 * @author Tihomir Mateev
 */
class UnproccessedJsonValue implements JsonValue {

    private final Lock lock = new ReentrantLock();

    private volatile JsonValue jsonValue;

    private final JsonParser parser;

    private final ByteBuffer unprocessedData;

    /**
     * Create a new instance of the {@link UnproccessedJsonValue}.
     *
     * @param bytes the raw JSON data
     * @param theParser the {@link JsonParser} that works with the current instance
     */
    public UnproccessedJsonValue(ByteBuffer bytes, JsonParser theParser) {
        unprocessedData = bytes;
        parser = theParser;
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
    public Number asNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean asBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T toObject(Class<T> targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void lazilyDeserialize() {
        if (!isDeserialized()) {
            lock.lock();
            try {
                if (!isDeserialized()) {
                    jsonValue = parser.createJsonValue(unprocessedData);
                    if (unprocessedData != null) {
                        unprocessedData.clear();
                    }
                }
            } finally {
                lock.unlock();
            }
        }
    }

    boolean isDeserialized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
