package io.lettuce.core.dynamic.support;

import java.lang.annotation.Annotation;
import java.lang.reflect.*;
import java.util.HashMap;
import java.util.Map;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Helper class that encapsulates the specification of a method parameter, i.e. a {@link Method} or {@link Constructor} plus a
 * parameter index and a nested type index for a declared generic type. Useful as a specification object to pass along.
 */
public class MethodParameter {

    private final Method method;

    private final Constructor<?> constructor;

    private final int parameterIndex;

    private int nestingLevel = 1;

    /**
     * Map from Integer level to Integer type index
     */
    Map<Integer, Integer> typeIndexesPerLevel;

    private volatile Class<?> containingClass;

    private volatile Class<?> parameterType;

    private volatile Type genericParameterType;

    private volatile Annotation[] parameterAnnotations;

    private volatile ParameterNameDiscoverer parameterNameDiscoverer;

    private volatile String parameterName;

    /**
     * Create a new {@code MethodParameter} for the given method, with nesting level 1.
     *
     * @param method the Method to specify a parameter for
     * @param parameterIndex the index of the parameter: -1 for the method return type; 0 for the first method parameter; 1 for
     *        the second method parameter, etc.
     */
    public MethodParameter(Method method, int parameterIndex) {
        this(method, parameterIndex, 1);
    }

    /**
     * Create a new {@code MethodParameter} for the given method.
     *
     * @param method the Method to specify a parameter for
     * @param parameterIndex the index of the parameter: -1 for the method return type; 0 for the first method parameter; 1 for
     *        the second method parameter, etc.
     * @param nestingLevel the nesting level of the target type (typically 1; e.g. in case of a List of Lists, 1 would indicate
     *        the nested List, whereas 2 would indicate the element of the nested List)
     */
    public MethodParameter(Method method, int parameterIndex, int nestingLevel) {
        LettuceAssert.notNull(method, "Method must not be null");
        this.method = method;
        this.parameterIndex = parameterIndex;
        this.nestingLevel = nestingLevel;
        this.constructor = null;
    }

    /**
     * Create a new MethodParameter for the given constructor, with nesting level 1.
     *
     * @param constructor the Constructor to specify a parameter for
     * @param parameterIndex the index of the parameter
     */
    public MethodParameter(Constructor<?> constructor, int parameterIndex) {
        this(constructor, parameterIndex, 1);
    }

    /**
     * Create a new MethodParameter for the given constructor.
     *
     * @param constructor the Constructor to specify a parameter for
     * @param parameterIndex the index of the parameter
     * @param nestingLevel the nesting level of the target type (typically 1; e.g. in case of a List of Lists, 1 would indicate
     *        the nested List, whereas 2 would indicate the element of the nested List)
     */
    public MethodParameter(Constructor<?> constructor, int parameterIndex, int nestingLevel) {
        LettuceAssert.notNull(constructor, "Constructor must not be null");
        this.constructor = constructor;
        this.parameterIndex = parameterIndex;
        this.nestingLevel = nestingLevel;
        this.method = null;
    }

    /**
     * Copy constructor, resulting in an independent MethodParameter object based on the same metadata and cache state that the
     * original object was in.
     *
     * @param original the original MethodParameter object to copy from
     */
    public MethodParameter(MethodParameter original) {
        LettuceAssert.notNull(original, "Original must not be null");
        this.method = original.method;
        this.constructor = original.constructor;
        this.parameterIndex = original.parameterIndex;
        this.nestingLevel = original.nestingLevel;
        this.typeIndexesPerLevel = original.typeIndexesPerLevel;
        this.containingClass = original.containingClass;
        this.parameterType = original.parameterType;
        this.genericParameterType = original.genericParameterType;
        this.parameterAnnotations = original.parameterAnnotations;
        this.parameterNameDiscoverer = original.parameterNameDiscoverer;
        this.parameterName = original.parameterName;
    }

    public Method getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Constructor<?> getConstructor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Member getMember() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AnnotatedElement getAnnotatedElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getDeclaringClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getParameterIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void increaseNestingLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void decreaseNestingLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNestingLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTypeIndexForCurrentLevel(int typeIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTypeIndexForCurrentLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getTypeIndexForLevel(int nestingLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Obtain the (lazily constructed) type-indexes-per-level Map.
     */
    private Map<Integer, Integer> getTypeIndexesPerLevel() {
        if (this.typeIndexesPerLevel == null) {
            this.typeIndexesPerLevel = new HashMap<Integer, Integer>(4);
        }
        return this.typeIndexesPerLevel;
    }

    void setContainingClass(Class<?> containingClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getContainingClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setParameterType(Class<?> parameterType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getParameterType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getGenericParameterType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getNestedParameterType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getNestedGenericParameterType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Annotation[] getMethodAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <A extends Annotation> A getMethodAnnotation(Class<A> annotationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Annotation[] getParameterAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public <T extends Annotation> T getParameterAnnotation(Class<T> annotationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasParameterAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <T extends Annotation> boolean hasParameterAnnotation(Class<T> annotationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void initParameterNameDiscovery(ParameterNameDiscoverer parameterNameDiscoverer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getParameterName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected <A extends Annotation> A adaptAnnotation(A annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Annotation[] adaptAnnotationArray(Annotation[] annotations) {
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

    public static MethodParameter forMethodOrConstructor(Object methodOrConstructor, int parameterIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
