/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.aggregateutils;

import java.util.Collections;
import java.util.List;
import io.lettuce.core.annotations.Experimental;

/**
 * Factory class for creating {@link Scorer} instances for text search.
 *
 * @author Aleksandar Todorov
 * @since 7.5
 * @see Scorer
 */
@Experimental
public class Scorers {

    private static Scorer simpleScorer(String name) {
        return new Scorer(name) {

            @Override
            protected List<Object> getOwnArgs() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    public static Scorer tfidf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Scorer tfidfDocNorm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Scorer bm25() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Scorer bm25Norm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Scorer dismax() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Scorer docscore() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Scorer hamming() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
