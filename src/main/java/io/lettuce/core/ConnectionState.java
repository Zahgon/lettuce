/*
 * Copyright 2019-Present, Redis Ltd. and Contributors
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
package io.lettuce.core;

import java.util.List;
import io.lettuce.core.protocol.ProtocolVersion;

/**
 * Internal connection state representing the negotiated {@link ProtocolVersion} and other options for connection initialization
 * and connection state restoration. This class is part of the internal API.
 *
 * @author Mark Paluch
 * @author Jon Iantosca
 * @since 6.0
 */
public class ConnectionState {

    private volatile HandshakeResponse handshakeResponse;

    private volatile RedisCredentialsProvider credentialsProvider;

    private volatile int db;

    private volatile boolean readOnly;

    private volatile ConnectionMetadata connectionMetadata = new ConnectionMetadata();

    public void apply(RedisURI redisURI) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void apply(ConnectionMetadata metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ConnectionMetadata getConnectionMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ProtocolVersion getNegotiatedProtocolVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getConnectionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRedisVersion() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRole() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setHandshakeResponse(HandshakeResponse handshakeResponse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setUserNamePassword(List<char[]> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setCredentialsProvider(RedisCredentialsProvider credentialsProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisCredentialsProvider getCredentialsProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setDb(int db) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    int getDb() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setReadOnly(boolean readOnly) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isReadOnly() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setClientName(String clientName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getClientName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * HELLO Handshake response.
     */
    static class HandshakeResponse {

        private final ProtocolVersion negotiatedProtocolVersion;

        private final Long connectionId;

        private final String redisVersion;

        private final String mode;

        private final String role;

        public HandshakeResponse(ProtocolVersion negotiatedProtocolVersion, Long connectionId, String redisVersion, String mode, String role) {
            this.negotiatedProtocolVersion = negotiatedProtocolVersion;
            this.connectionId = connectionId;
            this.redisVersion = redisVersion;
            this.role = role;
            this.mode = mode;
        }

        public ProtocolVersion getNegotiatedProtocolVersion() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Long getConnectionId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getRedisVersion() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getMode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getRole() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
