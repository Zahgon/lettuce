package io.lettuce.core.dynamic.support;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import io.lettuce.core.dynamic.annotation.Param;

/**
 * {@link ParameterNameDiscoverer} based on {@link Param} annotations to resolve parameter names.
 *
 * @author Mark Paluch
 */
public class AnnotationParameterNameDiscoverer implements ParameterNameDiscoverer {

    @Override
    public String[] getParameterNames(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getParameterNames(Constructor<?> ctor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String[] doGetParameterNames(Annotation[][] parameterAnnotations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
