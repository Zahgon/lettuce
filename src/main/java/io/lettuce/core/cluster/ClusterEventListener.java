package io.lettuce.core.cluster;

/**
 * Event listener for cluster state/cluster node events.
 *
 * @author Mark Paluch
 */
interface ClusterEventListener {

    default void onAskRedirection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onMovedRedirection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onReconnectAttempt(int attempt) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onUncoveredSlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void onUnknownNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ClusterEventListener NO_OP = new ClusterEventListener() {
    };
}
