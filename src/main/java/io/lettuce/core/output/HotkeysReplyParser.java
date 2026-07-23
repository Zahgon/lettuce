/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.output;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import io.lettuce.core.HotkeysReply;
import io.lettuce.core.Range;
import io.lettuce.core.annotations.Experimental;

/**
 * Parser for Redis <a href="https://redis.io/commands/hotkeys">HOTKEYS GET</a> command output.
 *
 * @author Aleksandar Todorov
 * @since 7.4
 */
@Experimental
public class HotkeysReplyParser implements ComplexDataParser<HotkeysReply> {

    public static final HotkeysReplyParser INSTANCE = new HotkeysReplyParser();

    /**
     * Utility constructor.
     */
    private HotkeysReplyParser() {
    }

    @Override
    public HotkeysReply parse(ComplexData dynamicData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extract data map from ComplexData. Handles both RESP2 (array of key-value pairs) and RESP3 (map) formats. Also handles
     * the case where the response is wrapped in an outer array.
     */
    private Map<Object, Object> extractDataMap(ComplexData dynamicData) {
        // Try RESP3 map format first
        if (dynamicData.isMap()) {
            return dynamicData.getDynamicMap();
        }
        // RESP2 format: array of alternating key-value pairs
        if (dynamicData.isList()) {
            List<?> list = dynamicData.getDynamicList();
            if (list == null || list.isEmpty()) {
                return null;
            }
            // Check if the response is wrapped in an outer array (single element that is ComplexData)
            // This happens when Redis returns [[key1, val1, key2, val2, ...]]
            if (list.size() == 1 && list.get(0) instanceof ComplexData) {
                ComplexData innerData = (ComplexData) list.get(0);
                if (innerData.isMap()) {
                    return innerData.getDynamicMap();
                }
                if (innerData.isList()) {
                    list = innerData.getDynamicList();
                    if (list == null || list.isEmpty()) {
                        return null;
                    }
                }
            }
            Map<Object, Object> result = new LinkedHashMap<>();
            for (int i = 0; i < list.size(); i += 2) {
                if (i + 1 < list.size()) {
                    result.put(list.get(i), list.get(i + 1));
                }
            }
            return result;
        }
        return null;
    }

    private Long getLongValue(Map<Object, Object> data, String key) {
        Object value = data.get(key);
        if (value == null) {
            throw new IllegalArgumentException("Failed while parsing HOTKEYS GET: missing required field '" + key + "'");
        }
        return (Long) value;
    }

    private Long getLongValueOrNull(Map<Object, Object> data, String key) {
        Object value = data.get(key);
        return value != null ? (Long) value : null;
    }

    /**
     * Parse selected-slots which is an array of slot entries. Each entry can be:
     * <ul>
     * <li>A single slot: [slot] (array with 1 element)</li>
     * <li>A slot range: [start, end] (array with 2 elements)</li>
     * </ul>
     * Example: [[0, 2], [100]] means slots 0-2 (range) and slot 100 (single).
     */
    private List<Range<Integer>> parseSlotRanges(Object value) {
        if (value == null) {
            return new ArrayList<>();
        }
        if (value instanceof ComplexData) {
            List<?> list = ((ComplexData) value).getDynamicList();
            List<Range<Integer>> result = new ArrayList<>(list.size());
            for (Object item : list) {
                if (item instanceof ComplexData) {
                    List<?> range = ((ComplexData) item).getDynamicList();
                    if (range.size() == 1) {
                        // Single slot
                        int slot = ((Long) range.get(0)).intValue();
                        result.add(Range.create(slot, slot));
                    } else if (range.size() == 2) {
                        // Slot range
                        int start = ((Long) range.get(0)).intValue();
                        int end = ((Long) range.get(1)).intValue();
                        result.add(Range.create(start, end));
                    }
                }
            }
            return result;
        }
        return new ArrayList<>();
    }

    private Map<String, Long> parseKeyValueMap(Object value) {
        if (value == null) {
            return new LinkedHashMap<>();
        }
        if (value instanceof ComplexData) {
            ComplexData complexData = (ComplexData) value;
            Map<String, Long> result = new LinkedHashMap<>();
            // Handle both RESP2/RESP3 array format and RESP3 map format
            if (complexData.isMap()) {
                // RESP3 map format - direct map access
                Map<Object, Object> map = complexData.getDynamicMap();
                for (Map.Entry<Object, Object> entry : map.entrySet()) {
                    result.put((String) entry.getKey(), (Long) entry.getValue());
                }
            } else {
                // RESP2/RESP3 array format - alternating key-value pairs
                List<?> list = complexData.getDynamicList();
                for (int i = 0; i < list.size(); i += 2) {
                    String key = (String) list.get(i);
                    Long val = (Long) list.get(i + 1);
                    result.put(key, val);
                }
            }
            return result;
        }
        return new LinkedHashMap<>();
    }
}
