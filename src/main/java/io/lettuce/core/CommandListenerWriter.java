/*
 * Copyright 2020-Present, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 *
 * This file contains contributions from third-party contributors
 * licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.lettuce.core;

import java.time.Clock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import io.lettuce.core.event.command.CommandFailedEvent;
import io.lettuce.core.event.command.CommandListener;
import io.lettuce.core.event.command.CommandStartedEvent;
import io.lettuce.core.event.command.CommandSucceededEvent;
import io.lettuce.core.internal.ExceptionFactory;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.protocol.CommandWrapper;
import io.lettuce.core.protocol.ConnectionFacade;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.resource.ClientResources;

/**
 * Writer for command listeners.
 *
 * @author Mikhael Sokolov
 * @author Mark Paluch
 * @since 6.1
 */
@SuppressWarnings("unchecked")
public class CommandListenerWriter implements RedisChannelWriter, Delegating<RedisChannelWriter> {

    private final RedisChannelWriter delegate;

    private final CommandListener listener;

    private final Clock clock = Clock.systemDefaultZone();

    public CommandListenerWriter(RedisChannelWriter delegate, List<CommandListener> listeners) {
        this.delegate = delegate;
        this.listener = new CommandListenerMulticaster(new ArrayList<>(listeners));
    }

    public static boolean isSupported(List<CommandListener> commandListeners) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V, T> RedisCommand<K, V, T> write(RedisCommand<K, V, T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <K, V> Collection<RedisCommand<K, V, ?>> write(Collection<? extends RedisCommand<K, V, ?>> redisCommands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CompletableFuture<Void> closeAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setConnectionFacade(ConnectionFacade connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setAutoFlushCommands(boolean autoFlush) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void flushCommands() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClientResources getClientResources() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RedisChannelWriter getDelegate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class RedisCommandListenerCommand<K, V, T> extends CommandWrapper<K, V, T> {

        private final Clock clock;

        private final Map<String, Object> context;

        private final long startedAt;

        private final CommandListener listener;

        public RedisCommandListenerCommand(RedisCommand<K, V, T> command, Clock clock, Map<String, Object> context, long startedAt, CommandListener listener) {
            super(command);
            this.clock = clock;
            this.context = context;
            this.startedAt = startedAt;
            this.listener = listener;
        }

        @Override
        protected void doOnComplete() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void doOnError(Throwable throwable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void cancel() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Wraps multiple command listeners into one multicaster.
     *
     * @author Mikhael Sokolov
     * @since 6.1
     */
    public static class CommandListenerMulticaster implements CommandListener {

        private final List<CommandListener> listeners;

        public CommandListenerMulticaster(List<CommandListener> listeners) {
            this.listeners = listeners;
        }

        @Override
        public void commandStarted(CommandStartedEvent event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void commandSucceeded(CommandSucceededEvent event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void commandFailed(CommandFailedEvent event) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
