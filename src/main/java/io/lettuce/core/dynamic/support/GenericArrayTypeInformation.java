package io.lettuce.core.dynamic.support;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Map;

/**
 * Special {@link TypeDiscoverer} handling {@link GenericArrayType}s.
 */
class GenericArrayTypeInformation<S> extends ParentTypeAwareTypeInformation<S> {

    private final GenericArrayType type;

    /**
     * Creates a new {@link GenericArrayTypeInformation} for the given {@link GenericArrayTypeInformation} and
     * {@link TypeDiscoverer}.
     *
     * @param type must not be {@code null}.
     * @param parent must not be {@code null}.
     * @param typeVariableMap must not be {@code null}.
     */
    protected GenericArrayTypeInformation(GenericArrayType type, TypeDiscoverer<?> parent, Map<TypeVariable<?>, Type> typeVariableMap) {
        super(type, parent, typeVariableMap);
        this.type = type;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Class<S> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected TypeInformation<?> doGetComponentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
