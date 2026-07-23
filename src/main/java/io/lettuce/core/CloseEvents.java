package io.lettuce.core;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Close Events Facility. Can register/unregister CloseListener and fire a closed event to all registered listeners.
 *
 * @author Mark Paluch
 * @since 3.0
 */
class CloseEvents {

    private final Set<CloseListener> listeners = ConcurrentHashMap.newKeySet();

    public void fireEventClosed(Object resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addListener(CloseListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface CloseListener {

        void resourceClosed(Object resource);
    }
}
