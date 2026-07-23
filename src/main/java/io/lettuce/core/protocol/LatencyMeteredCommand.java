package io.lettuce.core.protocol;

/**
 * {@link CommandWrapper} implementation to track {@link WithLatency command latency}.
 *
 * @author Mark Paluch
 * @since 4.4
 */
class LatencyMeteredCommand<K, V, T> extends CommandWrapper<K, V, T> implements WithLatency {

    private long sentNs = -1;

    private long firstResponseNs = -1;

    private long completedNs = -1;

    public LatencyMeteredCommand(RedisCommand<K, V, T> command) {
        super(command);
    }

    @Override
    public void sent(long timeNs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void firstResponse(long timeNs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void completed(long timeNs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getSent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getFirstResponse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long getCompleted() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
