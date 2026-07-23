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
package io.lettuce.core.cluster.models.partitions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import io.lettuce.core.RedisURI;
import io.lettuce.core.cluster.SlotHash;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Cluster topology view. An instance of {@link Partitions} provides access to the partitions of a Redis Cluster. A partition is
 * represented by a Redis Cluster node that has a {@link RedisClusterNode#getNodeId() nodeId} and
 * {@link RedisClusterNode#getUri() connection point details}.
 * <p>
 * Partitions can be looked up by {@code nodeId} or {@code slot} (masters only). A nodeId can be migrated to a different host.
 * Partitions are cached to ensure a cheap lookup by {@code slot}. Users of {@link Partitions} are required to call
 * {@link #updateCache()} after topology changes occur.
 * </p>
 *
 * Topology changes are:
 *
 * <ul>
 * <li>Changes in {@link io.lettuce.core.cluster.models.partitions.RedisClusterNode.NodeFlag#UPSTREAM}/
 * {@link io.lettuce.core.cluster.models.partitions.RedisClusterNode.NodeFlag#REPLICA} state</li>
 * <li>Newly added or removed nodes to/from the Redis Cluster</li>
 * <li>Changes in {@link RedisClusterNode#getSlots()} responsibility</li>
 * <li>Changes to the {@link RedisClusterNode#getSlaveOf() replication source} (the master of a replica)</li>
 * <li>Changes to the {@link RedisClusterNode#getUri()} () connection point}</li>
 * </ul>
 *
 * <p>
 * All query/read operations use the read-only view. Updates to Partitions are performed in an atomic way. Changes to the
 * read-only cache become visible after the partition update is completed.
 * </p>
 *
 * @author Mark Paluch
 * @since 3.0
 */
public class Partitions implements Collection<RedisClusterNode> {

    private static final RedisClusterNode[] EMPTY = new RedisClusterNode[SlotHash.SLOT_COUNT];

    private final Lock lock = new ReentrantLock();

    private final List<RedisClusterNode> partitions = new ArrayList<>();

    private volatile RedisClusterNode[] slotCache = EMPTY;

    private volatile RedisClusterNode[] masterCache = EMPTY;

    private volatile Collection<RedisClusterNode> nodeReadView = Collections.emptyList();

    @Override
    public Partitions clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisClusterNode getPartitionBySlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisClusterNode getMasterBySlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisClusterNode getPartitionByNodeId(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisClusterNode getPartition(String host, int port) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean matches(RedisURI uri, String host, int port) {
        return uri.getPort() == port && host.equals(uri.getHost());
    }

    public void updateCache() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void invalidateCache() {
        this.slotCache = EMPTY;
        this.masterCache = EMPTY;
        this.nodeReadView = Collections.emptyList();
    }

    @Override
    public Iterator<RedisClusterNode> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RedisClusterNode> getPartitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPartition(RedisClusterNode partition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisClusterNode getPartition(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void reload(List<RedisClusterNode> partitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean addAll(Collection<? extends RedisClusterNode> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T[] toArray(T[] a) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean add(RedisClusterNode redisClusterNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
