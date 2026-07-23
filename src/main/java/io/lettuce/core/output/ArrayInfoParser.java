/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.output;

import io.lettuce.core.array.ArrayInfo;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Parser for Redis <a href="https://redis.io/docs/latest/commands/arinfo/">ARINFO</a> command output.
 * <p>
 * Converts the response from the Redis ARINFO command (without FULL) into an {@link ArrayInfo} object. All key-value pairs are
 * collected into a map and passed to the {@link ArrayInfo} constructor, which extracts known fields and provides raw map access
 * for future-proofing.
 *
 * @author Aleksandar Todorov
 * @since 7.6
 */
public class ArrayInfoParser implements ComplexDataParser<ArrayInfo> {

    private static final InternalLogger LOG = InternalLoggerFactory.getInstance(ArrayInfoParser.class);

    public static final ArrayInfoParser INSTANCE = new ArrayInfoParser();

    private ArrayInfoParser() {
    }

    @Override
    public ArrayInfo parse(ComplexData dynamicData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Map<String, Object> toMap(List<Object> data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Object> verifyStructure(ComplexData output, String commandName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
