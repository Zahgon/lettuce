/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represents the response from a Redis Search aggregation command (FT.AGGREGATE) or an (FT.CURSOR READ) command. This class
 * encapsulates the results of aggregation operations including grouped data, statistical computations, and cursor-based
 * pagination for large result sets.
 *
 * <p>
 * An aggregation reply contains:
 * </p>
 * <ul>
 * <li>The number of aggregation groups returned</li>
 * <li>A list of {@link SearchReply} objects, each representing an aggregation group or result set</li>
 * <li>An optional cursor ID for pagination when dealing with large aggregation results</li>
 * </ul>
 *
 * <p>
 * Aggregation operations can include:
 * </p>
 * <ul>
 * <li>Grouping by one or more fields</li>
 * <li>Statistical functions (COUNT, SUM, AVG, MIN, MAX, etc.)</li>
 * <li>Sorting and limiting results</li>
 * <li>Filtering and transformations</li>
 * </ul>
 *
 * <p>
 * For cursor-based pagination, when the result set is too large to return in a single response, Redis returns a cursor ID that
 * can be used with FT.CURSOR READ to retrieve subsequent pages.
 * </p>
 *
 * @param <K> the type of keys used in the aggregation results
 * @param <V> the type of values used in the aggregation results
 * @author Redis Ltd.
 * @since 6.8
 * @see SearchReply
 */
public class AggregationReply<K, V> {

    long aggregationGroups = 1;

    List<SearchReply<K, V>> replies = new ArrayList<>();

    /**
     * Optional Cursor metadata of the shard that created/owns the cursor. Present only when running in cluster mode, WITHCURSOR
     * was used, and the server created a cursor (cursorId > 0).
     */
    private Cursor cursor;

    /**
     * Creates a new empty AggregationReply. The reply is initialized with defaults.
     */
    public AggregationReply() {
    }

    public long getAggregationGroups() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SearchReply<K, V>> getReplies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Cursor> getCursor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCursor(Cursor cursor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setGroupCount(long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addSearchReply(SearchReply<K, V> searchReply) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Lightweight cursor handle containing the server-assigned cursor id and optional node id (cluster sticky routing).
     */
    public static class Cursor {

        private final long cursorId;

        private String nodeId;

        private Cursor(long cursorId, String nodeId) {
            this.cursorId = cursorId;
            this.nodeId = nodeId;
        }

        public static Cursor of(long cursorId, String nodeId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getCursorId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Optional<String> getNodeId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setNodeId(String nodeId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
