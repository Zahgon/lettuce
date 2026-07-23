package io.lettuce.core.models.role;

import java.io.Serializable;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Redis replica instance.
 *
 * @author Mark Paluch
 * @since 3.0
 */
@SuppressWarnings("serial")
public class RedisReplicaInstance implements RedisInstance, Serializable {

    private ReplicationPartner upstream;

    private State state;

    public RedisReplicaInstance() {
    }

    /**
     * Constructs a {@link RedisReplicaInstance}
     *
     * @param upstream master for the replication, must not be {@code null}
     * @param state replica state, must not be {@code null}
     */
    RedisReplicaInstance(ReplicationPartner upstream, State state) {
        LettuceAssert.notNull(upstream, "Upstream must not be null");
        LettuceAssert.notNull(state, "State must not be null");
        this.upstream = upstream;
        this.state = state;
    }

    @Override
    public Role getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReplicationPartner getUpstream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public State getState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpstream(ReplicationPartner upstream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setState(State state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * State of the Replica.
     */
    public enum State {

        /**
         * Nothing to replicate.
         */
        NONE,
        /**
         * unknown state.
         */
        UNKNOWN,
        /**
         * the instance is in the handshake state.
         */
        HANDSHAKE,
        /**
         * the instance needs to connect to its master.
         */
        CONNECT,
        /**
         * the replica-master connection is in progress.
         */
        CONNECTING,
        /**
         * the master and replica are trying to perform the synchronization.
         */
        SYNC,
        /**
         * the replica is online.
         */
        CONNECTED
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
