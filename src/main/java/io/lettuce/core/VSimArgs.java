/*
 * Copyright 2018-2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import java.util.Optional;
import java.util.OptionalDouble;

/**
 * Argument list builder for the Redis <a href="https://redis.io/docs/latest/commands/vsim/">VSIM</a> command. Static import the
 * methods from {@link Builder} and call the methods: {@code count(…)} .
 * <p>
 * {@link VSimArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Tihomir Mateev
 * @since 6.7
 */
@SuppressWarnings("OptionalUsedAsFieldOrParameterType")
public class VSimArgs implements CompositeArgument {

    private Optional<Long> count = Optional.empty();

    private Optional<Long> explorationFactor = Optional.empty();

    private Optional<String> filter = Optional.empty();

    private Optional<Long> filterEfficiency = Optional.empty();

    private Optional<Boolean> truth = Optional.empty();

    private Optional<Boolean> noThread = Optional.empty();

    private Optional<Double> epsilon = Optional.empty();

    /**
     * Builder entry points for {@link VSimArgs}.
     * <p>
     * These static methods provide a convenient way to create new instances of {@link VSimArgs} with specific options set. Each
     * method creates a new instance and sets the corresponding option.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static VSimArgs count(Long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static VSimArgs explorationFactor(Long explorationFactor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static VSimArgs filter(String filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static VSimArgs filterEfficiency(Long filterEfficiency) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static VSimArgs truth() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static VSimArgs noThread() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public VSimArgs count(Long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VSimArgs explorationFactor(Long explorationFactor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VSimArgs filter(String filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VSimArgs filterEfficiency(Long filterEfficiency) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VSimArgs truth() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VSimArgs truth(boolean truth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VSimArgs noThread() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VSimArgs noThread(boolean noThread) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public VSimArgs epsilon(double delta) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
