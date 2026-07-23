package io.lettuce.core.failover.api;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import io.lettuce.core.DriverInfo;
import io.lettuce.core.RedisCredentialsProvider;
import io.lettuce.core.RedisURI;
import io.lettuce.core.SslVerifyMode;
import io.lettuce.core.annotations.Experimental;

/**
 * An immutable implementation of {@link RedisURI} that prevents any modifications after construction. All setter methods throw
 * {@link UnsupportedOperationException}.
 */
@Experimental
public class ImmutableRedisURI extends RedisURI {

    private List<RedisURI> sentinels;

    public ImmutableRedisURI(RedisURI redisURI) {
        super(redisURI);
        this.sentinels = Collections.unmodifiableList(super.getSentinels().stream().map(ImmutableRedisURI::new).collect(Collectors.toList()));
    }

    @Override
    public void setHost(String host) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSentinelMasterId(String sentinelMasterId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setPort(int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSocket(String socket) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void applyAuthentication(RedisURI source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAuthentication(CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAuthentication(char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAuthentication(String username, char[] password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAuthentication(String username, CharSequence password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setCredentialsProvider(RedisCredentialsProvider credentialsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setTimeout(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDatabase(int database) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setClientName(String clientName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLibraryName(String libraryName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setDriverInfo(DriverInfo driverInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setLibraryVersion(String libraryVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void applySsl(RedisURI source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSsl(boolean ssl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVerifyPeer(boolean verifyPeer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setVerifyPeer(SslVerifyMode verifyMode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setStartTls(boolean startTls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<RedisURI> getSentinels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
