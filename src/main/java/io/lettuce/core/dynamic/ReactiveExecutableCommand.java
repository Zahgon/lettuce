package io.lettuce.core.dynamic;

import io.lettuce.core.AbstractRedisReactiveCommands;

/**
 * An {@link ExecutableCommand} that is executed using reactive infrastructure.
 *
 * @author Mark Paluch
 * @since 5.0
 */
class ReactiveExecutableCommand implements ExecutableCommand {

    private final CommandMethod commandMethod;

    private final ReactiveCommandSegmentCommandFactory commandFactory;

    private final AbstractRedisReactiveCommands<Object, Object> redisReactiveCommands;

    ReactiveExecutableCommand(CommandMethod commandMethod, ReactiveCommandSegmentCommandFactory commandFactory, AbstractRedisReactiveCommands<Object, Object> redisReactiveCommands) {
        this.commandMethod = commandMethod;
        this.commandFactory = commandFactory;
        this.redisReactiveCommands = redisReactiveCommands;
    }

    @Override
    public Object execute(Object[] parameters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object dispatch(Object[] arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommandMethod getCommandMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
