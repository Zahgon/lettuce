/*
 * Copyright 2018-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.json.JsonValue;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.vector.QuantizationType;
import java.util.Optional;

/**
 * Argument list builder for the Redis <a href="https://redis.io/docs/latest/commands/vadd/">VADD</a> command.
 * <p>
 * This class provides options for configuring how vectors are stored and indexed, including quantization type, exploration
 * factor, attributes, and graph connectivity parameters.
 * <p>
 * Example usage:
 *
 * <pre>
 * {@code
 * VAddArgs args = VAddArgs.checkAndSet(true)
 *                     .quantizationType(QuantizationType.Q8)
 *                     .explorationFactor(200)
 *                     .attributes("{\"name\": \"Point A\", \"description\": \"First point added\"}"));
 * }
 * </pre>
 * <p>
 * {@link VAddArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Tihomir Mateev
 * @since 6.7
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class VAddArgs implements CompositeArgument {

    private Optional<Boolean> checkAndSet = Optional.empty();

    private Optional<QuantizationType> quantType = Optional.empty();

    private Optional<Long> explorationFactor = Optional.empty();

    private Optional<String> attributes = Optional.empty();

    private Optional<Long> maxNodes = Optional.empty();

    /**
     * Builder entry points for {@link VAddArgs}.
     * <p>
     * These static methods provide a convenient way to create new instances of {@link VAddArgs} with specific options set. Each
     * method creates a new instance and sets the corresponding option for the VADD command.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static VAddArgs checkAndSet(boolean checkAndSet) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static VAddArgs quantizationType(QuantizationType quantType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static VAddArgs explorationFactor(Long explorationFactor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static VAddArgs maxNodes(Long maxNodes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static VAddArgs attributes(String attributes) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public VAddArgs checkAndSet(boolean checkAndSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VAddArgs quantizationType(QuantizationType quantType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VAddArgs explorationFactor(Long explorationFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VAddArgs maxNodes(Long maxNodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VAddArgs attributes(String attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VAddArgs attributes(JsonValue attributes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
