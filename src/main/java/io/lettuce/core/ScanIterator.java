package io.lettuce.core;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import io.lettuce.core.api.sync.RedisHashCommands;
import io.lettuce.core.api.sync.RedisKeyCommands;
import io.lettuce.core.api.sync.RedisSetCommands;
import io.lettuce.core.api.sync.RedisSortedSetCommands;
import io.lettuce.core.internal.LettuceAssert;

/**
 * Scan command support exposed through {@link Iterator}.
 * <p>
 * {@link ScanIterator} uses synchronous command interfaces to scan over keys ({@code SCAN}), sets ({@code SSCAN}), sorted sets
 * ({@code ZSCAN}), and hashes ({@code HSCAN}). A {@link ScanIterator} is stateful and not thread-safe. Instances can be used
 * only once to iterate over results.
 * <p>
 * Use {@link ScanArgs#limit(long)} to set the batch size.
 * <p>
 * Data structure scanning is progressive and stateful and demand-aware. It supports full iterations (until all received cursors
 * are exhausted) and premature termination. Subsequent scan commands to fetch the cursor data get only issued if the caller
 * signals demand by consuming the {@link ScanIterator}.
 *
 * @param <T> Element type
 * @author Mark Paluch
 * @since 4.4
 */
public abstract class ScanIterator<T> implements Iterator<T> {

    private ScanIterator() {
    }

    public static <K, V> ScanIterator<K> scan(RedisKeyCommands<K, V> commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> ScanIterator<K> scan(RedisKeyCommands<K, V> commands, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <K, V> ScanIterator<K> scan(RedisKeyCommands<K, V> commands, Optional<ScanArgs> scanArgs) {
        LettuceAssert.notNull(commands, "RedisKeyCommands must not be null");
        return new SyncScanIterator<K>() {

            @Override
            protected ScanCursor nextScanCursor(ScanCursor scanCursor) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            private KeyScanCursor<K> getNextScanCursor(ScanCursor scanCursor) {
                if (scanCursor == null) {
                    return scanArgs.map(commands::scan).orElseGet(commands::scan);
                }
                return scanArgs.map((scanArgs) -> commands.scan(scanCursor, scanArgs)).orElseGet(() -> commands.scan(scanCursor));
            }
        };
    }

    public static <K, V> ScanIterator<KeyValue<K, V>> hscan(RedisHashCommands<K, V> commands, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> ScanIterator<K> hscanNovalues(RedisHashCommands<K, V> commands, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> ScanIterator<KeyValue<K, V>> hscan(RedisHashCommands<K, V> commands, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> ScanIterator<K> hscanNovalues(RedisHashCommands<K, V> commands, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <K, V> ScanIterator<KeyValue<K, V>> hscan(RedisHashCommands<K, V> commands, K key, Optional<ScanArgs> scanArgs) {
        LettuceAssert.notNull(commands, "RedisKeyCommands must not be null");
        LettuceAssert.notNull(key, "Key must not be null");
        return new SyncScanIterator<KeyValue<K, V>>() {

            @Override
            protected ScanCursor nextScanCursor(ScanCursor scanCursor) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            private MapScanCursor<K, V> getNextScanCursor(ScanCursor scanCursor) {
                if (scanCursor == null) {
                    return scanArgs.map(scanArgs -> commands.hscan(key, scanArgs)).orElseGet(() -> commands.hscan(key));
                }
                return scanArgs.map((scanArgs) -> commands.hscan(key, scanCursor, scanArgs)).orElseGet(() -> commands.hscan(key, scanCursor));
            }
        };
    }

    private static <K, V> ScanIterator<K> hscanNovalues(RedisHashCommands<K, V> commands, K key, Optional<ScanArgs> scanArgs) {
        LettuceAssert.notNull(commands, "RedisKeyCommands must not be null");
        LettuceAssert.notNull(key, "Key must not be null");
        return new SyncScanIterator<K>() {

            @Override
            protected ScanCursor nextScanCursor(ScanCursor scanCursor) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            private KeyScanCursor<K> getNextScanCursor(ScanCursor scanCursor) {
                if (scanCursor == null) {
                    return scanArgs.map(scanArgs -> commands.hscanNovalues(key, scanArgs)).orElseGet(() -> commands.hscanNovalues(key));
                }
                return scanArgs.map((scanArgs) -> commands.hscanNovalues(key, scanCursor, scanArgs)).orElseGet(() -> commands.hscanNovalues(key, scanCursor));
            }
        };
    }

    public static <K, V> ScanIterator<V> sscan(RedisSetCommands<K, V> commands, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> ScanIterator<V> sscan(RedisSetCommands<K, V> commands, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <K, V> ScanIterator<V> sscan(RedisSetCommands<K, V> commands, K key, Optional<ScanArgs> scanArgs) {
        LettuceAssert.notNull(commands, "RedisKeyCommands must not be null");
        LettuceAssert.notNull(key, "Key must not be null");
        return new SyncScanIterator<V>() {

            @Override
            protected ScanCursor nextScanCursor(ScanCursor scanCursor) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            private ValueScanCursor<V> getNextScanCursor(ScanCursor scanCursor) {
                if (scanCursor == null) {
                    return scanArgs.map(scanArgs -> commands.sscan(key, scanArgs)).orElseGet(() -> commands.sscan(key));
                }
                return scanArgs.map((scanArgs) -> commands.sscan(key, scanCursor, scanArgs)).orElseGet(() -> commands.sscan(key, scanCursor));
            }
        };
    }

    public static <K, V> ScanIterator<ScoredValue<V>> zscan(RedisSortedSetCommands<K, V> commands, K key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> ScanIterator<ScoredValue<V>> zscan(RedisSortedSetCommands<K, V> commands, K key, ScanArgs scanArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <K, V> ScanIterator<ScoredValue<V>> zscan(RedisSortedSetCommands<K, V> commands, K key, Optional<ScanArgs> scanArgs) {
        LettuceAssert.notNull(commands, "RedisKeyCommands must not be null");
        LettuceAssert.notNull(key, "Key must not be null");
        return new SyncScanIterator<ScoredValue<V>>() {

            @Override
            protected ScanCursor nextScanCursor(ScanCursor scanCursor) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            private ScoredValueScanCursor<V> getNextScanCursor(ScanCursor scanCursor) {
                if (scanCursor == null) {
                    return scanArgs.map(scanArgs -> commands.zscan(key, scanArgs)).orElseGet(() -> commands.zscan(key));
                }
                return scanArgs.map((scanArgs) -> commands.zscan(key, scanCursor, scanArgs)).orElseGet(() -> commands.zscan(key, scanCursor));
            }
        };
    }

    public Stream<T> stream() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Synchronous {@link ScanIterator} implementation.
     *
     * @param <T>
     */
    private static abstract class SyncScanIterator<T> extends ScanIterator<T> {

        private ScanCursor scanCursor;

        protected Iterator<T> chunk = null;

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private boolean hasChunkElements() {
            return chunk.hasNext();
        }

        @Override
        public T next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract ScanCursor nextScanCursor(ScanCursor scanCursor);
    }
}
