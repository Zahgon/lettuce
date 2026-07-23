package io.lettuce.core.failover.api;

import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.failover.CircuitBreaker;

/**
 * Event representing a circuit breaker state change.
 *
 * @author Ali Takavci
 * @since 7.4
 */
@Experimental
public class CircuitBreakerStateChangeEvent {

    private final CircuitBreaker circuitBreaker;

    private final CircuitBreaker.State previousState;

    private final CircuitBreaker.State newState;

    private final long timestamp;

    /**
     * Create a new circuit breaker state change event.
     *
     * @param circuitBreaker the circuit breaker instance
     * @param previousState the previous state
     * @param newState the new state
     */
    public CircuitBreakerStateChangeEvent(CircuitBreaker circuitBreaker, CircuitBreaker.State previousState, CircuitBreaker.State newState) {
        this.circuitBreaker = circuitBreaker;
        this.previousState = previousState;
        this.newState = newState;
        this.timestamp = System.currentTimeMillis();
    }

    public CircuitBreaker getCircuitBreaker() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CircuitBreaker.State getPreviousState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CircuitBreaker.State getNewState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
