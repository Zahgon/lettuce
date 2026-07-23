package io.lettuce.core;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/client-tracking">CLIENT TRACKING</a> command. Static
 * import the methods from {@link Builder} and chain the method calls: {@code enabled().bcast()}.
 * <p>
 * {@link TrackingArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mark Paluch
 * @since 6.0
 */
public class TrackingArgs implements CompositeArgument {

    private boolean enabled;

    private Long redirect;

    private boolean bcast;

    private String[] prefixes;

    private Charset prefixCharset = StandardCharsets.UTF_8;

    private boolean optin;

    private boolean optout;

    private boolean noloop;

    /**
     * Builder entry points for {@link TrackingArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static TrackingArgs enabled() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static TrackingArgs enabled(boolean enabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public TrackingArgs enabled(boolean enabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrackingArgs redirect(long clientId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrackingArgs bcast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrackingArgs prefixes(String... prefixes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrackingArgs prefixes(Charset charset, String... prefixes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrackingArgs optin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrackingArgs optout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TrackingArgs noloop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
