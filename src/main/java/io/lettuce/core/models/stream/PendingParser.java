package io.lettuce.core.models.stream;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import io.lettuce.core.Range;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Parser for redis <a href="https://redis.io/commands/xpending">XPENDING</a> command output.
 *
 * @author Mark Paluch
 * @since 5.1
 */
public class PendingParser {

    /**
     * Utility constructor.
     */
    private PendingParser() {
    }

    @SuppressWarnings("unchecked")
    public static List<PendingMessage> parseRange(List<?> xpendingOutput) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static PendingMessages parse(List<?> xpendingOutput) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
