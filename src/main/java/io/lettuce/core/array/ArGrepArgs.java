/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.array;

import io.lettuce.core.CompositeArgument;
import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;
import java.util.ArrayList;
import java.util.List;

/**
 * Argument builder for the Redis {@code ARGREP} command.
 * <p>
 * Bundles the range (start/end), one or more predicates, optional AND/OR combiner, LIMIT, and NOCASE flags.
 * <p>
 * A {@code null} lower bound maps to the Redis {@code -} token and a {@code null} upper bound maps to {@code +}.
 * <p>
 * Example usage:
 *
 * <pre>
 * ArGrepArgs.unbounded().exact("hello");
 * ArGrepArgs.range(0, 100).match("world").nocase();
 * ArGrepArgs.from(5).glob("prefix*");
 * ArGrepArgs.to(100).re("^foo.*");
 * ArGrepArgs.unbounded().re("^foo.*").glob("bar*").and().limit(10);
 * ArGrepArgs.unbounded().reversed().exact("hello"); // all elements, descending
 * ArGrepArgs.range(3, 7).reversed().exact("foo"); // elements in [3,7], descending
 * </pre>
 *
 * {@link ArGrepArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Aleksandar Todorov
 * @since 7.6
 * @see <a href="https://redis.io/docs/latest/commands/argrep/">Redis Documentation: ARGREP</a>
 */
@Experimental
public class ArGrepArgs implements CompositeArgument {

    private final Long rangeStart;

    private final Long rangeEnd;

    private final List<ArGrepPredicate> predicates = new ArrayList<>();

    private boolean useCombinerAnd = false;

    private Long limit;

    private boolean noCase = false;

    private boolean reversed = false;

    private ArGrepArgs(Long rangeStart, Long rangeEnd) {
        this.rangeStart = rangeStart;
        this.rangeEnd = rangeEnd;
    }

    public static ArGrepArgs unbounded() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ArGrepArgs range(long start, long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ArGrepArgs from(long start) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ArGrepArgs to(long end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArGrepArgs exact(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArGrepArgs match(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArGrepArgs glob(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArGrepArgs re(String pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArGrepArgs and() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArGrepArgs limit(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArGrepArgs nocase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArGrepArgs reversed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
