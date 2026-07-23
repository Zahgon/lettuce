/*
 * Copyright 2020-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 *
 * This file contains contributions from third-party contributors
 * licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.lettuce.core.protocol;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Contains all command names that are read-only commands.
 *
 * @author Mark Paluch
 * @author Mingi Lee
 * @since 6.2.5
 */
public class ReadOnlyCommands {

    private static final Set<CommandType> READ_ONLY_COMMANDS = EnumSet.noneOf(CommandType.class);

    private static final ReadOnlyPredicate PREDICATE = command -> isReadOnlyCommand(command.getType());

    static {
        for (CommandName commandNames : CommandName.values()) {
            READ_ONLY_COMMANDS.add(CommandType.valueOf(commandNames.name()));
        }
    }

    public static boolean isReadOnlyCommand(ProtocolKeyword protocolKeyword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Set<CommandType> getReadOnlyCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReadOnlyPredicate asPredicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    enum CommandName {

        //
        ARCOUNT,
        //
        ARGET,
        //
        ARGETRANGE,
        //
        ARGREP,
        //
        ARINFO,
        //
        ARLASTITEMS,
        //
        ARLEN,
        //
        ARMGET,
        //
        ARNEXT,
        //
        AROP,
        //
        ARSCAN,
        //
        ASKING,
        //
        BITCOUNT,
        //
        BITPOS,
        //
        CLIENT,
        //
        COMMAND,
        //
        DUMP,
        //
        ECHO,
        //
        EVAL_RO,
        //
        EVALSHA_RO,
        //
        EXISTS,
        //
        FCALL_RO,
        //
        GEODIST,
        //
        GEOPOS,
        //
        GEORADIUS_RO,
        //
        GEORADIUSBYMEMBER_RO,
        //
        GEOSEARCH,
        //
        GEOHASH,
        //
        GET,
        //
        DIGEST,
        //
        GETBIT,
        //
        GETRANGE,
        //
        HEXISTS,
        //
        HGET,
        //
        HGETALL,
        //
        HKEYS,
        //
        HLEN,
        //
        HMGET,
        //
        HRANDFIELD,
        //
        HSCAN,
        //
        HSTRLEN,
        //
        HVALS,
        //
        INFO,
        //
        KEYS,
        //
        LINDEX,
        //
        LLEN,
        //
        LPOS,
        //
        LRANGE,
        //
        SORT_RO,
        //
        MGET,
        //
        PFCOUNT,
        //
        PTTL,
        //
        RANDOMKEY,
        //
        READWRITE,
        //
        SCAN,
        //
        SCARD,
        //
        SCRIPT,
        //
        SDIFF,
        //
        SINTER,
        //
        SISMEMBER,
        //
        SMISMEMBER,
        //
        SMEMBERS,
        //
        SRANDMEMBER,
        //
        SSCAN,
        //
        STRLEN,
        //
        SUNION,
        //
        TIME,
        //
        TTL,
        //
        TYPE,
        //
        XINFO,
        //
        XLEN,
        //
        XPENDING,
        //
        XRANGE,
        //
        XREVRANGE,
        //
        XREAD,
        //
        JSON_ARRINDEX,
        //
        JSON_ARRLEN,
        //
        JSON_GET,
        //
        JSON_MGET,
        //
        JSON_OBJKEYS,
        //
        JSON_OBJLEN,
        //
        JSON_STRLEN,
        //
        JSON_TYPE,
        //
        ZCARD,
        //
        ZCOUNT,
        //
        ZLEXCOUNT,
        //
        ZRANGE,
        ZRANDMEMBER,
        ZRANGEBYLEX,
        ZRANGEBYSCORE,
        ZRANK,
        ZREVRANGE,
        ZREVRANGEBYLEX,
        ZREVRANGEBYSCORE,
        ZREVRANK,
        ZSCAN,
        ZSCORE,
        // RediSearch (keyless read-only)
        FT_AGGREGATE,
        FT_SEARCH,
        FT_HYBRID,
        FT_EXPLAIN,
        FT_SPELLCHECK,
        FT_TAGVALS,
        FT_SYNDUMP,
        FT_LIST,
        FT_DICTDUMP
    }

    /**
     * A predicate to determine whether a command qualifies as Read-Only command.
     *
     * @since 6.2.4
     */
    @FunctionalInterface
    public interface ReadOnlyPredicate {

        /**
         * Evaluates this predicate on the given {@link RedisCommand}.
         *
         * @param command the input command.
         * @return {@code true} if the input argument matches the predicate, otherwise {@code false}
         */
        boolean isReadOnly(RedisCommand<?, ?, ?> command);

        default ReadOnlyPredicate and(ReadOnlyPredicate other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default ReadOnlyPredicate negate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default ReadOnlyPredicate or(ReadOnlyPredicate other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
