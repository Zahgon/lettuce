/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.output;

import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.vector.VSimScoreAttribs;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Unified VSIM output that parses WITHSCORES WITHATTRIBS responses for both RESP2 and RESP3.
 *
 * RESP3 format: Map<element, [score(double), attribs(bulk-string)]> RESP2 format: Flat array triplets [element, score, attribs,
 * ...]
 */
public final class VSimScoreAttribsMapOutput<K, V> extends CommandOutput<K, V, Map<V, VSimScoreAttribs>> {

    private static final InternalLogger LOG = InternalLoggerFactory.getInstance(VSimScoreAttribsMapOutput.class);

    // retained for structural errors; not used for per-entry malformed scores.
    private boolean outputError = false;

    private boolean skipCurrentEntry = false;

    private enum State {

        KEY, SCORE, ATTRIBS
    }

    private State state = State.KEY;

    private V pendingKey;

    private Double pendingScore;

    private String pendingAttribs;

    public VSimScoreAttribsMapOutput(RedisCodec<K, V> codec) {
        super(codec, null);
    }

    @Override
    public void multi(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void complete(int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void putAndReset() {
        if (output == null) {
            output = new LinkedHashMap<>(1);
        }
        output.put(pendingKey, new VSimScoreAttribs(pendingScore != null ? pendingScore : Double.NaN, pendingAttribs));
        resetEntryState();
    }

    private void resetEntryState() {
        pendingKey = null;
        pendingScore = null;
        pendingAttribs = null;
        skipCurrentEntry = false;
        state = State.KEY;
    }
}
