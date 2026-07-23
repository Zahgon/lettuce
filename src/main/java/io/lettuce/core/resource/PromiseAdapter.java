package io.lettuce.core.resource;

import io.netty.util.concurrent.*;

/**
 * Utility class to support netty's future handling.
 *
 * @author Mark Paluch
 * @since 3.4
 */
class PromiseAdapter {

    static Promise<Boolean> toBooleanPromise(Future<?> future) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
