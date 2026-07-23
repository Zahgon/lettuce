package io.lettuce.core.cluster;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ProtocolKeyword;
import io.lettuce.core.protocol.ReadOnlyCommands;

/**
 * Contains all command names that are read-only commands.
 *
 * @author Mark Paluch
 * @since 6.2.5
 */
public class ClusterReadOnlyCommands {

    private static final Set<CommandType> READ_ONLY_COMMANDS = EnumSet.noneOf(CommandType.class);

    private static final ReadOnlyCommands.ReadOnlyPredicate PREDICATE = command -> isReadOnlyCommand(command.getType());

    static {
        READ_ONLY_COMMANDS.addAll(ReadOnlyCommands.getReadOnlyCommands());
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

    public static ReadOnlyCommands.ReadOnlyPredicate asPredicate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    enum CommandName {

        // Pub/Sub commands are no key-space commands so they are safe to execute on replica nodes
        PUBLISH,
        PUBSUB,
        PSUBSCRIBE,
        PUNSUBSCRIBE,
        SUBSCRIBE,
        UNSUBSCRIBE,
        SSUBSCRIBE
    }
}
