package io.lettuce.core;

import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the integer-bounded form of the Redis {@code INCREX} command. Accepts {@code long} lower/upper
 * bounds; paired with the {@code increx(K, long, IncrexArgs)} overload on the commands interface (sends {@code BYINT} on the
 * wire).
 * <p>
 * For float-bounded INCREX use {@link IncrexFloatArgs}.
 * <p>
 * Usage:
 *
 * <pre>
 * IncrexArgs.Builder.ubound(100).saturate().ex(60)
 * IncrexArgs.Builder.lbound(0).ubound(100).saturate()
 * new IncrexArgs().ex(30).enx()
 * </pre>
 *
 * @since 7.6
 */
public class IncrexArgs extends BaseIncrexArgs<IncrexArgs> {

    private Long lbound;

    private Long ubound;

    // ── Static Builder ─────────────────────────────
    public static class Builder {

        private Builder() {
        }

        public static IncrexArgs lbound(long lbound) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexArgs ubound(long ubound) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexArgs saturate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexArgs ex(long seconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexArgs px(long milliseconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexArgs exAt(long timestampSeconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexArgs pxAt(long timestampMilliseconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexArgs persist() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexArgs enx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // ── Fluent Setters ─────────────────────────────
    public IncrexArgs lbound(long lbound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IncrexArgs ubound(long ubound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <K, V> void buildBounds(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
