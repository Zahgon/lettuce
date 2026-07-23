package io.lettuce.core.support;

/**
 * Base configuration for an object pool declaring options for object validation. Typically used as base class for configuration
 * objects for specific pool implementations.
 *
 * @author Mark Paluch
 * @since 5.1
 */
public abstract class BasePoolConfig {

    /**
     * The default value for the {@code testOnCreate} configuration attribute.
     */
    public static final boolean DEFAULT_TEST_ON_CREATE = false;

    /**
     * The default value for the {@code testOnAcquire} configuration attribute.
     */
    public static final boolean DEFAULT_TEST_ON_ACQUIRE = false;

    /**
     * The default value for the {@code testOnRelease} configuration attribute.
     */
    public static final boolean DEFAULT_TEST_ON_RELEASE = false;

    private final boolean testOnCreate;

    private final boolean testOnAcquire;

    private final boolean testOnRelease;

    protected BasePoolConfig(boolean testOnCreate, boolean testOnAcquire, boolean testOnRelease) {
        this.testOnCreate = testOnCreate;
        this.testOnAcquire = testOnAcquire;
        this.testOnRelease = testOnRelease;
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

    /**
     * Builder for {@link BasePoolConfig}.
     */
    public abstract static class Builder {

        protected boolean testOnCreate = DEFAULT_TEST_ON_CREATE;

        protected boolean testOnAcquire = DEFAULT_TEST_ON_ACQUIRE;

        protected boolean testOnRelease = DEFAULT_TEST_ON_RELEASE;

        protected Builder() {
        }

        public Builder testOnCreate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder testOnCreate(boolean testOnCreate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder testOnAcquire() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder testOnAcquire(boolean testOnAcquire) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder testOnRelease() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder testOnRelease(boolean testOnRelease) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
