package io.lettuce.core.protocol;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import io.lettuce.core.protocol.CommandArgs.CharArrayArgument;
import io.lettuce.core.protocol.CommandArgs.SingularArgument;
import io.lettuce.core.protocol.CommandArgs.StringArgument;

/**
 * Accessor for first encoded key, first string and first {@link Long integer} argument of {@link CommandArgs}. This class is
 * part of the internal API and may change without further notice.
 *
 * @author Mark Paluch
 * @since 4.4
 */
public class CommandArgsAccessor {

    @SuppressWarnings("unchecked")
    public static <K, V> ByteBuffer encodeFirstKey(CommandArgs<K, V> commandArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <K, V> String getFirstString(CommandArgs<K, V> commandArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <K, V> char[] getFirstCharArray(CommandArgs<K, V> commandArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> List<String> getStringArguments(CommandArgs<K, V> commandArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> List<char[]> getCharArrayArguments(CommandArgs<K, V> commandArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <K, V> Long getFirstInteger(CommandArgs<K, V> commandArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
