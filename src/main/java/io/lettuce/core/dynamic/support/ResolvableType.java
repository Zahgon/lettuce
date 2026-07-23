package io.lettuce.core.dynamic.support;

import java.io.Serializable;
import java.lang.reflect.*;
import java.util.*;
import io.lettuce.core.internal.LettuceStrings;
import io.lettuce.core.dynamic.support.TypeWrapper.MethodParameterTypeProvider;
import io.lettuce.core.dynamic.support.TypeWrapper.TypeProvider;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceClassUtils;

/**
 * Encapsulates a Java {@link java.lang.reflect.Type}, providing access to {@link #getSuperType() supertypes},
 * {@link #getInterfaces() interfaces}, and {@link #getGeneric(int...) generic parameters} along with the ability to ultimately
 * {@link #resolve() resolve} to a {@link java.lang.Class}.
 */
@SuppressWarnings("serial")
public class ResolvableType implements Serializable {

    /**
     * {@code ResolvableType} returned when no value is available. {@code NONE} is used in preference to {@code null} so that
     * multiple method calls can be safely chained.
     */
    public static final ResolvableType NONE = new ResolvableType(null, null, null);

    private static final ResolvableType[] EMPTY_TYPES_ARRAY = new ResolvableType[0];

    /**
     * The underlying Java type being managed (only ever {@code null} for {@link #NONE}).
     */
    private final Type type;

    /**
     * Optional provider for the type.
     */
    private final TypeProvider typeProvider;

    /**
     * The {@code VariableResolver} to use or {@code null} if no resolver is available.
     */
    private final VariableResolver variableResolver;

    /**
     * The component type for an array or {@code null} if the type should be deduced.
     */
    private final ResolvableType componentType;

    /**
     * Copy of the resolved value.
     */
    private final Class<?> resolved;

    private ResolvableType superType;

    private ResolvableType[] interfaces;

    private ResolvableType[] generics;

    /**
     * Private constructor used to create a new {@link ResolvableType} for cache key purposes, with no upfront resolution.
     */
    private ResolvableType(Type type, TypeProvider typeProvider, VariableResolver variableResolver) {
        this.type = type;
        this.typeProvider = typeProvider;
        this.variableResolver = variableResolver;
        this.componentType = null;
        this.resolved = resolveClass();
    }

    /**
     * Private constructor used to create a new {@link ResolvableType} for uncached purposes, with upfront resolution but lazily
     * calculated hash.
     */
    private ResolvableType(Type type, TypeProvider typeProvider, VariableResolver variableResolver, ResolvableType componentType) {
        this.type = type;
        this.typeProvider = typeProvider;
        this.variableResolver = variableResolver;
        this.componentType = componentType;
        this.resolved = resolveClass();
    }

    /**
     * Private constructor used to create a new {@link ResolvableType} on a {@link Class} basis. Avoids all {@code instanceof}
     * checks in order to create a straight {@link Class} wrapper.
     */
    private ResolvableType(Class<?> sourceClass) {
        this.resolved = (sourceClass != null ? sourceClass : Object.class);
        this.type = this.resolved;
        this.typeProvider = null;
        this.variableResolver = null;
        this.componentType = null;
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getRawClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInstance(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAssignableFrom(Class<?> other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAssignableFrom(ResolvableType other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isAssignableFrom(ResolvableType other, Map<Type, Type> matchedBefore) {
        LettuceAssert.notNull(other, "ResolvableType must not be null");
        // If we cannot resolve types, we are not assignable
        if (this == NONE || other == NONE) {
            return false;
        }
        // Deal with array by delegating to the component type
        if (isArray()) {
            return (other.isArray() && getComponentType().isAssignableFrom(other.getComponentType()));
        }
        if (matchedBefore != null && matchedBefore.get(this.type) == other.type) {
            return true;
        }
        // Deal with wildcard bounds
        WildcardBounds ourBounds = WildcardBounds.get(this);
        WildcardBounds typeBounds = WildcardBounds.get(other);
        // In the from X is assignable to <? extends Number>
        if (typeBounds != null) {
            return (ourBounds != null && ourBounds.isSameKind(typeBounds) && ourBounds.isAssignableFrom(typeBounds.getBounds()));
        }
        // In the form <? extends Number> is assignable to X...
        if (ourBounds != null) {
            return ourBounds.isAssignableFrom(other);
        }
        // Main assignability check about to follow
        // We're checking nested generic variables now...
        boolean exactMatch = (matchedBefore != null);
        boolean checkGenerics = true;
        Class<?> ourResolved = null;
        if (this.type instanceof TypeVariable) {
            TypeVariable<?> variable = (TypeVariable<?>) this.type;
            // Try default variable resolution
            if (this.variableResolver != null) {
                ResolvableType resolved = this.variableResolver.resolveVariable(variable);
                if (resolved != null) {
                    ourResolved = resolved.resolve();
                }
            }
            if (ourResolved == null) {
                // Try variable resolution against target type
                if (other.variableResolver != null) {
                    ResolvableType resolved = other.variableResolver.resolveVariable(variable);
                    if (resolved != null) {
                        ourResolved = resolved.resolve();
                        checkGenerics = false;
                    }
                }
            }
            if (ourResolved == null) {
                // Unresolved type variable, potentially nested -> never insist on exact match
                exactMatch = false;
            }
        }
        if (ourResolved == null) {
            ourResolved = resolve(Object.class);
        }
        Class<?> otherResolved = other.resolve(Object.class);
        // We need an exact type match for generics
        // List<CharSequence> is not assignable from List<String>
        if (exactMatch ? !ourResolved.equals(otherResolved) : !LettuceClassUtils.isAssignable(ourResolved, otherResolved)) {
            return false;
        }
        if (checkGenerics) {
            // Recursively check each generic
            ResolvableType[] ourGenerics = getGenerics();
            ResolvableType[] typeGenerics = other.as(ourResolved).getGenerics();
            if (ourGenerics.length != typeGenerics.length) {
                return false;
            }
            if (matchedBefore == null) {
                matchedBefore = new IdentityHashMap<Type, Type>(1);
            }
            matchedBefore.put(this.type, other.type);
            for (int i = 0; i < ourGenerics.length; i++) {
                if (!ourGenerics[i].isAssignableFrom(typeGenerics[i], matchedBefore)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvableType getComponentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvableType asCollection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvableType asMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvableType as(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvableType getSuperType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvableType[] getInterfaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasGenerics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isEntirelyUnresolvable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasUnresolvableGenerics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Determine whether the underlying type is a type variable that cannot be resolved through the associated variable
     * resolver.
     */
    private boolean isUnresolvableTypeVariable() {
        if (this.type instanceof TypeVariable) {
            if (this.variableResolver == null) {
                return true;
            }
            TypeVariable<?> variable = (TypeVariable<?>) this.type;
            ResolvableType resolved = this.variableResolver.resolveVariable(variable);
            if (resolved == null || resolved.isUnresolvableTypeVariable()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Determine whether the underlying type represents a wildcard without specific bounds (i.e., equal to
     * {@code ? extends Object}).
     */
    private boolean isWildcardWithoutBounds() {
        if (this.type instanceof WildcardType) {
            WildcardType wt = (WildcardType) this.type;
            if (wt.getLowerBounds().length == 0) {
                Type[] upperBounds = wt.getUpperBounds();
                if (upperBounds.length == 0 || (upperBounds.length == 1 && Object.class == upperBounds[0])) {
                    return true;
                }
            }
        }
        return false;
    }

    public ResolvableType getNested(int nestingLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvableType getNested(int nestingLevel, Map<Integer, Integer> typeIndexesPerLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvableType getGeneric(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ResolvableType[] getGenerics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?>[] resolveGenerics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?>[] resolveGenerics(Class<?> fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> resolveGeneric(int... indexes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> resolve() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> resolve(Class<?> fallback) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Class<?> resolveClass() {
        if (this.type instanceof Class || this.type == null) {
            return (Class<?>) this.type;
        }
        if (this.type instanceof GenericArrayType) {
            Class<?> resolvedComponent = getComponentType().resolve();
            return (resolvedComponent != null ? Array.newInstance(resolvedComponent, 0).getClass() : null);
        }
        return resolveType().resolve();
    }

    public ResolvableType resolveType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Type resolveBounds(Type[] bounds) {
        if ((bounds == null || bounds.length == 0) || Object.class == bounds[0]) {
            return null;
        }
        return bounds[0];
    }

    private ResolvableType resolveVariable(TypeVariable<?> variable) {
        if (this.type instanceof TypeVariable) {
            return resolveType().resolveVariable(variable);
        }
        if (this.type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) this.type;
            TypeVariable<?>[] variables = resolve().getTypeParameters();
            for (int i = 0; i < variables.length; i++) {
                if (nullSafeEquals(variables[i].getName(), variable.getName())) {
                    Type actualType = parameterizedType.getActualTypeArguments()[i];
                    return forType(actualType, this.variableResolver);
                }
            }
            if (parameterizedType.getOwnerType() != null) {
                return forType(parameterizedType.getOwnerType(), this.variableResolver).resolveVariable(variable);
            }
        }
        if (this.variableResolver != null) {
            return this.variableResolver.resolveVariable(variable);
        }
        return null;
    }

    @Override
    public boolean equals(Object other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    VariableResolver asVariableResolver() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Custom serialization support for {@link #NONE}.
     */
    private Object readResolve() {
        return (this.type == null ? NONE : this);
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Factory methods
    public static ResolvableType forClass(Class<?> sourceClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forRawClass(Class<?> sourceClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forClass(Class<?> sourceClass, Class<?> implementationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forClassWithGenerics(Class<?> sourceClass, Class<?>... generics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forClassWithGenerics(Class<?> sourceClass, ResolvableType... generics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forMethodReturnType(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forMethodReturnType(Method method, Class<?> implementationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forMethodParameter(Method method, int parameterIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forMethodParameter(Method method, int parameterIndex, Class<?> implementationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forMethodParameter(MethodParameter methodParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forMethodParameter(MethodParameter methodParameter, ResolvableType implementationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forMethodParameter(MethodParameter methodParameter, Type targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void resolveMethodParameter(MethodParameter methodParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forArrayComponent(ResolvableType componentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ResolvableType[] forTypes(Type[] types, VariableResolver owner) {
        ResolvableType[] result = new ResolvableType[types.length];
        for (int i = 0; i < types.length; i++) {
            result[i] = forType(types[i], owner);
        }
        return result;
    }

    public static ResolvableType forType(Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forType(Type type, ResolvableType owner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ResolvableType forType(Type type, VariableResolver variableResolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static ResolvableType forType(Type type, TypeProvider typeProvider, VariableResolver variableResolver) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Strategy interface used to resolve {@link TypeVariable}s.
     */
    public interface VariableResolver extends Serializable {

        /**
         * Return the source of the resolver (used for hashCode and equals).
         */
        Object getSource();

        /**
         * Resolve the specified variable.
         *
         * @param variable the variable to resolve
         * @return the resolved variable, or {@code null} if not found
         */
        ResolvableType resolveVariable(TypeVariable<?> variable);
    }

    @SuppressWarnings("serial")
    private class DefaultVariableResolver implements VariableResolver {

        @Override
        public ResolvableType resolveVariable(TypeVariable<?> variable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getSource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @SuppressWarnings("serial")
    private static class TypeVariablesVariableResolver implements VariableResolver {

        private final TypeVariable<?>[] variables;

        private final ResolvableType[] generics;

        public TypeVariablesVariableResolver(TypeVariable<?>[] variables, ResolvableType[] generics) {
            this.variables = variables;
            this.generics = generics;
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

    private static final class SyntheticParameterizedType implements ParameterizedType, Serializable {

        private final Type rawType;

        private final Type[] typeArguments;

        public SyntheticParameterizedType(Type rawType, Type[] typeArguments) {
            this.rawType = rawType;
            this.typeArguments = typeArguments;
        }

        @Override
        public Type getOwnerType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Type getRawType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Type[] getActualTypeArguments() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Internal helper to handle bounds from {@link WildcardType}s.
     */
    private static class WildcardBounds {

        private final Kind kind;

        private final ResolvableType[] bounds;

        /**
         * Internal constructor to create a new {@link WildcardBounds} instance.
         *
         * @param kind the kind of bounds
         * @param bounds the bounds
         * @see #get(ResolvableType)
         */
        public WildcardBounds(Kind kind, ResolvableType[] bounds) {
            this.kind = kind;
            this.bounds = bounds;
        }

        public boolean isSameKind(WildcardBounds bounds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isAssignableFrom(ResolvableType... types) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean isAssignable(ResolvableType source, ResolvableType from) {
            return (this.kind == Kind.UPPER ? source.isAssignableFrom(from) : from.isAssignableFrom(source));
        }

        public ResolvableType[] getBounds() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static WildcardBounds get(ResolvableType type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The various kinds of bounds.
         */
        enum Kind {

            UPPER, LOWER
        }
    }

    /**
     * Determine if the given objects are equal, returning {@code true} if both are {@code null} or {@code false} if only one is
     * {@code null}.
     * <p>
     * Compares arrays with {@code Arrays.equals}, performing an equality check based on the array elements rather than the
     * array reference.
     *
     * @param o1 first Object to compare
     * @param o2 second Object to compare
     * @return whether the given objects are equal
     * @see java.util.Arrays#equals
     */
    private static boolean nullSafeEquals(Object o1, Object o2) {
        if (o1 == o2) {
            return true;
        }
        if (o1 == null || o2 == null) {
            return false;
        }
        if (o1.equals(o2)) {
            return true;
        }
        if (o1.getClass().isArray() && o2.getClass().isArray()) {
            if (o1 instanceof Object[] && o2 instanceof Object[]) {
                return Arrays.equals((Object[]) o1, (Object[]) o2);
            }
            if (o1 instanceof boolean[] && o2 instanceof boolean[]) {
                return Arrays.equals((boolean[]) o1, (boolean[]) o2);
            }
            if (o1 instanceof byte[] && o2 instanceof byte[]) {
                return Arrays.equals((byte[]) o1, (byte[]) o2);
            }
            if (o1 instanceof char[] && o2 instanceof char[]) {
                return Arrays.equals((char[]) o1, (char[]) o2);
            }
            if (o1 instanceof double[] && o2 instanceof double[]) {
                return Arrays.equals((double[]) o1, (double[]) o2);
            }
            if (o1 instanceof float[] && o2 instanceof float[]) {
                return Arrays.equals((float[]) o1, (float[]) o2);
            }
            if (o1 instanceof int[] && o2 instanceof int[]) {
                return Arrays.equals((int[]) o1, (int[]) o2);
            }
            if (o1 instanceof long[] && o2 instanceof long[]) {
                return Arrays.equals((long[]) o1, (long[]) o2);
            }
            if (o1 instanceof short[] && o2 instanceof short[]) {
                return Arrays.equals((short[]) o1, (short[]) o2);
            }
        }
        return false;
    }
}
