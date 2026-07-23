package io.lettuce.core.cluster;

import java.util.*;
import io.lettuce.core.models.command.CommandDetail;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ProtocolKeyword;

/**
 * Value object representing the current Redis state regarding its commands.
 * <p>
 * {@link CommandSet} caches command details and uses {@link CommandType}.
 *
 * @author Mark Paluch
 * @since 4.4
 */
class CommandSet {

    private final Map<String, CommandDetail> commands;

    private final EnumSet<CommandType> availableCommands = EnumSet.noneOf(CommandType.class);

    public CommandSet(Collection<CommandDetail> commands) {
        Map<String, CommandDetail> map = new HashMap<>();
        for (CommandDetail command : commands) {
            map.put(command.getName().toLowerCase(), command);
            CommandType commandType = getCommandType(command);
            if (commandType != null) {
                availableCommands.add(commandType);
            }
        }
        this.commands = map;
    }

    private static CommandType getCommandType(CommandDetail command) {
        try {
            return CommandType.valueOf(command.getName().toUpperCase(Locale.US));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public boolean hasCommand(ProtocolKeyword commandName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
