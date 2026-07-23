/*
 * Copyright 2021-Present, Redis Ltd. and Contributors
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
package io.lettuce.core;

import static io.lettuce.core.protocol.CommandKeyword.*;
import java.util.ArrayList;
import java.util.List;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ProtocolKeyword;

/**
 * Argument list builder for the Redis <a href="https://redis.io/commands/acl-setuser">ACL SETUSER</a> command.
 * <p>
 * {@link AclSetuserArgs} is a mutable object and instances should be used only once to avoid shared mutable state.
 *
 * @author Mikhael Sokolov
 * @author Rohan Nagar
 * @since 6.1
 */
public class AclSetuserArgs implements CompositeArgument {

    private final List<Argument> arguments = new ArrayList<>();

    /**
     * Builder entry points for {@link AclSetuserArgs}.
     */
    public static class Builder {

        /**
         * Utility constructor.
         */
        private Builder() {
        }

        public static AclSetuserArgs on() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs off() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs keyPattern(String keyPattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs allKeys() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs resetKeys() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs channelPattern(String channelPattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs allChannels() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs resetChannels() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs addCommand(CommandType command) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs addCommand(CommandType command, ProtocolKeyword subCommand) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs allCommands() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs removeCommand(CommandType command) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs removeCommand(CommandType command, ProtocolKeyword subCommand) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs noCommands() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs addCategory(AclCategory category) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs removeCategory(AclCategory category) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs nopass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs resetpass() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs addPassword(String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs addHashedPassword(String hashedPassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs removePassword(String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs removeHashedPassword(String hashedPassword) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static AclSetuserArgs reset() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public AclSetuserArgs on() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs off() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs keyPattern(String keyPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs allKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs resetKeys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs channelPattern(String channelPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs allChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs resetChannels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs addCommand(CommandType command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs addCommand(CommandType command, ProtocolKeyword subCommand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs allCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs removeCommand(CommandType command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs removeCommand(CommandType command, ProtocolKeyword subCommand) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs noCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs addCategory(AclCategory category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs removeCategory(AclCategory category) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs nopass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs resetpass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs addPassword(String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs addHashedPassword(String hashedPassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs removePassword(String password) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs removeHashedPassword(String hashedPassword) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AclSetuserArgs reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> void build(CommandArgs<K, V> args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class CommandSubcommandPair {

        private final CommandType command;

        private final ProtocolKeyword subCommand;

        private CommandSubcommandPair(CommandType command, ProtocolKeyword subCommand) {
            this.command = command;
            this.subCommand = subCommand;
        }

        public CommandType getCommand() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ProtocolKeyword getSubCommand() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Internal interface that is the base for all ACL SETUSER arguments.
     */
    private interface Argument {

        <K, V> void build(CommandArgs<K, V> args);
    }

    static class KeywordArgument implements Argument {

        private final ProtocolKeyword value;

        public KeywordArgument(ProtocolKeyword value) {
            this.value = value;
        }

        @Override
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class StringArgument implements Argument {

        private final String value;

        public StringArgument(String value) {
            this.value = value;
        }

        @Override
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class Active extends KeywordArgument {

        Active(boolean active) {
            super(active ? ON : OFF);
        }
    }

    private static class Reset extends KeywordArgument {

        public Reset() {
            super(RESET);
        }
    }

    private static class AllKeys extends KeywordArgument {

        public AllKeys() {
            super(ALLKEYS);
        }
    }

    private static class ResetKeys extends KeywordArgument {

        public ResetKeys() {
            super(RESETKEYS);
        }
    }

    private static class KeyPattern extends StringArgument {

        KeyPattern(String keyPattern) {
            super("~" + keyPattern);
        }
    }

    private static class ChannelPattern extends StringArgument {

        ChannelPattern(String channelPattern) {
            super("&" + channelPattern);
        }
    }

    private static class AllChannels extends KeywordArgument {

        public AllChannels() {
            super(ALLCHANNELS);
        }
    }

    private static class ResetChannels extends KeywordArgument {

        public ResetChannels() {
            super(RESETCHANNELS);
        }
    }

    private static class AllCommands extends KeywordArgument {

        public AllCommands() {
            super(ALLCOMMANDS);
        }
    }

    private static class AddCommand implements Argument {

        private final CommandSubcommandPair command;

        AddCommand(CommandSubcommandPair command) {
            this.command = command;
        }

        @Override
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class RemoveCommand implements Argument {

        private final CommandSubcommandPair command;

        RemoveCommand(CommandSubcommandPair command) {
            this.command = command;
        }

        @Override
        public <K, V> void build(CommandArgs<K, V> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class NoCommands extends KeywordArgument {

        public NoCommands() {
            super(NOCOMMANDS);
        }
    }

    private static class AddCategory extends StringArgument {

        AddCategory(AclCategory category) {
            super("+@" + category.name());
        }
    }

    private static class RemoveCategory extends StringArgument {

        RemoveCategory(AclCategory category) {
            super("-@" + category.name());
        }
    }

    private static class NoPass extends KeywordArgument {

        public NoPass() {
            super(NOPASS);
        }
    }

    private static class ResetPass extends KeywordArgument {

        public ResetPass() {
            super(RESETPASS);
        }
    }

    private static class AddPassword extends StringArgument {

        AddPassword(String password) {
            super(">" + password);
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class AddHashedPassword extends StringArgument {

        AddHashedPassword(String password) {
            super("#" + password);
        }
    }

    private static class RemovePassword extends StringArgument {

        RemovePassword(String password) {
            super("<" + password);
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class RemoveHashedPassword extends StringArgument {

        RemoveHashedPassword(String password) {
            super("!" + password);
        }
    }
}
