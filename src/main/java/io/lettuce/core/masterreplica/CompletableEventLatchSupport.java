package io.lettuce.core.masterreplica;

import java.time.Duration;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/**
 * Completable latch support expecting an number of inbound events to trigger an outbound event signalled though a
 * {@link CompletionStage}. This latch is created by specifying a number of expected events of type {@code T} or exceptions and
 * synchronized through either a timeout or receiving the matching number of events.
 * <p>
 * Inbound events can be consumed through callback hook methods. Events arriving after synchronization are dropped.
 *
 * @author Mark Paluch
 */
abstract class CompletableEventLatchSupport<T, V> {

    @SuppressWarnings("rawtypes")
    private static final AtomicIntegerFieldUpdater<CompletableEventLatchSupport> NOTIFICATIONS_UPDATER = AtomicIntegerFieldUpdater.newUpdater(CompletableEventLatchSupport.class, "notifications");

    @SuppressWarnings("rawtypes")
    private static final AtomicIntegerFieldUpdater<CompletableEventLatchSupport> GATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(CompletableEventLatchSupport.class, "gate");

    private static final int GATE_OPEN = 0;

    private static final int GATE_CLOSED = 1;

    private final int expectedCount;

    private final CompletableFuture<V> selfFuture = new CompletableFuture<>();

    private volatile ScheduledFuture<?> timeoutScheduleFuture;

    // accessed via UPDATER
    @SuppressWarnings("unused")
    private volatile int notifications = 0;

    @SuppressWarnings("unused")
    private volatile int gate = GATE_OPEN;

    /**
     * Construct a new {@link CompletableEventLatchSupport} class expecting {@code expectedCount} notifications.
     *
     * @param expectedCount
     */
    public CompletableEventLatchSupport(int expectedCount) {
        this.expectedCount = expectedCount;
    }

    public final int getExpectedCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void accept(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final void accept(Throwable throwable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void onNotification() {
        if (NOTIFICATIONS_UPDATER.incrementAndGet(this) == expectedCount) {
            ScheduledFuture<?> timeoutScheduleFuture = this.timeoutScheduleFuture;
            this.timeoutScheduleFuture = null;
            if (timeoutScheduleFuture != null) {
                timeoutScheduleFuture.cancel(false);
            }
            emit();
        }
    }

    private void emit() {
        if (GATE_UPDATER.compareAndSet(this, GATE_OPEN, GATE_CLOSED)) {
            onEmit(new Emission<V>() {

                @Override
                public void success(V value) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public void error(Throwable exception) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
        }
    }

    // Callback hooks
    protected void onAccept(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onError(Throwable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onDrop(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onDrop(Throwable value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onEmit(Emission<V> emission) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final CompletionStage<V> getOrTimeout(Duration timeout, ScheduledExecutorService timeoutExecutor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Interface to signal emission of a value or an {@link Exception}.
     *
     * @param <T>
     */
    public interface Emission<T> {

        /**
         * Complete emission successfully.
         *
         * @param value the actual value to emit.
         */
        void success(T value);

        /**
         * Complete emission with an {@link Throwable exception}.
         *
         * @param exception the error to emit.
         */
        void error(Throwable exception);
    }
}
