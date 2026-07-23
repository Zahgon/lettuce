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

import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntConsumer;
import io.lettuce.core.RedisURI;
import io.lettuce.core.cluster.SlotHash;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.models.role.RedisInstance;
import io.lettuce.core.models.role.RedisNodeDescription;

/**
 * Representation of a Redis Cluster node. A {@link RedisClusterNode} is identified by its {@code nodeId}.
 * <p>
 * A {@link RedisClusterNode} can be a {@link #getRole() responsible master} or replica. Masters can be responsible for zero to
 * {@link io.lettuce.core.cluster.SlotHash#SLOT_COUNT 16384} slots. Each replica refers to exactly one {@link #getSlaveOf()
 * master}. Nodes can have different {@link io.lettuce.core.cluster.models.partitions.RedisClusterNode.NodeFlag flags} assigned.
 * <p>
 * This class is mutable and not thread-safe if mutated by multiple threads concurrently.
 *
 * @author Mark Paluch
 * @author Alessandro Simi
 * @author Tony Zhang
 * @since 3.0
 */
@SuppressWarnings("serial")
public class RedisClusterNode implements Serializable, RedisNodeDescription {

    private RedisURI uri;

    private String nodeId;

    private boolean connected;

    private String slaveOf;

    private long pingSentTimestamp;

    private long pongReceivedTimestamp;

    private long configEpoch;

    private long replOffset;

    private BitSet slots;

    private final Set<NodeFlag> flags = EnumSet.noneOf(NodeFlag.class);

    private final List<RedisURI> aliases = new ArrayList<>();

    public RedisClusterNode() {
    }

    public RedisClusterNode(RedisURI uri, String nodeId, boolean connected, String slaveOf, long pingSentTimestamp, long pongReceivedTimestamp, long configEpoch, List<Integer> slots, Set<NodeFlag> flags) {
        this.uri = uri;
        this.nodeId = nodeId;
        this.connected = connected;
        this.slaveOf = slaveOf;
        this.pingSentTimestamp = pingSentTimestamp;
        this.pongReceivedTimestamp = pongReceivedTimestamp;
        this.configEpoch = configEpoch;
        this.replOffset = -1;
        setSlotBits(slots);
        setFlags(flags);
    }

    RedisClusterNode(RedisURI uri, String nodeId, boolean connected, String slaveOf, long pingSentTimestamp, long pongReceivedTimestamp, long configEpoch, BitSet slots, Set<NodeFlag> flags) {
        this.uri = uri;
        this.nodeId = nodeId;
        this.connected = connected;
        this.slaveOf = slaveOf;
        this.pingSentTimestamp = pingSentTimestamp;
        this.pongReceivedTimestamp = pongReceivedTimestamp;
        this.configEpoch = configEpoch;
        this.replOffset = -1;
        this.slots = new BitSet(SlotHash.SLOT_COUNT);
        if (slots != null) {
            this.slots.or(slots);
        }
        setFlags(flags);
    }

    public RedisClusterNode(RedisClusterNode redisClusterNode) {
        LettuceAssert.notNull(redisClusterNode, "RedisClusterNode must not be null");
        this.uri = redisClusterNode.uri;
        this.nodeId = redisClusterNode.nodeId;
        this.connected = redisClusterNode.connected;
        this.slaveOf = redisClusterNode.slaveOf;
        this.pingSentTimestamp = redisClusterNode.pingSentTimestamp;
        this.pongReceivedTimestamp = redisClusterNode.pongReceivedTimestamp;
        this.configEpoch = redisClusterNode.configEpoch;
        this.replOffset = redisClusterNode.replOffset;
        this.aliases.addAll(redisClusterNode.aliases);
        this.slots = new BitSet(SlotHash.SLOT_COUNT);
        if (redisClusterNode.slots != null) {
            this.slots.or(redisClusterNode.slots);
        }
        setFlags(redisClusterNode.flags);
    }

    public static RedisClusterNode of(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisClusterNode clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RedisURI getUri() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUri(RedisURI uri) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNodeId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodeId(String nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isConnected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnected(boolean connected) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSlaveOf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSlaveOf(String slaveOf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPingSentTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPingSentTimestamp(long pingSentTimestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getPongReceivedTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPongReceivedTimestamp(long pongReceivedTimestamp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getConfigEpoch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConfigEpoch(long configEpoch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getReplOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReplOffset(long replOffset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Integer> getSlots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNoSlots() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forEachSlot(IntConsumer consumer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSlots(List<Integer> slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setSlots(BitSet slots) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void setSlotBits(List<Integer> slots) {
        if (slots.isEmpty() && this.slots == null) {
            return;
        }
        if (this.slots == null) {
            this.slots = new BitSet(SlotHash.SLOT_COUNT);
        }
        this.slots.clear();
        for (Integer slot : slots) {
            this.slots.set(slot);
        }
    }

    public boolean hasSameSlotsAs(RedisClusterNode other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<NodeFlag> getFlags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlags(Set<NodeFlag> flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean is(NodeFlag nodeFlag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAlias(RedisURI alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RedisURI> getAliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasSlot(int slot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Role getRole() {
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Redis Cluster node flags.
     */
    public enum NodeFlag {

        //
        NOFLAGS,
        //
        MYSELF,
        /**
         * Synonym for {@link #REPLICA}.
         */
        @Deprecated
        SLAVE,
        //
        REPLICA,
        /**
         * Synonym for {@link #UPSTREAM}.
         */
        @Deprecated
        //
        MASTER,
        //
        UPSTREAM,
        EVENTUAL_FAIL,
        FAIL,
        HANDSHAKE,
        NOADDR,
        LOADING,
        ONLINE
    }
}
