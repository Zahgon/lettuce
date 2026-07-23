/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search;

import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.search.AggregationReply.Cursor;
import io.lettuce.core.output.ComplexData;
import io.lettuce.core.output.ComplexDataParser;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.List;

/**
 * Parser for Redis FT.AGGREGATE command output.
 * <p>
 * This parser converts the response from the Redis FT.AGGREGATE command into a list of {@link SearchReply} objects. The
 * FT.AGGREGATE command returns an array where each element represents a separate aggregation result that can be parsed by the
 * {@link SearchReplyParser}.
 * <p>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.8
 * @see SearchReplyParser
 * @see SearchReply
 */
public class AggregateReplyParser<K, V> implements ComplexDataParser<AggregationReply<K, V>> {

    private static final InternalLogger LOG = InternalLoggerFactory.getInstance(AggregateReplyParser.class);

    private final SearchReplyParser<K, V> searchReplyParser;

    private final boolean withCursor;

    public AggregateReplyParser(RedisCodec<K, V> codec, boolean withCursor) {
        this.searchReplyParser = new SearchReplyParser<>(codec);
        this.withCursor = withCursor;
    }

    @Override
    public AggregationReply<K, V> parse(ComplexData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
