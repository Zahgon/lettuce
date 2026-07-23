package io.lettuce.core.failover.event;

import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.event.Event;
import io.lettuce.core.failover.api.StatefulRedisMultiDbConnection;

/**
 * Event that is fired when a database switch occurs.
 *
 * @author Ivo Gaydajiev
 * @since 7.4
 */
@Experimental
public class DatabaseSwitchEvent implements Event {

    private final SwitchReason reason;

    private final RedisURI fromDb;

    private final RedisURI toDb;

    private final StatefulRedisMultiDbConnection<?, ?> source;

    public DatabaseSwitchEvent(SwitchReason reason, RedisURI fromDb, RedisURI toDb, StatefulRedisMultiDbConnection<?, ?> source) {
        this.reason = reason;
        this.fromDb = fromDb;
        this.toDb = toDb;
        this.source = source;
    }

    public SwitchReason getReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisURI getFromDb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisURI getToDb() {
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
