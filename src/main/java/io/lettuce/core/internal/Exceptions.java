package io.lettuce.core.internal;

import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeoutException;
import io.lettuce.core.RedisCommandExecutionException;
import io.lettuce.core.RedisCommandInterruptedException;
import io.lettuce.core.RedisCommandTimeoutException;
import io.lettuce.core.RedisException;

/**
 * Exception handling and utils to operate on.
 *
 * @author Mark Paluch
 * @since 6.0
 */
public class Exceptions {

    public static Throwable unwrap(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RuntimeException bubble(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RuntimeException fromSynchronization(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
