package io.lettuce.core.dynamic.support;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.*;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Internal utility class that can be used to obtain wrapped {@link Serializable} variants of {@link java.lang.reflect.Type}s.
 *
 * <p>
 * {@link #forField(Field) Fields} or {@link #forMethodParameter(MethodParameter) MethodParameters} can be used as the root
 * source for a serializable type. Alternatively the {@link #forGenericSuperclass(Class) superclass},
 * {@link #forGenericInterfaces(Class) interfaces} or {@link #forTypeParameters(Class) type parameters} or a regular
 * {@link Class} can also be used as source.
 *
 * <p>
 * The returned type will either be a {@link Class} or a serializable proxy of {@link GenericArrayType},
 * {@link ParameterizedType}, {@link TypeVariable} or {@link WildcardType}. With the exception of {@link Class} (which is final)
 * calls to methods that return further {@link Type}s (for example {@link GenericArrayType#getGenericComponentType()}) will be
 * automatically wrapped.
 */
abstract class TypeWrapper {

    private static final Class<?>[] SUPPORTED_SERIALIZABLE_TYPES = { GenericArrayType.class, ParameterizedType.class, TypeVariable.class, WildcardType.class };

    public static Type forField(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Type forMethodParameter(MethodParameter methodParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("serial")
    public static Type forGenericSuperclass(final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("serial")
    public static Type[] forGenericInterfaces(final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("serial")
    public static Type[] forTypeParameters(final Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T extends Type> T unwrap(T type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Type forTypeProvider(final TypeProvider provider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Additional interface implemented by the type proxy.
     */
    interface SerializableTypeProxy {

        /**
         * Return the underlying type provider.
         */
        TypeProvider getTypeProvider();
    }

    /**
     * A {@link Serializable} interface providing access to a {@link Type}.
     */
    interface TypeProvider extends Serializable {

        /**
         * Return the (possibly non {@link Serializable}) {@link Type}.
         */
        Type getType();

        /**
         * Return the source of the type or {@code null}.
         */
        Object getSource();
    }

    /**
     * Default implementation of {@link TypeProvider} with a {@code null} source.
     */
    @SuppressWarnings("serial")
    private static abstract class DefaultTypeProvider implements TypeProvider {

        @Override
        public Object getSource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * {@link Serializable} {@link InvocationHandler} used by the proxied {@link Type}. Provides serialization support and
     * enhances any methods that return {@code Type} or {@code Type[]}.
     */
    @SuppressWarnings("serial")
    private static class TypeProxyInvocationHandler implements InvocationHandler, Serializable {

        private final TypeProvider provider;

        public TypeProxyInvocationHandler(TypeProvider provider) {
            this.provider = provider;
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * {@link TypeProvider} for {@link Type}s obtained from a {@link Field}.
     */
    @SuppressWarnings("serial")
    static class FieldTypeProvider implements TypeProvider {

        private final String fieldName;

        private final Class<?> declaringClass;

        private transient Field field;

        public FieldTypeProvider(Field field) {
            this.fieldName = field.getName();
            this.declaringClass = field.getDeclaringClass();
            this.field = field;
        }

        @Override
        public Type getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getSource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void readObject(ObjectInputStream inputStream) throws IOException, ClassNotFoundException {
            inputStream.defaultReadObject();
            try {
                this.field = this.declaringClass.getDeclaredField(this.fieldName);
            } catch (Throwable ex) {
                throw new IllegalStateException("Could not find original class structure", ex);
            }
        }
    }

    /**
     * {@link TypeProvider} for {@link Type}s obtained from a {@link MethodParameter}.
     */
    @SuppressWarnings("serial")
    static class MethodParameterTypeProvider implements TypeProvider {

        private final String methodName;

        private final Class<?>[] parameterTypes;

        private final Class<?> declaringClass;

        private final int parameterIndex;

        private transient MethodParameter methodParameter;

        public MethodParameterTypeProvider(MethodParameter methodParameter) {
            if (methodParameter.getMethod() != null) {
                this.methodName = methodParameter.getMethod().getName();
                this.parameterTypes = methodParameter.getMethod().getParameterTypes();
            } else {
                this.methodName = null;
                this.parameterTypes = methodParameter.getConstructor().getParameterTypes();
            }
            this.declaringClass = methodParameter.getDeclaringClass();
            this.parameterIndex = methodParameter.getParameterIndex();
            this.methodParameter = methodParameter;
        }

        @Override
        public Type getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getSource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void readObject(ObjectInputStream inputStream) throws IOException, ClassNotFoundException {
            inputStream.defaultReadObject();
            try {
                if (this.methodName != null) {
                    this.methodParameter = new MethodParameter(this.declaringClass.getDeclaredMethod(this.methodName, this.parameterTypes), this.parameterIndex);
                } else {
                    this.methodParameter = new MethodParameter(this.declaringClass.getDeclaredConstructor(this.parameterTypes), this.parameterIndex);
                }
            } catch (Throwable ex) {
                throw new IllegalStateException("Could not find original class structure", ex);
            }
        }
    }

    /**
     * {@link TypeProvider} for {@link Type}s obtained by invoking a no-arg method.
     */
    @SuppressWarnings("serial")
    static class MethodInvokeTypeProvider implements TypeProvider {

        private final TypeProvider provider;

        private final String methodName;

        private final int index;

        private transient Method method;

        private transient volatile Object result;

        public MethodInvokeTypeProvider(TypeProvider provider, Method method, int index) {
            this.provider = provider;
            this.methodName = method.getName();
            this.index = index;
            this.method = method;
        }

        @Override
        public Type getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getSource() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
