package io.lettuce.core.failover.event;

import java.util.Collections;
import java.util.List;
import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.event.Event;
import io.lettuce.core.failover.api.StatefulRedisMultiDbConnection;

/**
 * Event that is fired when all configured databases are unhealthy and no failover target can be selected for a failover
 * attempt.
 * <p>
 * This event indicates that the MultiDbClient attempted to find a healthy database for the current failover attempt but all
 * databases were unhealthy at that time. The event may be fired multiple times as failover is retried; the
 * {@code failedAttempts} value reflects the number of failed failover attempts so far.
 *
 * @author Ivo Gaydajiev
 * @since 7.4
 */
@Experimental
public class AllDatabasesUnhealthyEvent implements Event {

    private final int failedAttempts;

    private final List<RedisURI> unhealthyDatabases;

    private final StatefulRedisMultiDbConnection<?, ?> source;

    /**
     * Creates a new {@link AllDatabasesUnhealthyEvent}.
     *
     * @param failedAttempts the number of failed failover attempts
     * @param unhealthyDatabases the list of unhealthy database URIs
     * @param source the connection that fired the event
     */
    public AllDatabasesUnhealthyEvent(int failedAttempts, List<RedisURI> unhealthyDatabases, StatefulRedisMultiDbConnection<?, ?> source) {
        this.failedAttempts = failedAttempts;
        this.unhealthyDatabases = unhealthyDatabases != null ? Collections.unmodifiableList(unhealthyDatabases) : Collections.emptyList();
        this.source = source;
    }

    public int getFailedAttempts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RedisURI> getUnhealthyDatabases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StatefulRedisMultiDbConnection<?, ?> getSource() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
