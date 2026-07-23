package io.lettuce.core.internal;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Optional;

/**
 * Collection of utility methods to lookup {@link MethodHandle}s for default interface {@link Method}s. This class is part of
 * the internal API and may change without further notice.
 *
 * @author Mark Paluch
 * @since 4.4
 */
public class DefaultMethods {

    private static final MethodHandleLookup methodHandleLookup = MethodHandleLookup.getMethodHandleLookup();

    public static MethodHandle lookupMethodHandle(Method method) throws ReflectiveOperationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Strategies for {@link MethodHandle} lookup.
     */
    enum MethodHandleLookup {

        /**
         * Open (via reflection construction of {@link Lookup}) method handle lookup. Works with Java 8 and with Java 9
         * permitting illegal access.
         */
        OPEN {

            private final Optional<Constructor<Lookup>> constructor = getLookupConstructor();

            @Override
            MethodHandle lookup(Method method) throws ReflectiveOperationException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            boolean isAvailable() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Encapsulated {@link MethodHandle} lookup working on Java 9.
         */
        ENCAPSULATED {

            Method privateLookupIn = findBridgeMethod();

            @Override
            MethodHandle lookup(Method method) throws ReflectiveOperationException {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            private Method findBridgeMethod() {
                try {
                    return MethodHandles.class.getDeclaredMethod("privateLookupIn", Class.class, Lookup.class);
                } catch (ReflectiveOperationException e) {
                    return null;
                }
            }

            private Lookup getLookup(Class<?> declaringClass) {
                Lookup lookup = MethodHandles.lookup();
                if (privateLookupIn != null) {
                    try {
                        return (Lookup) privateLookupIn.invoke(null, declaringClass, lookup);
                    } catch (ReflectiveOperationException e) {
                        return lookup;
                    }
                }
                return lookup;
            }

            @Override
            boolean isAvailable() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        /**
         * Lookup a {@link MethodHandle} given {@link Method} to look up.
         *
         * @param method must not be {@code null}.
         * @return the method handle.
         * @throws ReflectiveOperationException
         */
        abstract MethodHandle lookup(Method method) throws ReflectiveOperationException;

        /**
         * @return {@code true} if the lookup is available.
         */
        abstract boolean isAvailable();

        public static MethodHandleLookup getMethodHandleLookup() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static Optional<Constructor<Lookup>> getLookupConstructor() {
            try {
                Constructor<Lookup> constructor = Lookup.class.getDeclaredConstructor(Class.class);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
                return Optional.of(constructor);
            } catch (Exception ex) {
                // this is the signal that we are on Java 9 (encapsulated) and can't use the accessible constructor approach.
                if (ex.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
                    return Optional.empty();
                }
                throw new IllegalStateException(ex);
            }
        }
    }
}
