/*
 * Copyright 2017-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.annotations.Experimental;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * A compare condition to be used with commands that support conditional value checks (e.g. SET with IFEQ/IFNE/IFDEQ/IFDNE and
 * DELEX). This abstraction lets callers express value-based or digest-based comparisons.
 *
 * <p>
 * Digest-based comparisons use a 64-bit XXH3 digest represented as a 16-character lower-case hexadecimal string.
 * </p>
 *
 * @param <V> value type used for value-based comparisons
 *
 * @author Aleksandar Todorov
 *
 * @since 7.1
 */
@Experimental
public final class CompareCondition<V> {

    /**
     * The kind of condition represented by this instance.
     */
    public enum Condition {

        /**
         * current value must equal provided value
         */
        VALUE_EQUAL(CommandKeyword.IFEQ),
        /**
         * current value must not equal provided value
         */
        VALUE_NOT_EQUAL(CommandKeyword.IFNE),
        /**
         * current value's digest must equal provided digest
         */
        DIGEST_EQUAL(CommandKeyword.IFDEQ),
        /**
         * current value's digest must not equal provided digest
         */
        DIGEST_NOT_EQUAL(CommandKeyword.IFDNE);

        private final CommandKeyword keyword;

        Condition(CommandKeyword keyword) {
            this.keyword = keyword;
        }

        public CommandKeyword getKeyword() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final Condition condition;

    // used for EQUAL/NOT_EQUAL
    private final V value;

    // used for DIGEST_EQUAL/DIGEST_NOT_EQUAL
    private final String digest;

    private CompareCondition(Condition condition, V value, String digestHex) {
        this.condition = condition;
        this.value = value;
        this.digest = digestHex;
    }

    public <K> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Factory methods for creating value- and digest-based conditions
    public static <V> CompareCondition<V> valueEq(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> CompareCondition<V> valueNe(V value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> CompareCondition<V> digestEq(String hex16Digest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <V> CompareCondition<V> digestNe(String hex16Digest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Condition getCondition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDigest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
