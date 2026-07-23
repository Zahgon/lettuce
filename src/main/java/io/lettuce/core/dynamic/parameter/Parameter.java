package io.lettuce.core.dynamic.parameter;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import io.lettuce.core.dynamic.support.*;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceClassUtils;

/**
 * Abstracts a method parameter and exposes access to type and parameter information.
 *
 * @author Mark Paluch
 * @since 5.0
 */
public class Parameter {

    private final ParameterNameDiscoverer discoverer = new CompositeParameterNameDiscoverer(new StandardReflectionParameterNameDiscoverer(), new AnnotationParameterNameDiscoverer());

    private final Method method;

    private final String name;

    private final int parameterIndex;

    private final TypeInformation<?> typeInformation;

    private final MethodParameter methodParameter;

    private final Map<Class<? extends Annotation>, Annotation> annotationCache = new ConcurrentHashMap<>();

    private final Set<Class<? extends Annotation>> absentCache = ConcurrentHashMap.newKeySet();

    private final List<Annotation> annotations;

    public Parameter(Method method, int parameterIndex) {
        this.method = method;
        this.parameterIndex = parameterIndex;
        this.methodParameter = new MethodParameter(method, parameterIndex);
        this.methodParameter.initParameterNameDiscovery(discoverer);
        this.name = methodParameter.getParameterName();
        this.typeInformation = ClassTypeInformation.fromMethodParameter(method, parameterIndex);
        Annotation[] annotations = method.getParameterAnnotations()[parameterIndex];
        List<Annotation> allAnnotations = new ArrayList<>(annotations.length);
        for (Annotation annotation : annotations) {
            this.annotationCache.put(annotation.getClass(), annotation);
            allAnnotations.add(annotation);
        }
        this.annotations = Collections.unmodifiableList(allAnnotations);
    }

    @SuppressWarnings("unchecked")
    public <A extends Annotation> A findAnnotation(Class<A> annotationType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<? extends Annotation> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getParameterIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Class<?> getParameterType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TypeInformation<?> getTypeInformation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAssignableTo(Class<?> target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSpecialParameter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isBindable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
