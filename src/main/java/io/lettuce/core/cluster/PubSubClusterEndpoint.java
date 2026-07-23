package io.lettuce.core.cluster;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.cluster.pubsub.RedisClusterPubSubAdapter;
import io.lettuce.core.cluster.pubsub.RedisClusterPubSubListener;
import io.lettuce.core.pubsub.PubSubEndpoint;
import io.lettuce.core.pubsub.PubSubMessage;
import io.lettuce.core.resource.ClientResources;

/**
 * @author Mark Paluch
 */
public class PubSubClusterEndpoint<K, V> extends PubSubEndpoint<K, V> {

    private final List<RedisClusterPubSubListener<K, V>> clusterListeners = new CopyOnWriteArrayList<>();

    private final NotifyingMessageListener multicast = new NotifyingMessageListener();

    private final MasterMessageListener upstream = new MasterMessageListener();

    private volatile boolean nodeMessagePropagation = false;

    private volatile RedisClusterNode clusterNode;

    /**
     * Initialize a new instance that handles commands from the supplied queue.
     *
     * @param clientOptions client options for this connection, must not be {@code null}
     * @param clientResources client resources for this connection, must not be {@code null}.
     */
    public PubSubClusterEndpoint(ClientOptions clientOptions, ClientResources clientResources) {
        super(clientOptions, clientResources);
    }

    public void addListener(RedisClusterPubSubListener<K, V> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisClusterPubSubListener<K, V> getUpstreamListener() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void removeListener(RedisClusterPubSubListener<K, V> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodeMessagePropagation(boolean nodeMessagePropagation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setClusterNode(RedisClusterNode clusterNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void notifyListeners(PubSubMessage<K, V> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class MasterMessageListener extends NotifyingMessageListener {

        @Override
        public void message(RedisClusterNode node, K channel, V message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void message(RedisClusterNode node, K pattern, K channel, V message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void subscribed(RedisClusterNode node, K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void psubscribed(RedisClusterNode node, K pattern, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void unsubscribed(RedisClusterNode node, K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void punsubscribed(RedisClusterNode node, K pattern, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private class NotifyingMessageListener extends RedisClusterPubSubAdapter<K, V> {

        @Override
        public void message(RedisClusterNode node, K channel, V message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void message(RedisClusterNode node, K pattern, K channel, V message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void subscribed(RedisClusterNode node, K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void psubscribed(RedisClusterNode node, K pattern, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void unsubscribed(RedisClusterNode node, K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void punsubscribed(RedisClusterNode node, K pattern, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void smessage(RedisClusterNode node, K shardChannel, V message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void ssubscribed(RedisClusterNode node, K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void sunsubscribed(RedisClusterNode node, K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
