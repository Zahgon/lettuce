package io.lettuce.core.dynamic;

import java.util.*;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import rx.Completable;
import rx.Observable;
import rx.Single;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceClassUtils;

/**
 * Utility class to expose details about reactive wrapper types. This class exposes whether a reactive wrapper is supported in
 * general and whether a particular type is suitable for no-value/single-value/multi-value usage.
 * <p>
 * Supported types are discovered by their availability on the class path. This class is typically used to determine
 * multiplicity and whether a reactive wrapper type is acceptable for a specific operation.
 *
 * @author Mark Paluch
 * @since 5.0
 * @see org.reactivestreams.Publisher
 * @see rx.Single
 * @see rx.Observable
 * @see rx.Completable
 * @see io.reactivex.Single
 * @see io.reactivex.Maybe
 * @see io.reactivex.Observable
 * @see io.reactivex.Completable
 * @see io.reactivex.Flowable
 * @see io.reactivex.rxjava3.core.Single
 * @see io.reactivex.rxjava3.core.Maybe
 * @see io.reactivex.rxjava3.core.Observable
 * @see io.reactivex.rxjava3.core.Completable
 * @see io.reactivex.rxjava3.core.Flowable
 * @see Mono
 * @see Flux
 */
class ReactiveTypes {

    private static final boolean PROJECT_REACTOR_PRESENT = LettuceClassUtils.isPresent("reactor.core.publisher.Mono");

    private static final boolean RXJAVA1_PRESENT = LettuceClassUtils.isPresent("rx.Completable");

    private static final boolean RXJAVA2_PRESENT = LettuceClassUtils.isPresent("io.reactivex.Flowable");

    private static final boolean RXJAVA3_PRESENT = LettuceClassUtils.isPresent("io.reactivex.rxjava3.core.Flowable");

    private static final Map<Class<?>, Descriptor> REACTIVE_WRAPPERS;

    static {
        Map<Class<?>, Descriptor> reactiveWrappers = new LinkedHashMap<>(3);
        if (RXJAVA1_PRESENT) {
            reactiveWrappers.put(Single.class, new Descriptor(false, true, false));
            reactiveWrappers.put(Completable.class, new Descriptor(false, true, true));
            reactiveWrappers.put(Observable.class, new Descriptor(true, true, false));
        }
        if (RXJAVA2_PRESENT) {
            reactiveWrappers.put(io.reactivex.Single.class, new Descriptor(false, true, false));
            reactiveWrappers.put(io.reactivex.Maybe.class, new Descriptor(false, true, false));
            reactiveWrappers.put(io.reactivex.Completable.class, new Descriptor(false, true, true));
            reactiveWrappers.put(io.reactivex.Flowable.class, new Descriptor(true, true, false));
            reactiveWrappers.put(io.reactivex.Observable.class, new Descriptor(true, true, false));
        }
        if (RXJAVA3_PRESENT) {
            reactiveWrappers.put(io.reactivex.rxjava3.core.Single.class, new Descriptor(false, true, false));
            reactiveWrappers.put(io.reactivex.rxjava3.core.Maybe.class, new Descriptor(false, true, false));
            reactiveWrappers.put(io.reactivex.rxjava3.core.Completable.class, new Descriptor(false, true, true));
            reactiveWrappers.put(io.reactivex.rxjava3.core.Flowable.class, new Descriptor(true, true, false));
            reactiveWrappers.put(io.reactivex.rxjava3.core.Observable.class, new Descriptor(true, true, false));
        }
        if (PROJECT_REACTOR_PRESENT) {
            reactiveWrappers.put(Mono.class, new Descriptor(false, true, false));
            reactiveWrappers.put(Flux.class, new Descriptor(true, true, true));
            reactiveWrappers.put(Publisher.class, new Descriptor(true, true, true));
        }
        REACTIVE_WRAPPERS = Collections.unmodifiableMap(reactiveWrappers);
    }

    public static boolean isAvailable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isAvailable(ReactiveLibrary reactiveLibrary) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean supports(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNoValueType(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isSingleValueType(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isMultiValueType(Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection<Class<?>> getNoValueTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection<Class<?>> getSingleValueTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Collection<Class<?>> getMultiValueTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Optional<Descriptor> findDescriptor(Class<?> rhsType) {
        for (Class<?> type : REACTIVE_WRAPPERS.keySet()) {
            if (LettuceClassUtils.isAssignable(type, rhsType)) {
                return Optional.ofNullable(REACTIVE_WRAPPERS.get(type));
            }
        }
        return Optional.empty();
    }

    /**
     * Enumeration of supported reactive libraries.
     *
     * @author Mark Paluch
     */
    enum ReactiveLibrary {

        PROJECT_REACTOR, RXJAVA1, RXJAVA2, RXJAVA3
    }

    public static class Descriptor {

        private final boolean isMultiValue;

        private final boolean supportsEmpty;

        private final boolean isNoValue;

        public Descriptor(boolean isMultiValue, boolean canBeEmpty, boolean isNoValue) {
            this.isMultiValue = isMultiValue;
            this.supportsEmpty = canBeEmpty;
            this.isNoValue = isNoValue;
        }

        public boolean isMultiValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean supportsEmpty() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isNoValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
