package io.lettuce.core;

/**
 * @author Mark Paluch
 */
class ConnectionMetadata {

    private volatile String clientName;

    private volatile String libraryName;

    private volatile String libraryVersion;

    private volatile boolean sslEnabled;

    public ConnectionMetadata() {
    }

    public ConnectionMetadata(RedisURI uri) {
        apply(uri);
    }

    public void apply(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(ConnectionMetadata metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setClientName(String clientName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getClientName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setLibraryName(String libraryName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getLibraryName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setLibraryVersion(String libraryVersion) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getLibraryVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isSslEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setSslEnabled(boolean sslEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
