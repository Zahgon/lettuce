package io.lettuce.core;

import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import java.time.Duration;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/xread">XREAD</a> and {@literal XREADGROUP} commands.
 * Static import the methods from {@link XReadArgs.Builder} and call the methods: {@code block(…)} .
 * <p>
 * {@link XReadArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 5.1
 */
public class XReadArgs implements CompositeArgument {

    private Long block;

    private Long count;

    private boolean noack;

    private Long claimMinIdleTime;

    /**
     * Builder entry points for {@link XReadArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static XReadArgs block(long milliseconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XReadArgs block(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XReadArgs count(long count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XReadArgs noack() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XReadArgs noack(boolean noack) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XReadArgs claim(long milliseconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static XReadArgs claim(Duration timeout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public XReadArgs block(long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XReadArgs block(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XReadArgs count(long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XReadArgs noack(boolean noack) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XReadArgs claim(long milliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XReadArgs claim(Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Value object representing a Stream with its offset.
     */
    public static class StreamOffset<K> {

        final K name;

        final String offset;

        private StreamOffset(K name, String offset) {
            this.name = name;
            this.offset = offset;
        }

        public static <K> StreamOffset<K> latest(K name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> StreamOffset<K> last(K name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> StreamOffset<K> lastConsumed(K name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static <K> StreamOffset<K> from(K name, String offset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public K getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getOffset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
