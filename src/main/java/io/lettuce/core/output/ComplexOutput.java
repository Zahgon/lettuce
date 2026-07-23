/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.output;

import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.codec.StringCodec;
import io.lettuce.core.internal.LettuceFactories;
import java.nio.ByteBuffer;
import java.util.Deque;

/**
 * An implementation of the {@link CommandOutput} that is used in combination with a given {@link ComplexDataParser} to produce
 * a domain object from the data extracted from the server. Since there already are implementations of the {@link CommandOutput}
 * interface for most simple types, this implementation is better suited to parse complex, often nested, data structures, for
 * example a map containing other maps, arrays or sets as values for one or more of its keys.
 * <p>
 * The implementation of the {@link ComplexDataParser} is responsible for mapping the data from the result to meaningful
 * properties that the user of the Lettuce driver could then use in a statically typed manner.
 *
 * @see ComplexDataParser
 * @author Tihomir Mateev
 * @since 6.5
 */
public class ComplexOutput<K, V, T> extends CommandOutput<K, V, T> {

    private final Deque<ComplexData> dataStack;

    private final ComplexDataParser<T> parser;

    protected ComplexData data;

    /**
     * Constructs a new instance of the {@link ComplexOutput}
     *
     * @param codec the {@link RedisCodec} to be applied
     */
    public ComplexOutput(RedisCodec<K, V> codec, ComplexDataParser<T> parser) {
        super(codec, null);
        dataStack = LettuceFactories.newSpScQueue();
        this.parser = parser;
    }

    @Override
    public T get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(long integer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(double number) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void set(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setSingle(ByteBuffer bytes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void complete(int depth) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multi(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void multi(ComplexData newData) {
        // if there is no data set, then we are at the root object
        if (data == null) {
            data = newData;
            return;
        }
        // otherwise we need to nest the provided structure
        data.storeObject(newData);
        dataStack.push(data);
        data = newData;
    }

    @Override
    public void multiSet(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multiArray(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void multiMap(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
