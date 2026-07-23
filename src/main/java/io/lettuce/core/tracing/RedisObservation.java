/*
 * Copyright 2013-Present, Redis Ltd. and Contributors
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
package io.lettuce.core.tracing;

import io.micrometer.common.docs.KeyName;
import io.micrometer.observation.docs.ObservationDocumentation;

/**
 * A Redis-based {@link io.micrometer.observation.Observation}.
 *
 * @author Mark Paluch
 * @since 6.3
 */
enum RedisObservation implements ObservationDocumentation {

    /**
     * Timer created around a Redis command execution.
     */
    REDIS_COMMAND_OBSERVATION {

        @Override
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public KeyName[] getLowCardinalityKeyNames() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public KeyName[] getHighCardinalityKeyNames() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
    ;

    /**
     * Enums related to low cardinality key names for Redis commands.
     */
    enum LowCardinalityCommandKeyNames implements KeyName {

        /**
         * Database system.
         */
        DATABASE_SYSTEM {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Network transport.
         */
        NET_TRANSPORT {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Name of the database host.
         */
        NET_PEER_NAME {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Logical remote port number.
         */
        NET_PEER_PORT {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Redis peer address.
         */
        NET_SOCK_PEER_ADDR {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Redis peer port.
         */
        NET_SOCK_PEER_PORT {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Redis user.
         */
        DB_USER {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Redis database index.
         */
        DB_INDEX {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Redis command value.
         */
        REDIS_COMMAND {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }

    /**
     * Enums related to high cardinality key names for Redis commands.
     */
    enum HighCardinalityCommandKeyNames implements KeyName {

        /**
         * Redis statement.
         */
        STATEMENT {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        /**
         * Redis error response.
         */
        ERROR {

            @Override
            public String asString() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

    }
}
