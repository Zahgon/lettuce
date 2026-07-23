package io.lettuce.core.support;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Stereotype;
import javax.enterprise.inject.spi.Bean;
import javax.enterprise.inject.spi.BeanManager;
import javax.enterprise.inject.spi.InjectionPoint;
import io.lettuce.core.RedisURI;
import io.lettuce.core.resource.ClientResources;

/**
 * @author Mark Paluch
 * @since 3.0
 */
abstract class AbstractCdiBean<T> implements Bean<T> {

    protected final Bean<RedisURI> redisURIBean;

    protected final Bean<ClientResources> clientResourcesBean;

    protected final BeanManager beanManager;

    protected final Set<Annotation> qualifiers;

    protected final String name;

    public AbstractCdiBean(Bean<RedisURI> redisURIBean, Bean<ClientResources> clientResourcesBean, BeanManager beanManager, Set<Annotation> qualifiers, String name) {
        this.redisURIBean = redisURIBean;
        this.clientResourcesBean = clientResourcesBean;
        this.beanManager = beanManager;
        this.qualifiers = qualifiers;
        this.name = name;
    }

    @Override
    @SuppressWarnings("unchecked")
    public Set<Type> getTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Annotation> getQualifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<? extends Annotation> getScope() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<Class<? extends Annotation>> getStereotypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isAlternative() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNullable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<InjectionPoint> getInjectionPoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
