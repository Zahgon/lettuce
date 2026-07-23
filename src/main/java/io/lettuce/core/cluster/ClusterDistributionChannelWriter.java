/*
 * Copyright 2011-Present, Redis Ltd. and Contributors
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
package io.lettuce.core.cluster;

import static io.lettuce.core.cluster.SlotHash.*;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.CommandListenerWriter;
import io.lettuce.core.ReadFrom;
import io.lettuce.core.RedisChannelHandler;
import io.lettuce.core.RedisChannelWriter;
import io.lettuce.core.RedisException;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.cluster.event.AskRedirectionEvent;
import io.lettuce.core.cluster.event.MovedRedirectionEvent;
import io.lettuce.core.cluster.models.partitions.Partitions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.codec.StringCodec;
import io.lettuce.core.event.Event;
import io.lettuce.core.internal.Futures;
import io.lettuce.core.internal.HostAndPort;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.output.StatusOutput;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandExpiryWriter;
import io.lettuce.core.protocol.CommandKeyword;
import io.lettuce.core.protocol.CommandType;
import io.lettuce.core.protocol.ConnectionFacade;
import io.lettuce.core.protocol.ConnectionIntent;
import io.lettuce.core.protocol.DefaultEndpoint;
import io.lettuce.core.protocol.ReadOnlyCommands;
import io.lettuce.core.protocol.RedisCommand;
import io.lettuce.core.resource.ClientResources;

/**
 * Channel writer for cluster operation. This writer looks up the right partition by hash/slot for the operation.
 *
 * @author Mark Paluch
 * @author Jim Brunner
 * @since 3.0
 */
class ClusterDistributionChannelWriter implements RedisChannelWriter {

    private final RedisChannelWriter defaultWriter;

    private final ClientOptions clientOptions;

    private final ReadOnlyCommands.ReadOnlyPredicate readOnlyCommands;

    private final ClusterEventListener clusterEventListener;

    private final int executionLimit;

    private ClusterConnectionProvider clusterConnectionProvider;

    private AsyncClusterConnectionProvider asyncClusterConnectionProvider;

    private boolean closed = false;

    private volatile Partitions partitions;

    ClusterDistributionChannelWriter(RedisChannelWriter defaultWriter, ClientOptions clientOptions, ClusterEventListener clusterEventListener) {
        if (clientOptions instanceof ClusterClientOptions) {
            this.executionLimit = ((ClusterClientOptions) clientOptions).getMaxRedirects();
        } else {
            this.executionLimit = 5;
        }
        this.defaultWriter = defaultWriter;
        this.clientOptions = clientOptions;
        this.readOnlyCommands = clientOptions.getReadOnlyCommands();
        this.clusterEventListener = clusterEventListener;
    }

    @Override
    public <K, V, T> RedisCommand<K, V, T> write(RedisCommand<K, V, T> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <K, V, T> RedisCommand<K, V, T> doWrite(RedisCommand<K, V, T> command) {
        if (command instanceof ClusterCommand && !command.isDone()) {
            ClusterCommand<K, V, T> clusterCommand = (ClusterCommand<K, V, T>) command;
            if (clusterCommand.isMoved() || clusterCommand.isAsk()) {
                HostAndPort target;
                boolean asking;
                ByteBuffer firstEncodedKey = clusterCommand.getArgs().getFirstEncodedKey();
                String keyAsString = null;
                int slot = -1;
                if (firstEncodedKey != null) {
                    firstEncodedKey.mark();
                    keyAsString = StringCodec.UTF8.decodeKey(firstEncodedKey);
                    firstEncodedKey.reset();
                    slot = getSlot(firstEncodedKey);
                }
                if (clusterCommand.isMoved()) {
                    target = getMoveTarget(partitions, clusterCommand.getError());
                    clusterEventListener.onMovedRedirection();
                    asking = false;
                    publish(new MovedRedirectionEvent(clusterCommand.getType().toString(), keyAsString, slot, clusterCommand.getError()));
                } else {
                    target = getAskTarget(clusterCommand.getError());
                    asking = true;
                    clusterEventListener.onAskRedirection();
                    publish(new AskRedirectionEvent(clusterCommand.getType().toString(), keyAsString, slot, clusterCommand.getError()));
                }
                command.getOutput().setError((String) null);
                CompletableFuture<StatefulRedisConnection<K, V>> connectFuture = asyncClusterConnectionProvider.getConnectionAsync(ConnectionIntent.WRITE, target.getHostText(), target.getPort());
                if (isSuccessfullyCompleted(connectFuture)) {
                    writeCommand(command, asking, connectFuture.join(), null);
                } else {
                    connectFuture.whenComplete((connection, throwable) -> writeCommand(command, asking, connection, throwable));
                }
                return command;
            }
        }
        ClusterCommand<K, V, T> commandToSend = getCommandToSend(command);
        CommandArgs<K, V> args = command.getArgs();
        // exclude CLIENT commands from cluster routing
        if (args != null && !CommandType.CLIENT.equals(commandToSend.getType())) {
            ByteBuffer encodedKey = args.getFirstEncodedKey();
            if (encodedKey != null) {
                int hash = getSlot(encodedKey);
                ConnectionIntent connectionIntent = getIntent(command);
                CompletableFuture<StatefulRedisConnection<K, V>> connectFuture = ((AsyncClusterConnectionProvider) clusterConnectionProvider).getConnectionAsync(connectionIntent, hash);
                if (isSuccessfullyCompleted(connectFuture)) {
                    writeCommand(commandToSend, false, connectFuture.join(), null);
                } else {
                    connectFuture.whenComplete((connection, throwable) -> writeCommand(commandToSend, false, connection, throwable));
                }
                return commandToSend;
            }
        }
        writeCommand(commandToSend, defaultWriter);
        return commandToSend;
    }

    private void publish(Event event) {
        ClientResources clientResources = getClientResources();
        if (clientResources != null) {
            clientResources.eventBus().publish(event);
        }
    }

    private static boolean isSuccessfullyCompleted(CompletableFuture<?> connectFuture) {
        return connectFuture.isDone() && !connectFuture.isCompletedExceptionally();
    }

    @SuppressWarnings("unchecked")
    private <K, V, T> ClusterCommand<K, V, T> getCommandToSend(RedisCommand<K, V, T> command) {
        if (command instanceof ClusterCommand) {
            return (ClusterCommand<K, V, T>) command;
        }
        return new ClusterCommand<>(command, this, executionLimit);
    }

    @SuppressWarnings("unchecked")
    private static <K, V> void writeCommand(RedisCommand<K, V, ?> command, boolean asking, StatefulRedisConnection<K, V> connection, Throwable throwable) {
        if (throwable != null) {
            command.completeExceptionally(throwable);
            return;
        }
        try {
            if (asking) {
                // set asking bit
                writeCommands(Arrays.asList(asking(), command), ((RedisChannelHandler<K, V>) connection).getChannelWriter());
            } else {
                writeCommand(command, ((RedisChannelHandler<K, V>) connection).getChannelWriter());
            }
        } catch (Exception e) {
            command.completeExceptionally(e);
        }
    }

    private static <V, K> RedisCommand<K, V, ?> asking() {
        return new Command(CommandType.ASKING, new StatusOutput<>(StringCodec.ASCII), new CommandArgs<>(StringCodec.ASCII));
    }

    private static <K, V> void writeCommand(RedisCommand<K, V, ?> command, RedisChannelWriter writer) {
        try {
            getWriterToUse(writer).write(command);
        } catch (Exception e) {
            command.completeExceptionally(e);
        }
    }

    private static <K, V> void writeCommands(Collection<RedisCommand<K, V, ?>> commands, RedisChannelWriter writer) {
        try {
            getWriterToUse(writer).write(commands);
        } catch (Exception e) {
            commands.forEach(command -> command.completeExceptionally(e));
        }
    }

    private static RedisChannelWriter getWriterToUse(RedisChannelWriter writer) {
        RedisChannelWriter writerToUse = writer;
        if (writer instanceof ClusterDistributionChannelWriter) {
            writerToUse = ((ClusterDistributionChannelWriter) writer).defaultWriter;
        }
        return writerToUse;
    }

    @SuppressWarnings("unchecked")
    @Override
    public <K, V> Collection<RedisCommand<K, V, ?>> write(Collection<? extends RedisCommand<K, V, ?>> commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    ConnectionIntent getIntent(Collection<? extends RedisCommand<?, ?, ?>> commands) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ConnectionIntent getIntent(RedisCommand<?, ?, ?> command) {
        return readOnlyCommands.isReadOnly(command) ? ConnectionIntent.READ : ConnectionIntent.WRITE;
    }

    static HostAndPort getMoveTarget(Partitions partitions, String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static HostAndPort getAskTarget(String errorMessage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("rawtypes")
    public CompletableFuture<Void> closeAsync() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void disconnectDefaultEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DefaultEndpoint unwrapDefaultEndpoint() {
        RedisChannelWriter writer = this.defaultWriter;
        while (!(writer instanceof DefaultEndpoint)) {
            if (writer instanceof CommandListenerWriter) {
                writer = ((CommandListenerWriter) writer).getDelegate();
                continue;
            }
            if (writer instanceof CommandExpiryWriter) {
                writer = ((CommandExpiryWriter) writer).getDelegate();
                continue;
            }
            throw new IllegalStateException(String.format("Cannot unwrap defaultWriter %s into DefaultEndpoint", writer));
        }
        return (DefaultEndpoint) writer;
    }

    @Override
    public void setConnectionFacade(ConnectionFacade redisChannelHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ClientResources getClientResources() {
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

    public ClusterConnectionProvider getClusterConnectionProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setClusterConnectionProvider(ClusterConnectionProvider clusterConnectionProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPartitions(Partitions partitions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Partitions getPartitions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReadFrom(ReadFrom readFrom) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ReadFrom getReadFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class SlotIntent {

        final int slotHash;

        final ConnectionIntent connectionIntent;

        private static final SlotIntent[] READ;

        private static final SlotIntent[] WRITE;

        static {
            READ = new SlotIntent[SlotHash.SLOT_COUNT];
            WRITE = new SlotIntent[SlotHash.SLOT_COUNT];
            IntStream.range(0, SlotHash.SLOT_COUNT).forEach(i -> {
                READ[i] = new SlotIntent(i, ConnectionIntent.READ);
                WRITE[i] = new SlotIntent(i, ConnectionIntent.WRITE);
            });
        }

        private SlotIntent(int slotHash, ConnectionIntent connectionIntent) {
            this.slotHash = slotHash;
            this.connectionIntent = connectionIntent;
        }

        public static SlotIntent of(ConnectionIntent connectionIntent, int slot) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
