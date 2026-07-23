package io.lettuce.core.dynamic.support;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.*;
import io.lettuce.core.internal.LettuceStrings;

/**
 * Base class for all types that include parametrization of some kind. Crucial as we have to take note of the parent class we
 * will have to resolve generic parameters against.
 */
class ParametrizedTypeInformation<T> extends ParentTypeAwareTypeInformation<T> {

    private final ParameterizedType type;

    private Boolean resolved;

    /**
     * Creates a new {@link ParametrizedTypeInformation} for the given {@link Type} and parent {@link TypeDiscoverer}.
     *
     * @param type must not be {@code null}
     * @param parent must not be {@code null}
     */
    public ParametrizedTypeInformation(ParameterizedType type, TypeDiscoverer<?> parent, Map<TypeVariable<?>, Type> typeVariableMap) {
        super(type, parent, typeVariableMap);
        this.type = type;
    }

    @Override
    protected TypeInformation<?> doGetMapValueType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<TypeInformation<?>> getTypeArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAssignableFrom(TypeInformation<?> target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected TypeInformation<?> doGetComponentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isResolvedCompletely() {
        if (resolved != null) {
            return resolved;
        }
        Type[] typeArguments = type.getActualTypeArguments();
        if (typeArguments.length == 0) {
            return cacheAndReturn(false);
        }
        for (Type typeArgument : typeArguments) {
            TypeInformation<?> info = createInfo(typeArgument);
            if (info instanceof ParametrizedTypeInformation) {
                if (!((ParametrizedTypeInformation<?>) info).isResolvedCompletely()) {
                    return cacheAndReturn(false);
                }
            }
            if (!(info instanceof ClassTypeInformation)) {
                return cacheAndReturn(false);
            }
        }
        return cacheAndReturn(true);
    }

    private boolean cacheAndReturn(boolean resolved) {
        this.resolved = resolved;
        return resolved;
    }
}
