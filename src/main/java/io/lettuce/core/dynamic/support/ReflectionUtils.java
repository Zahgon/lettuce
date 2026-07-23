package io.lettuce.core.dynamic.support;

import java.lang.reflect.*;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Simple utility class for working with the reflection API and handling reflection exceptions.
 *
 * <p>
 * Only intended for internal use.
 */
public abstract class ReflectionUtils {

    public static Object getField(Field field, Object target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method findMethod(Class<?> clazz, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Method findMethod(Class<?> clazz, String name, Class<?>... paramTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object invokeMethod(Method method, Object target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object invokeMethod(Method method, Object target, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void handleReflectionException(Exception ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void handleInvocationTargetException(InvocationTargetException ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void rethrowRuntimeException(Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void doWithMethods(Class<?> clazz, MethodCallback mc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void doWithMethods(Class<?> clazz, MethodCallback mc, MethodFilter mf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This variant retrieves {@link Class#getDeclaredMethods()} from a local cache in order to avoid the JVM's SecurityManager
     * check and defensive array copying. In addition, it also includes Java 8 default methods from locally implemented
     * interfaces, since those are effectively to be treated just like declared methods.
     *
     * @param clazz the class to introspect
     * @return the cached array of methods
     * @see Class#getDeclaredMethods()
     */
    private static Method[] getDeclaredMethods(Class<?> clazz) {
        Method[] result;
        Method[] declaredMethods = clazz.getDeclaredMethods();
        List<Method> defaultMethods = findConcreteMethodsOnInterfaces(clazz);
        if (defaultMethods != null) {
            result = new Method[declaredMethods.length + defaultMethods.size()];
            System.arraycopy(declaredMethods, 0, result, 0, declaredMethods.length);
            int index = declaredMethods.length;
            for (Method defaultMethod : defaultMethods) {
                result[index] = defaultMethod;
                index++;
            }
        } else {
            result = declaredMethods;
        }
        return result;
    }

    private static List<Method> findConcreteMethodsOnInterfaces(Class<?> clazz) {
        List<Method> result = null;
        for (Class<?> ifc : clazz.getInterfaces()) {
            for (Method ifcMethod : ifc.getMethods()) {
                if (!Modifier.isAbstract(ifcMethod.getModifiers())) {
                    if (result == null) {
                        result = new LinkedList<Method>();
                    }
                    result.add(ifcMethod);
                }
            }
        }
        return result;
    }

    public static void doWithFields(Class<?> clazz, FieldCallback fc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void doWithFields(Class<?> clazz, FieldCallback fc, FieldFilter ff) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Action to take on each method.
     */
    public interface MethodCallback {

        /**
         * Perform an operation using the given method.
         *
         * @param method the method to operate on
         */
        void doWith(Method method) throws IllegalArgumentException, IllegalAccessException;
    }

    /**
     * Callback optionally used to filter methods to be operated on by a method callback.
     */
    public interface MethodFilter {

        /**
         * Determine whether the given method matches.
         *
         * @param method the method to check
         */
        boolean matches(Method method);
    }

    /**
     * Callback interface invoked on each field in the hierarchy.
     */
    public interface FieldCallback {

        /**
         * Perform an operation using the given field.
         *
         * @param field the field to operate on
         */
        void doWith(Field field) throws IllegalArgumentException, IllegalAccessException;
    }

    /**
     * Callback optionally used to filter fields to be operated on by a field callback.
     */
    public interface FieldFilter {

        /**
         * Determine whether the given field matches.
         *
         * @param field the field to check
         */
        boolean matches(Field field);
    }
}
