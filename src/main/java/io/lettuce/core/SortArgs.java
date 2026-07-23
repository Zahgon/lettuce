package io.lettuce.core;

import static io.lettuce.core.protocol.CommandKeyword.*;
import static io.lettuce.core.protocol.CommandType.*;
import java.util.ArrayList;
import java.util.List;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/sort">SORT</a> command. Static import the methods from
 * {@link Builder} and chain the method calls: {@code by("weight_*").desc().limit(0, 2)}.
 * <p>
 * {@link ScanArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Will Glozer
 * @author Mark Paluch
 */
public class SortArgs implements CompositeArgument {

    private String by;

    private Limit limit = Limit.unlimited();

    private List<String> get;

    private CommandKeyword order;

    private boolean alpha;

    /**
     * Builder entry points for {@link SortArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static SortArgs by(String pattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SortArgs limit(long offset, long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SortArgs get(String pattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SortArgs asc() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SortArgs desc() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static SortArgs alpha() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public SortArgs by(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortArgs limit(long offset, long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortArgs limit(Limit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortArgs get(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortArgs asc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortArgs desc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SortArgs alpha() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    <K, V> void build(CommandArgs<K, V> args, K store) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
