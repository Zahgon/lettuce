package io.lettuce.core.dynamic;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Future;
import org.reactivestreams.Publisher;
import io.lettuce.core.dynamic.batch.BatchExecutor;
import io.lettuce.core.dynamic.parameter.ExecutionSpecificParameters;
import io.lettuce.core.dynamic.parameter.Parameter;
import io.lettuce.core.dynamic.parameter.Parameters;
import io.lettuce.core.dynamic.support.ResolvableType;
import io.lettuce.core.dynamic.support.TypeInformation;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Abstraction of a method that is designated to execute a Redis command method. Enriches the standard {@link Method} interface
 * with specific information that is necessary to construct {@link io.lettuce.core.protocol.RedisCommand} for the method.
 *
 * @author Mark Paluch
 * @since 5.0
 */
public class DeclaredCommandMethod implements CommandMethod {

    private final Method method;

    private final ResolvableType returnType;

    private final List<Class<?>> arguments = new ArrayList<>();

    private final ExecutionSpecificParameters parameters;

    private final ResolvableType actualReturnType;

    private final boolean futureExecution;

    private final boolean reactiveExecution;

    /**
     * Create a new {@link DeclaredCommandMethod} given a {@link Method}.
     *
     * @param method must not be null.
     */
    private DeclaredCommandMethod(Method method) {
        this(method, new ExecutionSpecificParameters(method));
    }

    /**
     * Create a new {@link DeclaredCommandMethod} given a {@link Method} and {@link Parameters}.
     *
     * @param method must not be null.
     * @param parameters must not be null.
     */
    private DeclaredCommandMethod(Method method, ExecutionSpecificParameters parameters) {
        LettuceAssert.notNull(method, "Method must not be null");
        LettuceAssert.notNull(parameters, "Parameters must not be null");
        this.method = method;
        this.returnType = ResolvableType.forMethodReturnType(method);
        this.parameters = parameters;
        this.futureExecution = Future.class.isAssignableFrom(getReturnType().getRawClass());
        this.reactiveExecution = ReactiveTypes.supports(getReturnType().getRawClass());
        Collections.addAll(arguments, method.getParameterTypes());
        ResolvableType actualReturnType = this.returnType;
        while (Future.class.isAssignableFrom(actualReturnType.getRawClass())) {
            ResolvableType[] generics = actualReturnType.getGenerics();
            if (generics.length != 1) {
                break;
            }
            actualReturnType = generics[0];
        }
        this.actualReturnType = actualReturnType;
    }

    public static CommandMethod create(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Parameters<? extends Parameter> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Method getMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvableType getReturnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ResolvableType getActualReturnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <A extends Annotation> A getAnnotation(Class<A> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasAnnotation(Class<? extends Annotation> annotationClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isFutureExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReactiveExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBatchExecution() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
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
}
