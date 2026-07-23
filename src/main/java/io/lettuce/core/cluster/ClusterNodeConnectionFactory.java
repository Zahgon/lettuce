/*
 * Copyright 2017-Present, Redis Ltd. and Contributors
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

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import io.lettuce.core.ConnectionFuture;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.cluster.models.partitions.Partitions;
import io.lettuce.core.protocol.ConnectionIntent;

/**
 * Specialized {@link Function} to obtain connections for Redis Cluster nodes. Connecting to a node returns a
 * {@link CompletableFuture} for asynchronous connection and late synchronization.
 *
 * @author Mark Paluch
 * @since 5.0
 */
interface ClusterNodeConnectionFactory<K, V> extends Function<ClusterNodeConnectionFactory.ConnectionKey, ConnectionFuture<StatefulRedisConnection<K, V>>> {

    /**
     * Set the {@link Partitions}.
     *
     * @param partitions
     */
    void setPartitions(Partitions partitions);

    /**
     * Connection to identify a connection either by nodeId or host/port.
     */
    class ConnectionKey {

        final ConnectionIntent connectionIntent;

        final String nodeId;

        final String host;

        final int port;

        public ConnectionKey(ConnectionIntent connectionIntent, String nodeId) {
            this.connectionIntent = connectionIntent;
            this.nodeId = nodeId;
            this.host = null;
            this.port = 0;
        }

        public ConnectionKey(ConnectionIntent connectionIntent, String host, int port) {
            this.connectionIntent = connectionIntent;
            this.host = host;
            this.port = port;
            this.nodeId = null;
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
    }
}
