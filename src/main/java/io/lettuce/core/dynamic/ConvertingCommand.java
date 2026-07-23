package io.lettuce.core.dynamic;

import java.util.concurrent.ExecutionException;

/**
 * A {@link ExecutableCommand} that uses {@link ConversionService} to convert the result of a decorated
 * {@link ExecutableCommand}.
 *
 * @author Mark Paluch
 * @since 5.0
 */
class ConvertingCommand implements ExecutableCommand {

    private final ConversionService conversionService;

    private final ExecutableCommand delegate;

    public ConvertingCommand(ConversionService conversionService, ExecutableCommand delegate) {
        this.conversionService = conversionService;
        this.delegate = delegate;
    }

    @Override
    public Object execute(Object[] parameters) throws ExecutionException, InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CommandMethod getCommandMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
