package io.lettuce.core.dynamic.intercept;

import java.lang.reflect.Method;
import java.util.Iterator;

/**
 * Invocation context with a static call chain of {@link MethodInterceptor}s to handle method invocations.
 * <p>
 * {@link MethodInterceptorChain} is created from one or more {@link MethodInterceptor}s and compiled to a forward-only call
 * chain. A chain of {@link MethodInterceptorChain} has a head and tail context. The tail context is no-op and simply returns
 * {@code null}.
 * <p>
 * Invocations are represented as {@link PooledMethodInvocation} using thread-local pooling. An invocation lives within the
 * boundaries of a thread therefore it's safe to use thread-local object pooling.
 *
 * @author Mark Paluch
 * @since 5.0
 */
abstract class MethodInterceptorChain {

    private final ThreadLocal<PooledMethodInvocation> pool = ThreadLocal.withInitial(PooledMethodInvocation::new);

    final MethodInterceptorChain next;

    MethodInterceptorChain(MethodInterceptorChain next) {
        this.next = next;
    }

    public static Head from(Iterable<? extends MethodInterceptor> interceptors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static MethodInterceptorChain next(Iterator<? extends MethodInterceptor> iterator) {
        return iterator.hasNext() ? createContext(iterator, iterator.next()) : Tail.INSTANCE;
    }

    private static MethodInterceptorChain createContext(Iterator<? extends MethodInterceptor> iterator, MethodInterceptor interceptor) {
        return new MethodInterceptorContext(next(iterator), interceptor);
    }

    public Object invoke(Object target, Method method, Object[] args) throws Throwable {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PooledMethodInvocation getInvocation(Object target, Method method, Object[] args, MethodInterceptorChain next) {
        PooledMethodInvocation pooledMethodInvocation = pool.get();
        pooledMethodInvocation.initialize(target, method, args, next);
        return pooledMethodInvocation;
    }

    /**
     * Proceed to the next {@link MethodInterceptorChain}.
     *
     * @param invocation must not be {@code null}.
     * @return
     * @throws Throwable
     */
    abstract Object proceed(MethodInvocation invocation) throws Throwable;

    /**
     * {@link MethodInterceptorChain} using {@link MethodInterceptor} to handle invocations.
     */
    static class MethodInterceptorContext extends MethodInterceptorChain {

        private final MethodInterceptor interceptor;

        MethodInterceptorContext(MethodInterceptorChain next, MethodInterceptor interceptor) {
            super(next);
            this.interceptor = interceptor;
        }

        @Override
        Object proceed(MethodInvocation invocation) throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Head {@link MethodInterceptorChain} to delegate to the next {@link MethodInterceptorChain}.
     */
    static class Head extends MethodInterceptorChain {

        protected Head(MethodInterceptorChain next) {
            super(next);
        }

        @Override
        Object proceed(MethodInvocation invocation) throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Tail {@link MethodInterceptorChain}, no-op.
     */
    static class Tail extends MethodInterceptorChain {

        public static Tail INSTANCE = new Tail();

        private Tail() {
            super(null);
        }

        @Override
        Object proceed(MethodInvocation invocation) throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Stateful {@link MethodInvocation} using {@link MethodInterceptorChain}. The state is only valid throughout a call.
     */
    static class PooledMethodInvocation implements MethodInvocation, InvocationTargetProvider {

        private Object target;

        private Method method;

        private Object[] args;

        private MethodInterceptorChain current;

        PooledMethodInvocation() {
        }

        public void initialize(Object target, Method method, Object[] args, MethodInterceptorChain head) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void clear() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object proceed() throws Throwable {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object getInvocationTarget() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Method getMethod() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object[] getArguments() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
