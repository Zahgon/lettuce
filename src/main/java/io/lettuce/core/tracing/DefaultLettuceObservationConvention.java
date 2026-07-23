package io.lettuce.core.tracing;

import static io.lettuce.core.tracing.RedisObservation.*;
import java.net.InetSocketAddress;
import java.util.Locale;
import io.lettuce.core.protocol.RedisCommand;
import io.micrometer.common.KeyValues;

/**
 * Default {@link LettuceObservationConvention} implementation.
 *
 * @author Mark Paluch
 * @since 6.3
 */
public final class DefaultLettuceObservationConvention implements LettuceObservationConvention {

    private final boolean includeCommandArgsInSpanTags;

    /**
     */
    DefaultLettuceObservationConvention(boolean includeCommandArgsInSpanTags) {
        this.includeCommandArgsInSpanTags = includeCommandArgsInSpanTags;
    }

    @Override
    public KeyValues getLowCardinalityKeyValues(LettuceObservationContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public KeyValues getHighCardinalityKeyValues(LettuceObservationContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getContextualName(LettuceObservationContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean includeCommandArgsInSpanTags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
