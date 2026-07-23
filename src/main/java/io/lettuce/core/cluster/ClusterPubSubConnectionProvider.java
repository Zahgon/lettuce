package io.lettuce.core.cluster;

import io.lettuce.core.ConnectionFuture;
import io.lettuce.core.RedisChannelWriter;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.cluster.models.partitions.Partitions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.cluster.pubsub.RedisClusterPubSubListener;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.pubsub.RedisPubSubAdapter;
import io.lettuce.core.pubsub.RedisPubSubListener;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import io.lettuce.core.resource.ClientResources;

/**
 * {@link ClusterConnectionProvider} to provide {@link StatefulRedisPubSubConnection}s for Redis Cluster use.
 * <p>
 * {@link StatefulRedisPubSubConnection}s provided by this {@link ClusterConnectionProvider} get a {@link RedisPubSubListener}
 * registered that propagates received events to an upstream {@link RedisClusterPubSubListener} to provide message propagation.
 * Message propagation performs a {@link RedisClusterNode} lookup to distinguish notifications between cluster nodes.
 *
 * @author Mark Paluch
 * @since 4.4
 */
class ClusterPubSubConnectionProvider<K, V> extends PooledClusterConnectionProvider<K, V> {

    private final RedisClusterClient redisClusterClient;

    private final RedisCodec<K, V> redisCodec;

    private final RedisClusterPubSubListener<K, V> notifications;

    /**
     * Creates a new {@link ClusterPubSubConnectionProvider}.
     *
     * @param redisClusterClient must not be {@code null}.
     * @param clusterWriter must not be {@code null}.
     * @param redisCodec must not be {@code null}.
     * @param notificationTarget must not be {@code null}.
     * @param clusterEventListener must not be {@code null}.
     */
    ClusterPubSubConnectionProvider(RedisClusterClient redisClusterClient, RedisChannelWriter clusterWriter, RedisCodec<K, V> redisCodec, RedisClusterPubSubListener<K, V> notificationTarget, ClusterEventListener clusterEventListener) {
        super(redisClusterClient, clusterWriter, redisCodec, clusterEventListener);
        this.redisClusterClient = redisClusterClient;
        this.redisCodec = redisCodec;
        this.notifications = notificationTarget;
    }

    @Override
    protected ClusterNodeConnectionFactory<K, V> getConnectionFactory(RedisClusterClient redisClusterClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    class PubSubNodeConnectionFactory extends AbstractClusterNodeConnectionFactory<K, V> {

        PubSubNodeConnectionFactory(ClientResources clientResources) {
            super(clientResources);
        }

        @Override
        public ConnectionFuture<StatefulRedisConnection<K, V>> apply(ConnectionKey key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @SuppressWarnings("unchecked")
    class DecoratingClusterNodeConnectionFactory implements ClusterNodeConnectionFactory<K, V> {

        private final ClusterNodeConnectionFactory<K, V> delegate;

        DecoratingClusterNodeConnectionFactory(ClusterNodeConnectionFactory<K, V> delegate) {
            this.delegate = delegate;
        }

        @Override
        public void setPartitions(Partitions partitions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ConnectionFuture<StatefulRedisConnection<K, V>> apply(ConnectionKey key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    class DelegatingRedisClusterPubSubListener extends RedisPubSubAdapter<K, V> {

        private final String nodeId;

        private final String host;

        private final int port;

        DelegatingRedisClusterPubSubListener(String nodeId) {
            this.nodeId = nodeId;
            this.host = null;
            this.port = 0;
        }

        DelegatingRedisClusterPubSubListener(String host, int port) {
            this.nodeId = null;
            this.host = host;
            this.port = port;
        }

        @Override
        public void message(K channel, V message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void message(K pattern, K channel, V message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void subscribed(K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void psubscribed(K pattern, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void unsubscribed(K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void punsubscribed(K pattern, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void smessage(K shardChannel, V message) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void ssubscribed(K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void sunsubscribed(K channel, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private RedisClusterNode getNode() {
            return nodeId != null ? getPartitions().getPartitionByNodeId(nodeId) : getPartitions().getPartition(host, port);
        }
    }
}
