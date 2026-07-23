package io.lettuce.core.dynamic.segment;

import io.lettuce.core.dynamic.parameter.MethodParametersAccessor;
import io.lettuce.core.dynamic.parameter.Parameter;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Value object representing a segment within a Redis Command.
 * <p>
 * A command segment is an ASCII string denoting a command, a named or an index-parameter reference.
 *
 * @author Mark Paluch
 * @since 5.0
 */
public abstract class CommandSegment {

    public static CommandSegment constant(String content) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CommandSegment namedParameter(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CommandSegment indexedParameter(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the command segment in its {@link String representation}
     */
    public abstract String asString();

    /**
     * Check whether this segment can consume the {@link Parameter} by applying parameter substitution.
     *
     * @param parameter
     * @return
     * @since 5.1.3
     */
    public abstract boolean canConsume(Parameter parameter);

    /**
     * @param parametersAccessor
     * @return
     */
    public abstract ArgumentContribution contribute(MethodParametersAccessor parametersAccessor);

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class Constant extends CommandSegment {

        private final String content;

        public Constant(String content) {
            LettuceAssert.notEmpty(content, "Constant must not be empty");
            this.content = content;
        }

        @Override
        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean canConsume(Parameter parameter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ArgumentContribution contribute(MethodParametersAccessor parametersAccessor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class NamedParameter extends CommandSegment {

        private final String name;

        public NamedParameter(String name) {
            LettuceAssert.notEmpty(name, "Parameter name must not be empty");
            this.name = name;
        }

        @Override
        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean canConsume(Parameter parameter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ArgumentContribution contribute(MethodParametersAccessor parametersAccessor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class IndexedParameter extends CommandSegment {

        private final int index;

        public IndexedParameter(int index) {
            LettuceAssert.isTrue(index >= 0, "Parameter index must be non-negative starting at 0");
            this.index = index;
        }

        @Override
        public String asString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean canConsume(Parameter parameter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ArgumentContribution contribute(MethodParametersAccessor parametersAccessor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class ArgumentContribution {

        private final int parameterIndex;

        private final Object value;

        ArgumentContribution(int parameterIndex, Object value) {
            this.parameterIndex = parameterIndex;
            this.value = value;
        }

        public int getParameterIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
