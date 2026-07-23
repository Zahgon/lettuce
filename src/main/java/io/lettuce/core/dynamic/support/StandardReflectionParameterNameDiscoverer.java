package io.lettuce.core.dynamic.support;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/**
 * {@link ParameterNameDiscoverer} implementation which uses JDK 8's reflection facilities for introspecting parameter names
 * (based on the "-parameters" compiler flag).
 *
 * @see java.lang.reflect.Parameter#getName()
 */
public class StandardReflectionParameterNameDiscoverer implements ParameterNameDiscoverer {

    @Override
    public String[] getParameterNames(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getParameterNames(Constructor<?> ctor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
