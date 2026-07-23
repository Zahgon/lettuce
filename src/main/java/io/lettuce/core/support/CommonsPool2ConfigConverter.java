package io.lettuce.core.support;

import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Utility class to adapt Commons Pool 2 configuration to {@link BoundedPoolConfig}.
 *
 * @author Mark Paluch
 * @since 5.1
 */
public class CommonsPool2ConfigConverter {

    private CommonsPool2ConfigConverter() {
    }

    public static BoundedPoolConfig bounded(GenericObjectPoolConfig<?> config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
