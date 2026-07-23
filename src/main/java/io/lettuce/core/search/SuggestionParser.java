/*
 * Copyright 2011-2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search;

import io.lettuce.core.output.ComplexData;
import io.lettuce.core.output.ComplexDataParser;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayList;
import java.util.List;

/**
 * Parser for Redis FT.SUGGET command output.
 * <p>
 * This parser converts the response from the Redis FT.SUGGET command into a list of {@link Suggestion} objects. The FT.SUGGET
 * command can return different formats depending on the options used:
 * </p>
 * <ul>
 * <li><strong>Basic format:</strong> Just the suggestion strings</li>
 * <li><strong>With WITHSCORES:</strong> Alternating suggestion strings and scores</li>
 * <li><strong>With WITHPAYLOADS:</strong> Alternating suggestion strings and payloads</li>
 * <li><strong>With both WITHSCORES and WITHPAYLOADS:</strong> Suggestion strings, scores, and payloads in sequence</li>
 * </ul>
 *
 * @param <V> Value type.
 * @author Tihomir Mateev
 * @since 6.8
 */
public class SuggestionParser<V> implements ComplexDataParser<List<Suggestion<V>>> {

    private static final InternalLogger LOG = InternalLoggerFactory.getInstance(SuggestionParser.class);

    private final boolean withScores;

    private final boolean withPayloads;

    /**
     * Create a new suggestion parser.
     *
     * @param withScores whether the response includes scores
     * @param withPayloads whether the response includes payloads
     */
    public SuggestionParser(boolean withScores, boolean withPayloads) {
        this.withScores = withScores;
        this.withPayloads = withPayloads;
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Suggestion<V>> parse(ComplexData data) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse a score value from the response.
     *
     * @param scoreObj the score object from the response
     * @return the parsed score as a Double
     */
    private Double parseScore(Object scoreObj) {
        if (scoreObj == null) {
            return null;
        }
        if (scoreObj instanceof Double) {
            return (Double) scoreObj;
        }
        return 0.0;
    }
}
