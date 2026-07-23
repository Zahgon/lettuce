/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.search.arguments.hybrid;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Argument list builder for the Redis {@code FT.HYBRID} command. Combines text search and vector similarity search with
 * configurable combination strategies and post-processing operations.
 *
 * <h3>Basic Usage:</h3>
 *
 * <pre>
 *
 * {
 *     &#64;code
 *     HybridArgs<String, String> args = HybridArgs.<String, String> builder()
 *             .search(HybridSearchArgs.<String, String> builder().query("comfortable shoes").build())
 *             .vectorSearch(HybridVectorArgs.<String, String> builder().field("@embedding").vector(vectorBlob)
 *                     .method(HybridVectorArgs.Knn.of(10)).build())
 *             .combine(Combiners.rrf().window(20).constant(60)).build();
 * }
 * </pre>
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Aleksandar Todorov
 * @since 7.2
 * @see <a href="https://redis.io/docs/latest/commands/ft.hybrid/">FT.HYBRID</a>
 * @see HybridSearchArgs
 * @see HybridVectorArgs
 * @see Combiner
 * @see Combiners
 * @see PostProcessingArgs
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class HybridArgs<K, V> {

    private final List<HybridSearchArgs<K, V>> searchArgs = new ArrayList<>();

    private final List<HybridVectorArgs<K, V>> vectorArgs = new ArrayList<>();

    private Optional<Combiner<K>> combiner = Optional.empty();

    private Optional<PostProcessingArgs<K, V>> postProcessingArgs = Optional.empty();

    private final Map<K, Object> params = new HashMap<>();

    private Optional<Duration> timeout = Optional.empty();

    public static <K, V> Builder<K, V> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for {@link HybridArgs}.
     */
    public static class Builder<K, V> {

        private final HybridArgs<K, V> instance = new HybridArgs<>();

        public HybridArgs<K, V> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> search(HybridSearchArgs<K, V> searchArgs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> vectorSearch(HybridVectorArgs<K, V> vectorArgs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> combine(Combiner<K> combiner) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> postProcessing(PostProcessingArgs<K, V> postProcessingArgs) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> param(K name, V value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> param(K name, byte[] value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder<K, V> timeout(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @SuppressWarnings("unchecked")
    public void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
