package io.lettuce.core;

import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the floating-point-bounded form of the Redis {@code INCREX} command. Accepts {@code double}
 * lower/upper bounds; paired with the {@code increx(K, double, IncrexFloatArgs)} overload on the commands interface (sends
 * {@code BYFLOAT} on the wire).
 * <p>
 * For integer-bounded INCREX use {@link IncrexArgs}.
 * <p>
 * Usage:
 *
 * <pre>
 * IncrexFloatArgs.Builder.ubound(100.0).saturate().ex(60)
 * IncrexFloatArgs.Builder.lbound(0.0).ubound(100.0).saturate()
 * new IncrexFloatArgs().ex(30).enx()
 * </pre>
 *
 * @since 7.6
 */
public class IncrexFloatArgs extends BaseIncrexArgs<IncrexFloatArgs> {

    private Double lbound;

    private Double ubound;

    // ── Static Builder ─────────────────────────────
    public static class Builder {

        private Builder() {
        }

        public static IncrexFloatArgs lbound(double lbound) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexFloatArgs ubound(double ubound) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexFloatArgs saturate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexFloatArgs ex(long seconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexFloatArgs px(long milliseconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexFloatArgs exAt(long timestampSeconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexFloatArgs pxAt(long timestampMilliseconds) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexFloatArgs persist() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static IncrexFloatArgs enx() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // ── Fluent Setters ─────────────────────────────
    public IncrexFloatArgs lbound(double lbound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IncrexFloatArgs ubound(double ubound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected <K, V> void buildBounds(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
