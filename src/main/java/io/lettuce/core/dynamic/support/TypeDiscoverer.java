package io.lettuce.core.dynamic.support;

import java.lang.reflect.*;
import java.util.*;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Basic {@link TypeDiscoverer} that contains basic functionality to discover property types.
 */
class TypeDiscoverer<S> implements TypeInformation<S> {

    private final Type type;

    private final Map<TypeVariable<?>, Type> typeVariableMap;

    private final int hashCode;

    private boolean componentTypeResolved = false;

    private TypeInformation<?> componentType;

    private boolean valueTypeResolved = false;

    private TypeInformation<?> valueType;

    private Class<S> resolvedType;

    /**
     * Creates a new {@link TypeDiscoverer} for the given type and type variable map.
     *
     * @param type must not be {@code null}.
     * @param typeVariableMap must not be {@code null}.
     */
    protected TypeDiscoverer(Type type, Map<TypeVariable<?>, Type> typeVariableMap) {
        LettuceAssert.notNull(type, "Type must not be null");
        LettuceAssert.notNull(typeVariableMap, "TypeVariableMap must not be null");
        this.type = type;
        this.typeVariableMap = typeVariableMap;
        this.hashCode = 17 + (31 * type.hashCode()) + (31 * typeVariableMap.hashCode());
    }

    public Map<TypeVariable<?>, Type> getTypeVariableMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "rawtypes", "unchecked", "deprecation" })
    protected TypeInformation<?> createInfo(Type fieldType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    protected Class<S> resolveClass(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    protected Type resolveType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TypeInformation<?>> getParameterTypes(Constructor<?> constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<S> getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getGenericType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClassTypeInformation<?> getRawTypeInformation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeInformation<?> getActualType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeInformation<?> getMapValueType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TypeInformation<?> doGetMapValueType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCollectionLike() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final TypeInformation<?> getComponentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TypeInformation<?> doGetComponentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeInformation<?> getReturnType(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TypeInformation<?>> getParameterTypes(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeInformation<?> getSuperTypeInformation(Class<?> superType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TypeInformation<?>> getTypeArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAssignableFrom(TypeInformation<?> target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeInformation<?> getTypeArgument(Class<?> bound, int index) {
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

    @SuppressWarnings({ "serial", "rawtypes" })
    private static class TypeVariableMapVariableResolver implements ResolvableType.VariableResolver {

        private final Map<TypeVariable, Type> typeVariableMap;

        public TypeVariableMapVariableResolver(Map<TypeVariable, Type> typeVariableMap) {
            this.typeVariableMap = typeVariableMap;
        }

        @Override
        public ResolvableType resolveVariable(TypeVariable<?> variable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getSource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
