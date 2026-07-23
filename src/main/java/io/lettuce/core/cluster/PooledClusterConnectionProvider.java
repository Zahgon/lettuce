/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 *
 * This file contains contributions from third-party contributors
 * licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.lettuce.core.cluster;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import java.util.stream.Collectors;
import io.lettuce.core.ConnectionFuture;
import io.lettuce.core.OrderingReadFromAccessor;
import io.lettuce.core.ReadFrom;
import io.lettuce.core.RedisChannelWriter;
import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.RedisException;
import io.lettuce.core.RedisFuture;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulConnection;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.api.push.PushMessage;
import io.lettuce.core.cluster.ClusterNodeConnectionFactory.ConnectionKey;
import io.lettuce.core.cluster.api.push.RedisClusterPushListener;
import io.lettuce.core.cluster.models.partitions.Partitions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.internal.AsyncConnectionProvider;
import io.lettuce.core.internal.Exceptions;
import io.lettuce.core.internal.Futures;
import io.lettuce.core.internal.HostAndPort;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.models.role.RedisNodeDescription;
import io.lettuce.core.protocol.ConnectionIntent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Connection provider with built-in connection caching.
 *
 * @param <K> Key type.
 * @param <V> Value type.
 * @author Mark Paluch
 * @author Tihomir Mateev
 * @since 3.0
 */
@SuppressWarnings({ "unchecked", "rawtypes" })
class PooledClusterConnectionProvider<K, V> implements ClusterConnectionProvider, AsyncClusterConnectionProvider, ClusterPushHandler {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(PooledClusterConnectionProvider.class);

    private final Lock stateLock = new ReentrantLock();

    private final boolean debugEnabled = logger.isDebugEnabled();

    private final List<RedisClusterPushListener> pushListeners = new CopyOnWriteArrayList<>();

    private final CompletableFuture<StatefulRedisConnection<K, V>>[] writers = new CompletableFuture[SlotHash.SLOT_COUNT];

    private final CompletableFuture<StatefulRedisConnection<K, V>>[][] readers = new CompletableFuture[SlotHash.SLOT_COUNT][];

    private final RedisClusterClient redisClusterClient;

    private final ClusterClientOptions options;

    private final ClusterNodeConnectionFactory<K, V> connectionFactory;

    private final RedisChannelWriter clusterWriter;

    private final ClusterEventListener clusterEventListener;

    private final RedisCodec<K, V> redisCodec;

    private final AsyncConnectionProvider<ConnectionKey, StatefulRedisConnection<K, V>, ConnectionFuture<StatefulRedisConnection<K, V>>> connectionProvider;

    private Partitions partitions;

    private boolean autoFlushCommands = true;

    private ReadFrom readFrom;

    public PooledClusterConnectionProvider(RedisClusterClient redisClusterClient, RedisChannelWriter clusterWriter, RedisCodec<K, V> redisCodec, ClusterEventListener clusterEventListener) {
        this.redisCodec = redisCodec;
        this.redisClusterClient = redisClusterClient;
        this.options = redisClusterClient.getClusterClientOptions();
        this.clusterWriter = clusterWriter;
        this.clusterEventListener = clusterEventListener;
        this.connectionFactory = new NodeConnectionPostProcessor(getConnectionFactory(redisClusterClient));
        this.connectionProvider = new AsyncConnectionProvider<>(this.connectionFactory);
    }

    @Override
    public void addListener(RedisClusterPushListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void removeListener(RedisClusterPushListener listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<RedisClusterPushListener> getPushListeners() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public StatefulRedisConnection<K, V> getConnection(ConnectionIntent connectionIntent, int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<StatefulRedisConnection<K, V>> getConnectionAsync(ConnectionIntent connectionIntent, int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<StatefulRedisConnection<K, V>> getRandomConnectionAsync(ConnectionIntent connectionIntent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CompletableFuture<StatefulRedisConnection<K, V>> getWriteConnection(int slot) {
        CompletableFuture<StatefulRedisConnection<K, V>> writer = writers[slot];
        if (writer != null) {
            return writer;
        }
        RedisClusterNode master = partitions.getMasterBySlot(slot);
        if (master == null) {
            clusterEventListener.onUncoveredSlot(slot);
            return Futures.failed(new PartitionSelectorException("Cannot determine a partition for slot " + slot + ".", partitions.clone()));
        }
        // Use always host and port for slot-oriented operations. We don't want to get reconnected on a different
        // host because the nodeId can be handled by a different host.
        RedisURI uri = master.getUri();
        ConnectionKey key = new ConnectionKey(ConnectionIntent.WRITE, uri.getHost(), uri.getPort());
        ConnectionFuture<StatefulRedisConnection<K, V>> future = getConnectionAsync(key);
        return future.thenApply(connection -> {
            stateLock.lock();
            try {
                if (writers[slot] == null) {
                    writers[slot] = CompletableFuture.completedFuture(connection);
                }
            } finally {
                stateLock.unlock();
            }
            return connection;
        }).toCompletableFuture();
    }

    private CompletableFuture<StatefulRedisConnection<K, V>> getReadConnection(int slot) {
        // avoid races when reconfiguring partitions.
        CompletableFuture<StatefulRedisConnection<K, V>>[] readerCandidates;
        boolean cached = true;
        stateLock.lock();
        try {
            readerCandidates = readers[slot];
        } finally {
            stateLock.unlock();
        }
        if (readerCandidates == null) {
            RedisClusterNode master = partitions.getMasterBySlot(slot);
            if (master == null) {
                clusterEventListener.onUncoveredSlot(slot);
                return Futures.failed(new PartitionSelectorException(String.format("Cannot determine a partition to read for slot %d.", slot), partitions.clone()));
            }
            List<RedisNodeDescription> candidates = getReadCandidates(master);
            List<RedisNodeDescription> selection = readFrom.select(new ReadFrom.Nodes() {

                @Override
                public List<RedisNodeDescription> getNodes() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }

                @Override
                public Iterator<RedisNodeDescription> iterator() {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            });
            if (selection.isEmpty()) {
                clusterEventListener.onUncoveredSlot(slot);
                return Futures.failed(new PartitionSelectorException(String.format("Cannot determine a partition to read for slot %d with setting %s.", slot, readFrom), partitions.clone()));
            }
            readerCandidates = getReadFromConnections(selection);
            cached = false;
        }
        CompletableFuture<StatefulRedisConnection<K, V>>[] selectedReaderCandidates = readerCandidates;
        if (cached) {
            return CompletableFuture.allOf(readerCandidates).thenCompose(v -> {
                boolean orderSensitive = isOrderSensitive(selectedReaderCandidates);
                if (!orderSensitive) {
                    CompletableFuture<StatefulRedisConnection<K, V>> candidate = findRandomActiveConnection(selectedReaderCandidates, Function.identity());
                    if (candidate != null) {
                        return candidate;
                    }
                }
                for (CompletableFuture<StatefulRedisConnection<K, V>> candidate : selectedReaderCandidates) {
                    if (candidate.join().isOpen()) {
                        return candidate;
                    }
                }
                return selectedReaderCandidates[0];
            });
        }
        CompletableFuture<StatefulRedisConnection<K, V>[]> filteredReaderCandidates = new CompletableFuture<>();
        CompletableFuture.allOf(readerCandidates).thenApply(v -> selectedReaderCandidates).whenComplete((candidates, throwable) -> {
            if (throwable == null) {
                filteredReaderCandidates.complete(getConnections(candidates));
                return;
            }
            StatefulRedisConnection<K, V>[] connections = getConnections(selectedReaderCandidates);
            if (connections.length == 0) {
                filteredReaderCandidates.completeExceptionally(throwable);
                return;
            }
            filteredReaderCandidates.complete(connections);
        });
        return filteredReaderCandidates.thenApply(statefulRedisConnections -> {
            boolean orderSensitive = isOrderSensitive(statefulRedisConnections);
            CompletableFuture<StatefulRedisConnection<K, V>>[] toCache = new CompletableFuture[statefulRedisConnections.length];
            for (int i = 0; i < toCache.length; i++) {
                toCache[i] = CompletableFuture.completedFuture(statefulRedisConnections[i]);
            }
            stateLock.lock();
            try {
                readers[slot] = toCache;
            } finally {
                stateLock.unlock();
            }
            if (!orderSensitive) {
                StatefulRedisConnection<K, V> candidate = findRandomActiveConnection(selectedReaderCandidates, CompletableFuture::join);
                if (candidate != null) {
                    return candidate;
                }
            }
            for (StatefulRedisConnection<K, V> candidate : statefulRedisConnections) {
                if (candidate.isOpen()) {
                    return candidate;
                }
            }
            return statefulRedisConnections[0];
        });
    }

    private boolean isOrderSensitive(Object[] connections) {
        return OrderingReadFromAccessor.isOrderSensitive(readFrom) || connections.length == 1;
    }

    private static <T, E extends StatefulConnection<?, ?>> T findRandomActiveConnection(CompletableFuture<E>[] selectedReaderCandidates, Function<CompletableFuture<E>, T> mappingFunction) {
        // Perform up to two attempts for random nodes.
        for (int i = 0; i < Math.min(2, selectedReaderCandidates.length); i++) {
            int index = ThreadLocalRandom.current().nextInt(selectedReaderCandidates.length);
            CompletableFuture<E> candidateFuture = selectedReaderCandidates[index];
            if (candidateFuture.isDone() && !candidateFuture.isCompletedExceptionally()) {
                E candidate = candidateFuture.join();
                if (candidate.isOpen()) {
                    return mappingFunction.apply(candidateFuture);
                }
            }
        }
        return null;
    }

    private StatefulRedisConnection<K, V>[] getConnections(CompletableFuture<StatefulRedisConnection<K, V>>[] selectedReaderCandidates) {
        List<StatefulRedisConnection<K, V>> connections = new ArrayList<>(selectedReaderCandidates.length);
        for (CompletableFuture<StatefulRedisConnection<K, V>> candidate : selectedReaderCandidates) {
            try {
                connections.add(candidate.join());
            } catch (Exception o_O) {
            }
        }
        StatefulRedisConnection<K, V>[] result = new StatefulRedisConnection[connections.size()];
        connections.toArray(result);
        return result;
    }

    private CompletableFuture<StatefulRedisConnection<K, V>>[] getReadFromConnections(List<RedisNodeDescription> selection) {
        // Use always host and port for slot-oriented operations. We don't want to get reconnected on a different
        // host because the nodeId can be handled by a different host.
        CompletableFuture<StatefulRedisConnection<K, V>>[] readerCandidates = new CompletableFuture[selection.size()];
        for (int i = 0; i < selection.size(); i++) {
            RedisNodeDescription redisClusterNode = selection.get(i);
            RedisURI uri = redisClusterNode.getUri();
            ConnectionKey key = new ConnectionKey(redisClusterNode.getRole().isUpstream() ? ConnectionIntent.WRITE : ConnectionIntent.READ, uri.getHost(), uri.getPort());
            readerCandidates[i] = getConnectionAsync(key).toCompletableFuture();
        }
        return readerCandidates;
    }

    private List<RedisNodeDescription> getReadCandidates(RedisClusterNode upstream) {
        return //
        partitions.stream().filter(//
        partition -> isReadCandidate(upstream, partition)).collect(Collectors.toList());
    }

    private static boolean isReadCandidate(RedisClusterNode upstream, RedisClusterNode partition) {
        if (upstream.getNodeId().equals(partition.getNodeId())) {
            return true;
        }
        // consider only replicas contain data from replication
        if (upstream.getNodeId().equals(partition.getSlaveOf()) && partition.getReplOffset() != 0) {
            return true;
        }
        return false;
    }

    @Override
    public StatefulRedisConnection<K, V> getConnection(ConnectionIntent connectionIntent, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<StatefulRedisConnection<K, V>> getConnectionAsync(ConnectionIntent connectionIntent, String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ConnectionFuture<StatefulRedisConnection<K, V>> getConnectionAsync(ConnectionKey key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings({ "unchecked", "hiding", "rawtypes" })
    public StatefulRedisConnection<K, V> getConnection(ConnectionIntent connectionIntent, String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StatefulRedisConnection<K, V> getConnection(ConnectionKey key) {
        ConnectionFuture<StatefulRedisConnection<K, V>> future = getConnectionAsync(key);
        try {
            return future.join();
        } catch (CompletionException e) {
            throw RedisConnectionException.create(future.getRemoteAddress(), e.getCause());
        }
    }

    @Override
    public CompletableFuture<StatefulRedisConnection<K, V>> getConnectionAsync(ConnectionIntent connectionIntent, String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void beforeGetConnection(ConnectionIntent connectionIntent, String host, int port) {
        if (debugEnabled) {
            logger.debug("getConnection(" + connectionIntent + ", " + host + ", " + port + ")");
        }
        RedisClusterNode redisClusterNode = partitions.getPartition(host, port);
        if (redisClusterNode == null) {
            clusterEventListener.onUnknownNode();
            if (validateClusterNodeMembership()) {
                HostAndPort hostAndPort = HostAndPort.of(host, port);
                throw connectionAttemptRejected(hostAndPort.toString());
            }
        }
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> closeAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setPartitions(Partitions partitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Partitions getPartitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void reconfigurePartitions() {
        resetFastConnectionCache();
        if (expireStaleConnections()) {
            closeStaleConnections();
        }
    }

    private boolean expireStaleConnections() {
        return options == null || options.isCloseStaleConnections();
    }

    @Override
    public void closeStaleConnections() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isStale(ConnectionKey connectionKey) {
        if (connectionKey.nodeId != null && partitions.getPartitionByNodeId(connectionKey.nodeId) != null) {
            return false;
        }
        if (connectionKey.host != null && partitions.getPartition(connectionKey.host, connectionKey.port) != null) {
            return false;
        }
        return true;
    }

    @Override
    public void setAutoFlushCommands(boolean autoFlush) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flushCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setReadFrom(ReadFrom readFrom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ReadFrom getReadFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    long getConnectionCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reset the internal connection cache. This is necessary because the {@link Partitions} have no reference to the connection
     * cache.
     *
     * Synchronize on {@code stateLock} to initiate a happens-before relation and clear the thread caches of other threads.
     */
    private void resetFastConnectionCache() {
        stateLock.lock();
        try {
            Arrays.fill(writers, null);
            Arrays.fill(readers, null);
        } finally {
            stateLock.unlock();
        }
    }

    private static RuntimeException connectionAttemptRejected(String message) {
        return new UnknownPartitionException("Connection to " + message + " not allowed. This partition is not known in the cluster view.");
    }

    private boolean validateClusterNodeMembership() {
        return redisClusterClient.getClusterClientOptions() == null || redisClusterClient.getClusterClientOptions().isValidateClusterNodeMembership();
    }

    protected ClusterNodeConnectionFactory<K, V> getConnectionFactory(RedisClusterClient redisClusterClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onPushMessage(RedisClusterNode node, PushMessage message) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    class NodeConnectionPostProcessor implements ClusterNodeConnectionFactory<K, V> {

        private final ClusterNodeConnectionFactory<K, V> delegate;

        NodeConnectionPostProcessor(ClusterNodeConnectionFactory<K, V> delegate) {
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

    static class DefaultClusterNodeConnectionFactory<K, V> extends AbstractClusterNodeConnectionFactory<K, V> {

        private final RedisClusterClient redisClusterClient;

        private final RedisCodec<K, V> redisCodec;

        private final RedisChannelWriter clusterWriter;

        DefaultClusterNodeConnectionFactory(RedisClusterClient redisClusterClient, RedisCodec<K, V> redisCodec, RedisChannelWriter clusterWriter) {
            super(redisClusterClient.getResources());
            this.redisClusterClient = redisClusterClient;
            this.redisCodec = redisCodec;
            this.clusterWriter = clusterWriter;
        }

        @Override
        public ConnectionFuture<StatefulRedisConnection<K, V>> apply(ConnectionKey key) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
