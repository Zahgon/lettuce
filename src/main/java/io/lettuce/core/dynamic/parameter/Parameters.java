package io.lettuce.core.dynamic.parameter;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Base class to abstract method {@link Parameter}s.
 *
 * @author Mark Paluch
 */
public abstract class Parameters<P extends Parameter> implements Iterable<P> {

    private final List<P> parameters;

    private final List<P> bindableParameters;

    /**
     * Create new {@link Parameters} given a {@link Method}.
     *
     * @param method must not be {@code null}.
     */
    public Parameters(Method method) {
        LettuceAssert.notNull(method, "Method must not be null");
        this.parameters = new ArrayList<>(method.getParameterCount());
        for (int i = 0; i < method.getParameterCount(); i++) {
            P parameter = createParameter(method, i);
            parameters.add(parameter);
        }
        this.bindableParameters = createBindableParameters();
    }

    /**
     * Create a new {@link Parameters} for given a {@link Method} at {@code parameterIndex}.
     *
     * @param method must not be {@code null}.
     * @param parameterIndex the parameter index.
     * @return the {@link Parameter}.
     */
    protected abstract P createParameter(Method method, int parameterIndex);

    /**
     * Returns {@link Parameter} instances with effectively all special parameters removed.
     *
     * @return
     */
    private List<P> createBindableParameters() {
        List<P> bindables = new ArrayList<>(parameters.size());
        for (P parameter : parameters) {
            if (parameter.isBindable()) {
                bindables.add(parameter);
            }
        }
        return bindables;
    }

    public List<P> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Parameter getBindableParameter(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<P> getBindableParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<P> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
