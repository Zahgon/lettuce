package io.lettuce.core.internal;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * This class is part of the internal API and may change without further notice.
 *
 * @author Mark Paluch
 * @since 4.2
 */
public class LettuceFactories {

    /**
     * Threshold used to determine queue implementation. A queue size above the size indicates usage of
     * {@link LinkedBlockingQueue} otherwise {@link ArrayBlockingQueue}.
     */
    private static final int ARRAY_QUEUE_THRESHOLD = Integer.getInteger("io.lettuce.core.LettuceFactories.array-queue-threshold", 200000);

    public static <T> Queue<T> newConcurrentQueue(int maxSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> Deque<T> newSpScQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> LinkedBlockingQueue<T> newBlockingQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
