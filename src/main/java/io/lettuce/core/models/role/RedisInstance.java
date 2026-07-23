package io.lettuce.core.models.role;

/**
 * Represents a redis instance according to the {@code ROLE} output.
 *
 * @author Mark Paluch
 * @since 3.0
 */
public interface RedisInstance {

    /**
     * @return Redis instance role, see {@link io.lettuce.core.models.role.RedisInstance.Role}
     */
    Role getRole();

    /**
     * Possible Redis instance roles.
     */
    enum Role {

        MASTER {

            @Override
            public boolean isMaster() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean isUpstream() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , @Deprecated
        SLAVE {

            @Override
            public boolean isReplica() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , UPSTREAM {

            @Override
            public boolean isMaster() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public boolean isUpstream() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , REPLICA {

            @Override
            public boolean isReplica() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        , SENTINEL;

        public boolean isMaster() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isUpstream() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isReplica() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
