package io.lettuce.core.failover;

import java.io.Closeable;
import java.lang.reflect.Proxy;
import java.time.Duration;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import io.lettuce.core.AbstractRedisClient;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.RedisAsyncCommandsImpl;
import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.RedisConnectionStateListener;
import io.lettuce.core.RedisReactiveCommandsImpl;
import io.lettuce.core.RedisURI;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.async.RedisAsyncCommands;
import io.lettuce.core.api.push.PushListener;
import io.lettuce.core.api.reactive.RedisReactiveCommands;
import io.lettuce.core.api.sync.RedisCommands;
import io.lettuce.core.cluster.api.sync.RedisClusterCommands;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.failover.api.CircuitBreakerStateChangeEvent;
import io.lettuce.core.failover.api.DatabaseConfig;
import io.lettuce.core.failover.api.ImmutableRedisURI;
import io.lettuce.core.failover.api.MultiDbOptions;
import io.lettuce.core.failover.api.RedisNoHealthyDatabaseException;
import io.lettuce.core.failover.api.StatefulRedisMultiDbConnection;
import io.lettuce.core.failover.event.AllDatabasesUnhealthyEvent;
import io.lettuce.core.failover.event.DatabaseSwitchEvent;
import io.lettuce.core.failover.event.SwitchReason;
import io.lettuce.core.failover.health.HealthStatusChangeEvent;
import io.lettuce.core.failover.health.HealthStatusManager;
import io.lettuce.core.internal.AbstractInvocationHandler;
import io.lettuce.core.internal.Exceptions;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.resource.ClientResources;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Stateful connection wrapper that holds multiple underlying connections and delegates to the currently active one. Command
 * interfaces (sync/async/reactive) are dynamic proxies that always target the current active connection at invocation time so
 * they remain valid across switches.
 *
 * @author Ali Takavci
 * @since 7.4
 */
@Experimental
class StatefulRedisMultiDbConnectionImpl<C extends StatefulRedisConnection<K, V>, K, V> implements StatefulRedisMultiDbConnection<K, V> {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(StatefulRedisMultiDbConnectionImpl.class);

    protected final Map<RedisURI, RedisDatabaseImpl<C>> databases;

    protected final HealthStatusManager healthStatusManager;

    // this should not be null ever after successful initialization
    protected volatile RedisDatabaseImpl<C> current;

    protected final RedisCommands<K, V> sync;

    protected final RedisAsyncCommandsImpl<K, V> async;

    protected final RedisReactiveCommandsImpl<K, V> reactive;

    protected final RedisCodec<K, V> codec;

    protected final Set<PushListener> pushListeners = ConcurrentHashMap.newKeySet();

    protected final Set<RedisConnectionStateListener> connectionStateListeners = ConcurrentHashMap.newKeySet();

    protected final DatabaseFactory<C, K, V> connectionFactory;

    private final ReadWriteLock multiDbLock = new ReentrantReadWriteLock();

    private final Lock readLock = multiDbLock.readLock();

    private final Lock writeLock = multiDbLock.writeLock();

    private final ClientResources clientResources;

    private final MultiDbOptions multiDbOptions;

    private final RedisDatabaseDeferredCompletion<C> completion;

    private final Set<Consumer<Closeable>> onCloseListeners = ConcurrentHashMap.newKeySet();

    private final ScheduledFuture<?> failbackTask;

    /**
     * Manages failover retry state when no healthy database is available. Encapsulates the retry task scheduling, attempt
     * counting, and event publishing with a lock-free, thread-safe interface.
     */
    private final FailoverRetryState failoverRetryState = new FailoverRetryState();

    /**
     * Creates a new multi-database connection with default options.
     *
     * @param initialDatabase the initial database, or {@code null} to auto-select.
     * @param connections map of database connections, must not be empty.
     * @param resources the client resources.
     * @param codec the codec for keys and values.
     * @param connectionFactory factory for creating connections, may be {@code null}.
     * @param healthStatusManager the health status manager.
     * @param completion deferred completion handler, may be {@code null}.
     */
    public StatefulRedisMultiDbConnectionImpl(RedisDatabaseImpl<C> initialDatabase, Map<RedisURI, RedisDatabaseImpl<C>> connections, ClientResources resources, RedisCodec<K, V> codec, DatabaseFactory<C, K, V> connectionFactory, HealthStatusManager healthStatusManager, RedisDatabaseDeferredCompletion<C> completion) {
        this(initialDatabase, connections, resources, codec, connectionFactory, healthStatusManager, completion, MultiDbOptions.create());
    }

    /**
     * Creates a new multi-database connection with the specified options.
     *
     * @param initialDatabase the initial database, or {@code null} to auto-select.
     * @param connections map of database connections, must not be empty.
     * @param resources the client resources.
     * @param codec the codec for keys and values.
     * @param connectionFactory factory for creating connections, may be {@code null}.
     * @param healthStatusManager the health status manager, must not be {@code null}.
     * @param completion deferred completion handler, may be {@code null}.
     * @param multiDbOptions the multi-database options, must not be {@code null}.
     */
    public StatefulRedisMultiDbConnectionImpl(RedisDatabaseImpl<C> initialDatabase, Map<RedisURI, RedisDatabaseImpl<C>> connections, ClientResources resources, RedisCodec<K, V> codec, DatabaseFactory<C, K, V> connectionFactory, HealthStatusManager healthStatusManager, RedisDatabaseDeferredCompletion<C> completion, MultiDbOptions multiDbOptions) {
        if (connections == null || connections.isEmpty()) {
            throw new IllegalArgumentException("connections must not be empty");
        }
        LettuceAssert.notNull(healthStatusManager, "healthStatusManager must not be null");
        LettuceAssert.notNull(multiDbOptions, "multiDbOptions must not be null");
        this.databases = new ConcurrentHashMap<>(connections);
        this.clientResources = resources;
        this.codec = codec;
        this.connectionFactory = connectionFactory;
        this.healthStatusManager = healthStatusManager;
        this.multiDbOptions = multiDbOptions;
        // Set current BEFORE registering listeners to avoid race condition where
        // onHealthStatusChange or onCircuitBreakerStateChange are triggered before current is set
        if (initialDatabase == null) {
            this.current = getNextHealthyDatabase(null);
        } else {
            this.current = initialDatabase;
        }
        LettuceAssert.notNull(current, "InitialDatabase must not be null");
        // Now register listeners - they can safely access current
        databases.values().forEach(db -> db.getCircuitBreaker().addListener(this::onCircuitBreakerStateChange));
        databases.values().forEach(db -> healthStatusManager.registerListener(db.getRedisURI(), this::onHealthStatusChange));
        // Re-validate that current is still healthy after registering listeners
        // This handles the case where the initial database became unhealthy between selection and listener registration
        RedisDatabaseImpl<C> instance = current;
        if (!instance.isHealthy()) {
            failoverFrom(instance, SwitchReason.FORCED);
            // if still unhealthy after failoverFrom, lets stop here
            if (!current.isHealthy()) {
                // remove listeners as we are going to throw an exception
                databases.values().forEach(db -> db.getCircuitBreaker().removeListener(this::onCircuitBreakerStateChange));
                databases.values().forEach(db -> healthStatusManager.unregisterListener(db.getRedisURI(), this::onHealthStatusChange));
                throw new IllegalStateException("No healthy database available");
            }
        }
        this.async = newRedisAsyncCommandsImpl();
        this.sync = newRedisSyncCommandsImpl();
        this.reactive = newRedisReactiveCommandsImpl();
        this.completion = completion;
        if (completion != null) {
            completion.whenComplete(this::onDatabaseCompletion);
        }
        // Start periodic failback checker
        if (multiDbOptions.isFailbackSupported()) {
            Duration failbackInterval = multiDbOptions.getFailbackCheckInterval();
            this.failbackTask = resources.eventExecutorGroup().scheduleAtFixedRate(this::periodicFailbackCheck, failbackInterval.toMillis(), failbackInterval.toMillis(), TimeUnit.MILLISECONDS);
        } else {
            this.failbackTask = null;
        }
    }

    private void onDatabaseCompletion(RedisDatabaseImpl<C> db, Throwable e) {
        if (db != null) {
            doByExclusiveLock(() -> {
                databases.putIfAbsent(db.getRedisURI(), db);
            });
            logger.info("Async database connection completed successfully for {}", db.getRedisURI());
        } else if (e != null) {
            logger.error("Async database connection failed: {}", e.getMessage(), e);
        }
    }

    private void onCircuitBreakerStateChange(CircuitBreakerStateChangeEvent event) {
        if (logger.isInfoEnabled()) {
            logger.info("Circuit breaker id {} status changed from {} to {}", event.getCircuitBreaker().getId(), event.getPreviousState(), event.getNewState());
        }
        if (logger.isDebugEnabled()) {
            RedisDatabaseImpl<C> database = databases.values().stream().filter(db -> db.getCircuitBreaker() == event.getCircuitBreaker()).findAny().orElse(null);
            if (database != null) {
                logger.debug("Circuit breaker {} running for {} changed state from {} to {}\nCurrent database at the moment is {}", event.getCircuitBreaker().getId(), database.getId(), event.getPreviousState(), event.getNewState(), current.getId());
            }
        }
        RedisDatabaseImpl<C> fromDb = current;
        if (!event.getNewState().isClosed() && event.getCircuitBreaker() == fromDb.getCircuitBreaker()) {
            if (logger.isInfoEnabled()) {
                logger.info("Circuit breaker {} running for {} changed state from {} to {}", event.getCircuitBreaker().getId(), fromDb.getId(), event.getPreviousState(), event.getNewState());
            }
            // Start grace period for the database we're failing over from
            fromDb.startGracePeriod(multiDbOptions.getGracePeriod());
            failoverFrom(fromDb, SwitchReason.CIRCUIT_BREAKER);
        }
    }

    private void onHealthStatusChange(HealthStatusChangeEvent event) {
        if (logger.isInfoEnabled()) {
            logger.info("Health status changed for {} from {} to {}", event.getEndpoint(), event.getOldStatus(), event.getNewStatus());
        }
        RedisDatabaseImpl<C> database = databases.get(event.getEndpoint());
        if (database == null) {
            logger.warn("Health status changed for unknown database: {}", event.getEndpoint());
            return;
        }
        RedisDatabaseImpl<C> fromDb = current;
        if (!event.getNewStatus().isHealthy() && fromDb == database) {
            logger.info("Current database {} became unhealthy, initiating failover", database.getId());
            // Start grace period for the database we're failing over from
            fromDb.startGracePeriod(multiDbOptions.getGracePeriod());
            failoverFrom(fromDb, SwitchReason.HEALTH_CHECK);
        }
    }

    /**
     * Maximum number of failover recursion attempts to prevent infinite loops and stack overflow.
     * <p>
     * This limit covers both:
     * <ul>
     * <li>Retry attempts when a switch operation fails</li>
     * <li>Cascading failovers when the newly selected database becomes unhealthy during the switch</li>
     * </ul>
     * <p>
     * The value of 10 is chosen as a safety net to prevent potential infinite loops in pathological scenarios where all
     * databases are unhealthy or rapidly changing state. In normal operation, failover should succeed within 1-2 attempts.
     */
    private static final int MAX_FAILOVER_RECURSION = 10;

    private void failoverFrom(RedisDatabaseImpl<C> fromDb, SwitchReason reason) {
        failoverFromRecursive(fromDb, reason, 0);
    }

    private void failoverFromRecursive(RedisDatabaseImpl<C> fromDb, SwitchReason reason, int recursionAttempt) {
        if (MAX_FAILOVER_RECURSION <= recursionAttempt++) {
            logger.warn("Max failover attempts ({}) reached, staying on current database {}", MAX_FAILOVER_RECURSION, current.getId());
            return;
        }
        RedisDatabaseImpl<C> selectedDatabase = getNextHealthyDatabase(fromDb);
        if (selectedDatabase != null) {
            if (logger.isInfoEnabled()) {
                logger.info("Initiating failover from {} to {} (attempt: {})", getDatabaseId(fromDb), selectedDatabase.getId(), recursionAttempt);
            }
            if (safeSwitch(selectedDatabase, true, reason)) {
                // Reset the no-healthy-db counter on successful failover
                failoverRetryState.resetAttempts();
                if (logger.isInfoEnabled()) {
                    logger.info("Failover successful from {} to {}", getDatabaseId(fromDb), selectedDatabase.getId());
                }
                // check if we missed any events during the switch
                if (!selectedDatabase.isHealthy()) {
                    logger.warn("Database {} became unhealthy during failover, attempting cascading failover", selectedDatabase.getId());
                    failoverFromRecursive(selectedDatabase, reason, recursionAttempt);
                }
            } else {
                if (logger.isInfoEnabled()) {
                    logger.info("Failover attempt from {} to {} has failed, retrying...", getDatabaseId(fromDb), selectedDatabase.getId());
                }
                failoverFromRecursive(fromDb, reason, recursionAttempt);
            }
        } else {
            handleNoHealthyDatabaseFound(reason);
        }
    }

    private static String getDatabaseId(RedisDatabaseImpl<?> database) {
        return database == null ? "N/A" : database.getId();
    }

    /**
     * Handles the case when no healthy database is found during failover. Publishes an event to notify users and schedules a
     * retry with configurable delay. Retries indefinitely until a healthy database is found.
     * <p>
     * This method uses a lock-free approach to ensure only one retry task is scheduled at a time, preventing multiple
     * concurrent retry attempts from different threads.
     *
     * @param reason the reason for the failover
     */
    private void handleNoHealthyDatabaseFound(SwitchReason reason) {
        failoverRetryState.tryScheduleRetry(() -> failoverFrom(null, reason), multiDbOptions.getDelayInBetweenFailoverAttempts(), clientResources.eventExecutorGroup());
    }

    /**
     * Publishes an {@link AllDatabasesUnhealthyEvent} to the event bus when all databases are unhealthy.
     *
     * @param failedAttempts the number of consecutive failed failover attempts
     */
    private void publishAllDatabasesUnhealthyEvent(int failedAttempts) {
        clientResources.eventBus().publish(new AllDatabasesUnhealthyEvent(failedAttempts, databases.values().stream().map(db -> new ImmutableRedisURI(db.getRedisURI())).collect(Collectors.toList()), this));
    }

    /**
     * @param dbToExclude - if null, no database will be excluded
     * @return
     */
    private RedisDatabaseImpl<C> getNextHealthyDatabase(RedisDatabaseImpl<C> dbToExclude) {
        return databases.values().stream().filter(RedisDatabaseImpl::isHealthy).filter(DatabasePredicates.isNot(dbToExclude)).max(DatabaseComparators.byWeight).orElse(null);
    }

    /**
     * Periodically checks if a higher-priority database has become healthy and performs failback if configured.
     * <p>
     * This method is called by the failback scheduler at regular intervals. It checks if there is a higher-weighted healthy
     * database available than the current one, and if so, initiates a failback to that database.
     * <p>
     * Additionally, this method checks for databases whose circuit breaker is not closed but whose grace period has ended. For
     * such databases, it resets the circuit breaker to closed state and attempts a failover if appropriate.
     */
    private void periodicFailbackCheck() {
        try {
            RedisDatabaseImpl<C> currentDb = current;
            if (currentDb == null) {
                return;
            }
            // Find the highest-weighted healthy database
            RedisDatabaseImpl<C> highestWeightedHealthy = databases.values().stream().filter(RedisDatabaseImpl::isHealthy).max(DatabaseComparators.byWeight).orElse(null);
            // If we found a healthy database with higher weight than current, failback to it
            if (highestWeightedHealthy != null && highestWeightedHealthy != currentDb && highestWeightedHealthy.getWeight() > currentDb.getWeight()) {
                logger.info("Failback check: Found higher-priority healthy database {} (weight: {}) than current {} (weight: {})", highestWeightedHealthy.getId(), highestWeightedHealthy.getWeight(), currentDb.getId(), currentDb.getWeight());
                failoverFrom(currentDb, SwitchReason.FAILBACK);
            }
        } catch (Exception e) {
            logger.error("Error during periodic failback check", e);
        }
    }

    static class DatabaseComparators {

        public static final Comparator<RedisDatabaseImpl<?>> byWeight = Comparator.comparingDouble(RedisDatabaseImpl::getWeight);
    }

    static class DatabasePredicates {

        public static Predicate<RedisDatabaseImpl<?>> isNot(RedisDatabaseImpl<?> dbInstance) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public RedisAsyncCommands<K, V> async() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RedisCommands<K, V> newRedisSyncCommandsImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected <T> T syncHandler(Object asyncApi, Class<?>... interfaces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RedisAsyncCommandsImpl<K, V> newRedisAsyncCommandsImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisReactiveCommands<K, V> reactive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected RedisReactiveCommandsImpl<K, V> newRedisReactiveCommandsImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisCommands<K, V> sync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(RedisConnectionStateListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(RedisConnectionStateListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTimeout(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Duration getTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> RedisCommand<K, V, T> dispatch(RedisCommand<K, V, T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<RedisCommand<K, V, ?>> dispatch(Collection<? extends RedisCommand<K, V, ?>> commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean hasNoHealthyDb() {
        return databases.values().stream().noneMatch(RedisDatabaseImpl::isHealthy);
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void registerAsCloseable(final Collection<Closeable> registry) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> closeAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOpen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClientOptions getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClientResources getResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAutoFlushCommands(boolean autoFlush) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flushCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isMulti() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addListener(PushListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(PushListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisCodec<K, V> getCodec() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisURI getCurrentEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<RedisURI> getEndpoints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void switchTo(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean safeSwitch(RedisDatabaseImpl<?> database, boolean internalCall, SwitchReason reason) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void doOnSwitch(RedisDatabaseImpl<C> fromDb, RedisDatabaseImpl<C> toDb) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void publishSwitchEvent(SwitchReason reason, RedisURI fromUri, RedisURI toUri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify if the switch is possible. This method is not thread-safe and should be called within a lock.
     * <p>
     * Performs three validation checks:
     * <ol>
     * <li>Verifies both source and destination databases exist in the connection map</li>
     * <li>Verifies the requested database instance matches the registered instance for the same URI</li>
     * <li>Verifies the target database is healthy and has a closed circuit breaker</li>
     * </ol>
     *
     * @param target the requested database instance to switch to
     * @param fromDb the current database (source of the switch)
     * @param toDb the database instance registered in the connection map for the target URI
     * @param internalCall if {@code true}, validation failures return {@code false} and log messages; if {@code false},
     *        validation failures throw exceptions
     * @return {@code true} if the switch is possible and all validations pass; {@code false} if validation failed and
     *         {@code internalCall} is {@code true}
     * @throws IllegalStateException if {@code internalCall} is {@code false} and either the requested database is a different
     *         instance than registered in the connection map (same URI, different object), or the target database is unhealthy
     *         or has an open circuit breaker
     * @throws UnsupportedOperationException if {@code internalCall} is {@code false} and either the source or destination
     *         database cannot be located in the connection map
     */
    private boolean verifySwitch(RedisDatabaseImpl<?> target, RedisDatabaseImpl<C> fromDb, RedisDatabaseImpl<C> toDb, boolean internalCall) {
        if (fromDb == null || toDb == null) {
            if (internalCall) {
                logger.info("Failed to switch to database {} - source or destination endpoint not found", target.getId());
                return false;
            }
            throw new UnsupportedOperationException("Unable to switch between endpoints - the driver was not able to locate the source or destination endpoint.");
        }
        if (target != toDb) {
            if (internalCall) {
                logger.error("Same URI with different database, this should never happen in the driver. Requested database: {}, found database: {} , endpoint: {}", target.getId(), toDb.getId(), toDb.getRedisURI());
                return false;
            }
            throw new IllegalStateException("Same URI with different database, this should never happen in the driver. Requested database: " + target.getId() + ", found database: " + toDb.getId() + " , endpoint: " + toDb.getRedisURI());
        }
        // For internal calls (automatic failover/failback), check grace period
        // For external calls (forced switches), ignore grace period
        boolean canSwitchTo = internalCall ? toDb.isHealthy() : toDb.isHealthyIgnoreGracePeriod();
        if (!canSwitchTo) {
            if (internalCall) {
                logger.info("Requested database ({}) is unhealthy or circuit breaker is open. Skipping switch request.", toDb.getId());
                return false;
            }
            throw new IllegalStateException("Requested database (" + toDb.getId() + ") is unhealthy or circuit breaker is open. Skipping switch request.");
        }
        return true;
    }

    protected void doBySharedLock(Runnable operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void doByExclusiveLock(Runnable operation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisDatabaseImpl<C> getCurrentDatabase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisDatabaseImpl<C> getDatabase(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isHealthy(RedisURI endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addDatabase(RedisURI redisURI, float weight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addDatabase(DatabaseConfig databaseConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeDatabase(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Context object that holds the result of a database switch operation and the URIs involved.
     */
    static class SwitchContext {

        boolean switched;

        RedisURI fromUri;

        RedisURI toUri;
    }

    /**
     * Thread-safe holder for failover retry state. Manages the scheduled retry task and tracks consecutive failed attempts.
     * Uses a lock-free approach to ensure only one retry task is scheduled at a time.
     */
    private class FailoverRetryState {

        private final AtomicInteger attempts = new AtomicInteger(0);

        private final AtomicReference<Runnable> scheduledTask = new AtomicReference<>();

        void tryScheduleRetry(Runnable retryAction, Duration delay, ScheduledExecutorService executor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void resetAttempts() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
