package io.lettuce.core;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.Exceptions;
import reactor.core.publisher.Hooks;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;
import reactor.util.context.Context;
import io.lettuce.core.internal.LettuceFactories;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Operator utilities to handle noop subscriptions, validate request size and to cap concurrent additive operations to
 * Long.MAX_VALUE, which is generic to {@link Subscription#request(long)} handling.
 * <p>
 * This class duplicates some methods from {@link reactor.core.publisher.Operators} to be independent from Reactor API changes.
 *
 * @author Mark Paluch
 * @since 5.0
 */
class Operators {

    private static final InternalLogger LOG = InternalLoggerFactory.getInstance(Operators.class);

    /**
     * A key that can be used to store a sequence-specific {@link Hooks#onOperatorError(BiFunction)} hook in a {@link Context},
     * as a {@link BiFunction BiFunction&lt;Throwable, Object, Throwable&gt;}.
     */
    private static final String KEY_ON_OPERATOR_ERROR = "reactor.onOperatorError.local";

    private static final Field onOperatorErrorHook = findOnOperatorErrorHookField();

    private static final Supplier<Queue<Object>> queueSupplier = getQueueSupplier();

    private static Field findOnOperatorErrorHookField() {
        try {
            return AccessController.doPrivileged((PrivilegedExceptionAction<Field>) () -> {
                Field field = Hooks.class.getDeclaredField("onOperatorErrorHook");
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                return field;
            });
        } catch (PrivilegedActionException e) {
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    private static Supplier<Queue<Object>> getQueueSupplier() {
        try {
            return AccessController.doPrivileged((PrivilegedExceptionAction<Supplier<Queue<Object>>>) () -> {
                Method unbounded = Queues.class.getMethod("unbounded");
                return (Supplier) unbounded.invoke(Queues.class);
            });
        } catch (PrivilegedActionException e) {
            return LettuceFactories::newSpScQueue;
        }
    }

    static long addCap(long a, long b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> boolean request(AtomicLongFieldUpdater<T> updater, T instance, long toAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T> long addCap(AtomicLongFieldUpdater<T> updater, T instance, long toAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean validate(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void reportBadRequest(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IllegalArgumentException nullOrNegativeRequestException(long elements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Throwable onOperatorError(@Nullable Subscription subscription, Throwable error, @Nullable Object dataSignal, Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    static <T> Queue<T> newQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private static BiFunction<? super Throwable, Object, ? extends Throwable> getOnOperatorErrorHook() {
        try {
            return (BiFunction<? super Throwable, Object, ? extends Throwable>) onOperatorErrorHook.get(Hooks.class);
        } catch (ReflectiveOperationException e) {
            return null;
        }
    }
}
