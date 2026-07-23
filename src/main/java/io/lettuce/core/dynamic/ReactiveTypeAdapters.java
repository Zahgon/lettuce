package io.lettuce.core.dynamic;

import java.util.function.Function;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import rx.Completable;
import rx.Observable;
import rx.RxReactiveStreams;
import rx.Single;
import rx.internal.reactivestreams.PublisherAdapter;
import io.lettuce.core.dynamic.ReactiveTypes.ReactiveLibrary;
import io.lettuce.core.internal.LettuceAssert;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Maybe;

/**
 * @author Mark Paluch
 * @since 5.0
 */
class ReactiveTypeAdapters {

    static void registerIn(ConversionService conversionService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // -------------------------------------------------------------------------
    // ReactiveStreams adapters
    // -------------------------------------------------------------------------
    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link Flux}.
     */
    public enum PublisherToFluxAdapter implements Function<Publisher<?>, Flux<?>> {

        INSTANCE;

        @Override
        public Flux<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link Mono}.
     */
    public enum PublisherToMonoAdapter implements Function<Publisher<?>, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // -------------------------------------------------------------------------
    // RxJava 1 adapters
    // -------------------------------------------------------------------------
    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link Single}.
     */
    public enum PublisherToRxJava1SingleAdapter implements Function<Publisher<?>, Single<?>> {

        INSTANCE;

        @Override
        public Single<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link Completable}.
     */
    public enum PublisherToRxJava1CompletableAdapter implements Function<Publisher<?>, Completable> {

        INSTANCE;

        @Override
        public Completable apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link Observable}.
     */
    public enum PublisherToRxJava1ObservableAdapter implements Function<Publisher<?>, Observable<?>> {

        INSTANCE;

        @Override
        public Observable<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Single} to {@link Publisher}.
     */
    public enum RxJava1SingleToPublisherAdapter implements Function<Single<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Single} to {@link Mono}.
     */
    public enum RxJava1SingleToMonoAdapter implements Function<Single<?>, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Single} to {@link Publisher}.
     */
    public enum RxJava1SingleToFluxAdapter implements Function<Single<?>, Flux<?>> {

        INSTANCE;

        @Override
        public Flux<?> apply(Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Completable} to {@link Publisher}.
     */
    public enum RxJava1CompletableToPublisherAdapter implements Function<Completable, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(Completable source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Completable} to {@link Mono}.
     */
    public enum RxJava1CompletableToMonoAdapter implements Function<Completable, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(Completable source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt an {@link Observable} to {@link Publisher}.
     */
    public enum RxJava1ObservableToPublisherAdapter implements Function<Observable<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Observable} to {@link Mono}.
     */
    public enum RxJava1ObservableToMonoAdapter implements Function<Observable<?>, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Observable} to {@link Flux}.
     */
    public enum RxJava1ObservableToFluxAdapter implements Function<Observable<?>, Flux<?>> {

        INSTANCE;

        @Override
        public Flux<?> apply(Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Observable} to {@link Single}.
     */
    public enum RxJava1ObservableToSingleAdapter implements Function<Observable<?>, Single<?>> {

        INSTANCE;

        @Override
        public Single<?> apply(Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Single} to {@link Single}.
     */
    public enum RxJava1SingleToObservableAdapter implements Function<Single<?>, Observable<?>> {

        INSTANCE;

        @Override
        public Observable<?> apply(Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // -------------------------------------------------------------------------
    // RxJava 2 adapters
    // -------------------------------------------------------------------------
    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.Single}.
     */
    public enum PublisherToRxJava2SingleAdapter implements Function<Publisher<?>, io.reactivex.Single<?>> {

        INSTANCE;

        @Override
        public io.reactivex.Single<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.Completable}.
     */
    public enum PublisherToRxJava2CompletableAdapter implements Function<Publisher<?>, io.reactivex.Completable> {

        INSTANCE;

        @Override
        public io.reactivex.Completable apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.Observable}.
     */
    public enum PublisherToRxJava2ObservableAdapter implements Function<Publisher<?>, io.reactivex.Observable<?>> {

        INSTANCE;

        @Override
        public io.reactivex.Observable<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Single} to {@link Publisher}.
     */
    public enum RxJava2SingleToPublisherAdapter implements Function<io.reactivex.Single<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Single} to {@link Mono}.
     */
    public enum RxJava2SingleToMonoAdapter implements Function<io.reactivex.Single<?>, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(io.reactivex.Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Single} to {@link Publisher}.
     */
    public enum RxJava2SingleToFluxAdapter implements Function<io.reactivex.Single<?>, Flux<?>> {

        INSTANCE;

        @Override
        public Flux<?> apply(io.reactivex.Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Completable} to {@link Publisher}.
     */
    public enum RxJava2CompletableToPublisherAdapter implements Function<io.reactivex.Completable, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.Completable source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Completable} to {@link Mono}.
     */
    public enum RxJava2CompletableToMonoAdapter implements Function<io.reactivex.Completable, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(io.reactivex.Completable source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt an {@link io.reactivex.Observable} to {@link Publisher}.
     */
    public enum RxJava2ObservableToPublisherAdapter implements Function<io.reactivex.Observable<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Observable} to {@link Mono}.
     */
    public enum RxJava2ObservableToMonoAdapter implements Function<io.reactivex.Observable<?>, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(io.reactivex.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Observable} to {@link Flux}.
     */
    public enum RxJava2ObservableToFluxAdapter implements Function<io.reactivex.Observable<?>, Flux<?>> {

        INSTANCE;

        @Override
        public Flux<?> apply(io.reactivex.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.Flowable}.
     */
    public enum PublisherToRxJava2FlowableAdapter implements Function<Publisher<?>, io.reactivex.Flowable<?>> {

        INSTANCE;

        @Override
        public io.reactivex.Flowable<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Flowable} to {@link Publisher}.
     */
    public enum RxJava2FlowableToPublisherAdapter implements Function<io.reactivex.Flowable<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.Flowable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.Flowable}.
     */
    public enum PublisherToRxJava2MaybeAdapter implements Function<Publisher<?>, io.reactivex.Maybe<?>> {

        INSTANCE;

        @Override
        public io.reactivex.Maybe<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Maybe} to {@link Publisher}.
     */
    public enum RxJava2MaybeToPublisherAdapter implements Function<io.reactivex.Maybe<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.Maybe<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Maybe} to {@link Mono}.
     */
    public enum RxJava2MaybeToMonoAdapter implements Function<io.reactivex.Maybe<?>, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(io.reactivex.Maybe<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.Maybe} to {@link Flux}.
     */
    public enum RxJava2MaybeToFluxAdapter implements Function<io.reactivex.Maybe<?>, Flux<?>> {

        INSTANCE;

        @Override
        public Flux<?> apply(io.reactivex.Maybe<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Observable} to {@link Single}.
     */
    public enum RxJava2ObservableToSingleAdapter implements Function<io.reactivex.Observable<?>, io.reactivex.Single<?>> {

        INSTANCE;

        @Override
        public io.reactivex.Single<?> apply(io.reactivex.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Observable} to {@link Maybe}.
     */
    public enum RxJava2ObservableToMaybeAdapter implements Function<io.reactivex.Observable<?>, io.reactivex.Maybe<?>> {

        INSTANCE;

        @Override
        public io.reactivex.Maybe<?> apply(io.reactivex.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Single} to {@link Single}.
     */
    public enum RxJava2SingleToObservableAdapter implements Function<io.reactivex.Single<?>, io.reactivex.Observable<?>> {

        INSTANCE;

        @Override
        public io.reactivex.Observable<?> apply(io.reactivex.Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // -------------------------------------------------------------------------
    // RxJava 3 adapters
    // -------------------------------------------------------------------------
    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.Single}.
     */
    public enum PublisherToRxJava3SingleAdapter implements Function<Publisher<?>, io.reactivex.rxjava3.core.Single<?>> {

        INSTANCE;

        @Override
        public io.reactivex.rxjava3.core.Single<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.Completable}.
     */
    public enum PublisherToRxJava3CompletableAdapter implements Function<Publisher<?>, io.reactivex.rxjava3.core.Completable> {

        INSTANCE;

        @Override
        public io.reactivex.rxjava3.core.Completable apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.rxjava3.core.Observable}.
     */
    public enum PublisherToRxJava3ObservableAdapter implements Function<Publisher<?>, io.reactivex.rxjava3.core.Observable<?>> {

        INSTANCE;

        @Override
        public io.reactivex.rxjava3.core.Observable<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Single} to {@link Publisher}.
     */
    public enum RxJava3SingleToPublisherAdapter implements Function<io.reactivex.rxjava3.core.Single<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.rxjava3.core.Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Single} to {@link Mono}.
     */
    public enum RxJava3SingleToMonoAdapter implements Function<io.reactivex.rxjava3.core.Single<?>, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(io.reactivex.rxjava3.core.Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Single} to {@link Publisher}.
     */
    public enum RxJava3SingleToFluxAdapter implements Function<io.reactivex.rxjava3.core.Single<?>, Flux<?>> {

        INSTANCE;

        @Override
        public Flux<?> apply(io.reactivex.rxjava3.core.Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Completable} to {@link Publisher}.
     */
    public enum RxJava3CompletableToPublisherAdapter implements Function<io.reactivex.rxjava3.core.Completable, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.rxjava3.core.Completable source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Completable} to {@link Mono}.
     */
    public enum RxJava3CompletableToMonoAdapter implements Function<io.reactivex.rxjava3.core.Completable, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(io.reactivex.rxjava3.core.Completable source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt an {@link io.reactivex.rxjava3.core.Observable} to {@link Publisher}.
     */
    public enum RxJava3ObservableToPublisherAdapter implements Function<io.reactivex.rxjava3.core.Observable<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.rxjava3.core.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Observable} to {@link Mono}.
     */
    public enum RxJava3ObservableToMonoAdapter implements Function<io.reactivex.rxjava3.core.Observable<?>, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(io.reactivex.rxjava3.core.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Observable} to {@link Flux}.
     */
    public enum RxJava3ObservableToFluxAdapter implements Function<io.reactivex.rxjava3.core.Observable<?>, Flux<?>> {

        INSTANCE;

        @Override
        public Flux<?> apply(io.reactivex.rxjava3.core.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.rxjava3.core.Flowable}.
     */
    public enum PublisherToRxJava3FlowableAdapter implements Function<Publisher<?>, io.reactivex.rxjava3.core.Flowable<?>> {

        INSTANCE;

        @Override
        public io.reactivex.rxjava3.core.Flowable<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Flowable} to {@link Publisher}.
     */
    public enum RxJava3FlowableToPublisherAdapter implements Function<io.reactivex.rxjava3.core.Flowable<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.rxjava3.core.Flowable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Publisher} to {@link io.reactivex.rxjava3.core.Flowable}.
     */
    public enum PublisherToRxJava3MaybeAdapter implements Function<Publisher<?>, io.reactivex.rxjava3.core.Maybe<?>> {

        INSTANCE;

        @Override
        public io.reactivex.rxjava3.core.Maybe<?> apply(Publisher<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Maybe} to {@link Publisher}.
     */
    public enum RxJava3MaybeToPublisherAdapter implements Function<io.reactivex.rxjava3.core.Maybe<?>, Publisher<?>> {

        INSTANCE;

        @Override
        public Publisher<?> apply(io.reactivex.rxjava3.core.Maybe<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Maybe} to {@link Mono}.
     */
    public enum RxJava3MaybeToMonoAdapter implements Function<io.reactivex.rxjava3.core.Maybe<?>, Mono<?>> {

        INSTANCE;

        @Override
        public Mono<?> apply(io.reactivex.rxjava3.core.Maybe<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link io.reactivex.rxjava3.core.Maybe} to {@link Flux}.
     */
    public enum RxJava3MaybeToFluxAdapter implements Function<io.reactivex.rxjava3.core.Maybe<?>, Flux<?>> {

        INSTANCE;

        @Override
        public Flux<?> apply(io.reactivex.rxjava3.core.Maybe<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Observable} to {@link Single}.
     */
    public enum RxJava3ObservableToSingleAdapter implements Function<io.reactivex.rxjava3.core.Observable<?>, io.reactivex.rxjava3.core.Single<?>> {

        INSTANCE;

        @Override
        public io.reactivex.rxjava3.core.Single<?> apply(io.reactivex.rxjava3.core.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Observable} to {@link Maybe}.
     */
    public enum RxJava3ObservableToMaybeAdapter implements Function<io.reactivex.rxjava3.core.Observable<?>, io.reactivex.rxjava3.core.Maybe<?>> {

        INSTANCE;

        @Override
        public io.reactivex.rxjava3.core.Maybe<?> apply(io.reactivex.rxjava3.core.Observable<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * An adapter {@link Function} to adopt a {@link Single} to {@link Single}.
     */
    public enum RxJava3SingleToObservableAdapter implements Function<io.reactivex.rxjava3.core.Single<?>, io.reactivex.rxjava3.core.Observable<?>> {

        INSTANCE;

        @Override
        public io.reactivex.rxjava3.core.Observable<?> apply(io.reactivex.rxjava3.core.Single<?> source) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
