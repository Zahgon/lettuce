/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.json.arguments;

import io.lettuce.core.CompositeArgument;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/acl-setuser">JSON.GET</a> command.
 * <p>
 * {@link JsonGetArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Tihomir Mateev
 * @since 6.5
 */
public class JsonGetArgs implements CompositeArgument {

    private String indent;

    private String newline;

    private String space;

    /**
     * Builder entry points for {@link JsonGetArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static JsonGetArgs indent(String indent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static JsonGetArgs newline(String newline) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static JsonGetArgs space(String space) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static JsonGetArgs defaults() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public JsonGetArgs indent(String indent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonGetArgs newline(String newline) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonGetArgs space(String space) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JsonGetArgs defaults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
