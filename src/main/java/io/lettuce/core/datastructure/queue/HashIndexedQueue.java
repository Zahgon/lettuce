/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.datastructure.queue;

import java.util.AbstractQueue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import io.lettuce.core.internal.LettuceAssert;
import org.jetbrains.annotations.NotNull;

/**
 * A queue implementation that supports O(1) removal of elements. The queue is backed by a hash map and a doubly linked list.
 *
 * @author chenxiaofan
 */
@SuppressWarnings("unchecked")
public class HashIndexedQueue<E> extends AbstractQueue<E> {

    // Object can be Node<E> or List<Node<E>>
    private final Map<E, Object> map;

    private Node<E> head;

    private Node<E> tail;

    private int size;

    private static class Node<E> {

        E value;

        Node<E> next;

        Node<E> prev;

        Node(E value) {
            this.value = value;
        }
    }

    /**
     * Create a new instance of the {@link HashIndexedQueue}.
     */
    public HashIndexedQueue() {
        map = new HashMap<>();
        size = 0;
    }

    @Override
    public boolean add(E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean offer(E e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E poll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public E peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class Iterator implements java.util.Iterator<E> {

        private Node<E> current;

        private Node<E> prev;

        private Iterator() {
            current = HashIndexedQueue.this.head;
            prev = null;
        }

        @Override
        public boolean hasNext() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public E next() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @NotNull
    @Override
    public Iterator iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean removeFirstOccurrence(Object element) {
        Object current = map.get(element);
        if (current == null) {
            return false;
        }
        if (current instanceof Node) {
            Node<E> node = (Node<E>) current;
            removeNode(node);
            map.remove(element);
        } else {
            List<Node<E>> nodes = (List<Node<E>>) current;
            Node<E> node = nodes.remove(0);
            if (nodes.isEmpty()) {
                map.remove(element);
            }
            removeNode(node);
        }
        size--;
        return true;
    }

    private boolean removeAllOccurrences(Object element) {
        Object current = map.get(element);
        if (current == null) {
            return false;
        }
        if (current instanceof Node) {
            final Node<E> node = (Node<E>) current;
            removeNode(node);
            size--;
        } else {
            final List<Node<E>> nodes = (List<Node<E>>) current;
            for (Node<E> node : nodes) {
                removeNode(node);
                size--;
            }
        }
        map.remove(element);
        return true;
    }

    private void removeNode(Node<E> node) {
        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }
        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }
    }

    private void removeNodeFromMap(Node<E> node) {
        E value = node.value;
        Object current = map.get(value);
        if (current instanceof Node) {
            LettuceAssert.assertState(current == node, "current != node");
            map.remove(value);
        } else {
            List<Node<E>> nodes = (List<Node<E>>) current;
            final boolean removed = nodes.remove(node);
            LettuceAssert.assertState(removed, "!nodes.remove(node)");
            if (nodes.isEmpty()) {
                map.remove(value);
            }
        }
    }
}
