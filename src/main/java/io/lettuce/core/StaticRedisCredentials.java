package io.lettuce.core;

import java.util.Arrays;

/**
 * Static variant of {@link RedisCredentials}.
 *
 * @author Jon Iantosca
 * @author Mark Paluch
 */
class StaticRedisCredentials implements RedisCredentials {

    private final String username;

    private final char[] password;

    StaticRedisCredentials(String username, char[] password) {
        this.username = username;
        this.password = password != null ? Arrays.copyOf(password, password.length) : null;
    }

    @Override
    public String getUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasUsername() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char[] getPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
