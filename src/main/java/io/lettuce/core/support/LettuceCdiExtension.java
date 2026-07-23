package io.lettuce.core.support;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import javax.enterprise.event.Observes;
import javax.enterprise.inject.Default;
import javax.enterprise.inject.spi.*;
import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.cluster.RedisClusterClient;
import io.lettuce.core.internal.LettuceSets;
import io.lettuce.core.resource.ClientResources;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * A portable CDI extension which registers beans for lettuce. If there are no RedisURIs there are also no registrations for
 * {@link RedisClient RedisClients}. The extension allows to create {@link RedisClient} and {@link RedisClusterClient}
 * instances. Client instances are provided under the same qualifiers as the {@link RedisURI}. {@link ClientResources} can be
 * shared across multiple client instances (Standalone, Cluster) by providing a {@link ClientResources} bean with the same
 * qualifiers as the {@link RedisURI}.
 *
 * <h3>Example</h3>
 *
 * <pre class="code">
 * public class Producers {
 *     &#064;Produces
 *     public RedisURI redisURI() {
 *         return RedisURI.Builder.redis(&quot;localhost&quot;, 6379).build();
 *     }
 *
 *     &#064;Produces
 *     public ClientResources clientResources() {
 *         return DefaultClientResources.create()
 *     }
 *
 *     public void shutdownClientResources(@Disposes ClientResources clientResources) throws Exception {
 *         clientResources.shutdown().get();
 *     }
 * }
 * </pre>
 *
 * <pre class="code">
 * public class Consumer {
 *
 *     &#064;Inject
 *     private RedisClient client;
 *
 *     &#064;Inject
 *     private RedisClusterClient clusterClient;
 *
 * }
 * </pre>
 *
 * @author Mark Paluch
 */
public class LettuceCdiExtension implements Extension {

    private static final InternalLogger LOGGER = InternalLoggerFactory.getInstance(LettuceCdiExtension.class);

    private final Map<Set<Annotation>, Bean<RedisURI>> redisUris = new ConcurrentHashMap<>();

    private final Map<Set<Annotation>, Bean<ClientResources>> clientResources = new ConcurrentHashMap<>();

    public LettuceCdiExtension() {
        LOGGER.info("Activating CDI extension for lettuce.");
    }

    @SuppressWarnings("unchecked")
    <T> void processBean(@Observes ProcessBean<T> processBean) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void afterBeanDiscovery(@Observes AfterBeanDiscovery afterBeanDiscovery, BeanManager beanManager) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean containsDefault(Set<Annotation> qualifiers) {
        return qualifiers.stream().filter(input -> input instanceof Default).findFirst().isPresent();
    }

    private void register(AfterBeanDiscovery afterBeanDiscovery, Set<Annotation> qualifiers, Bean<?> bean) {
        LOGGER.info(String.format("Registering bean '%s' with qualifiers %s.", bean.getBeanClass().getName(), qualifiers));
        afterBeanDiscovery.addBean(bean);
    }
}
