package io.lettuce.core.support;

import io.lettuce.core.internal.LettuceAssert;

/**
 * Basic implementation of a pool configured through {@link BasePoolConfig}.
 *
 * @author Mark Paluch
 * @since 5.1
 */
public abstract class BasePool {

    private final boolean testOnCreate;

    private final boolean testOnAcquire;

    private final boolean testOnRelease;

    /**
     * Create a new pool given {@link BasePoolConfig}.
     *
     * @param poolConfig must not be {@code null}.
     */
    protected BasePool(BasePoolConfig poolConfig) {
        LettuceAssert.notNull(poolConfig, "PoolConfig must not be null");
        this.testOnCreate = poolConfig.isTestOnCreate();
        this.testOnAcquire = poolConfig.isTestOnAcquire();
        this.testOnRelease = poolConfig.isTestOnRelease();
    }

    public boolean isTestOnCreate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTestOnAcquire() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTestOnRelease() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static <T extends Throwable> T unknownStackTrace(T cause, Class<?> clazz, String method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
