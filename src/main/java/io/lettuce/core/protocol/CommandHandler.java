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
package io.lettuce.core.protocol;

import static io.lettuce.core.ConnectionEvents.*;
import static io.lettuce.core.protocol.MaintenanceAwareConnectionWatchdog.REBIND_ATTRIBUTE;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.time.LocalTime;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import io.lettuce.core.ClientOptions;
import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.RedisException;
import io.lettuce.core.api.push.PushListener;
import io.lettuce.core.api.push.PushMessage;
import io.lettuce.core.datastructure.queue.HashIndexedQueue;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.internal.LettuceSets;
import io.lettuce.core.metrics.CommandLatencyRecorder;
import io.lettuce.core.output.CommandOutput;
import io.lettuce.core.output.PushOutput;
import io.lettuce.core.resource.ClientResources;
import io.lettuce.core.tracing.TraceContext;
import io.lettuce.core.tracing.TraceContextProvider;
import io.lettuce.core.tracing.Tracer;
import io.lettuce.core.tracing.Tracing;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.local.LocalAddress;
import io.netty.util.Recycler;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.logging.InternalLogLevel;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * A netty {@link ChannelHandler} responsible for writing redis commands and reading responses from the server.
 *
 * @author Will Glozer
 * @author Mark Paluch
 * @author Jongyeol Choi
 * @author Grzegorz Szpak
 * @author Daniel Albuquerque
 * @author Gavin Cook
 * @author Anuraag Agrawal
 * @author Tihomir Mateev
 */
public class CommandHandler extends ChannelDuplexHandler implements HasQueuedCommands {

    /**
     * When we encounter an unexpected {@link IOException} we look for these {@link Throwable#getMessage() messages} (because we
     * have no better way to distinguish) and log them at DEBUG rather than WARN, since they are generally caused by unclean
     * client disconnects rather than an actual problem.
     */
    static final Set<String> SUPPRESS_IO_EXCEPTION_MESSAGES = LettuceSets.unmodifiableSet("Connection reset by peer", "Broken pipe", "Connection timed out");

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(CommandHandler.class);

    private static final AtomicLong COMMAND_HANDLER_COUNTER = new AtomicLong();

    private final ClientOptions clientOptions;

    private final ClientResources clientResources;

    private final Endpoint endpoint;

    private final Queue<RedisCommand<?, ?, ?>> stack;

    private final long commandHandlerId = COMMAND_HANDLER_COUNTER.incrementAndGet();

    private final boolean traceEnabled = logger.isTraceEnabled();

    private final boolean debugEnabled = logger.isDebugEnabled();

    private final CommandLatencyRecorder commandLatencyRecorder;

    private final boolean latencyMetricsEnabled;

    private final boolean tracingEnabled;

    private final DecodeBufferPolicy decodeBufferPolicy;

    private final boolean boundedQueues;

    private final BackpressureSource backpressureSource = new BackpressureSource();

    private RedisStateMachine rsm;

    private Channel channel;

    private ByteBuf readBuffer;

    private boolean hasDecodeProgress;

    private PushOutput<ByteBuffer, ByteBuffer> pushOutput;

    private LifecycleState lifecycleState = LifecycleState.NOT_CONNECTED;

    private String logPrefix;

    private PristineFallbackCommand fallbackCommand;

    private boolean pristine;

    private Tracing.Endpoint tracedEndpoint;

    /**
     * Initialize a new instance that handles commands from the supplied queue.
     *
     * @param clientOptions client options for this connection, must not be {@code null}
     * @param clientResources client resources for this connection, must not be {@code null}
     * @param endpoint must not be {@code null}.
     */
    public CommandHandler(ClientOptions clientOptions, ClientResources clientResources, Endpoint endpoint) {
        LettuceAssert.notNull(clientOptions, "ClientOptions must not be null");
        LettuceAssert.notNull(clientResources, "ClientResources must not be null");
        LettuceAssert.notNull(endpoint, "RedisEndpoint must not be null");
        this.clientOptions = clientOptions;
        this.clientResources = clientResources;
        this.endpoint = endpoint;
        this.commandLatencyRecorder = clientResources.commandLatencyRecorder();
        this.latencyMetricsEnabled = commandLatencyRecorder.isEnabled();
        this.boundedQueues = clientOptions.getRequestQueueSize() != Integer.MAX_VALUE;
        this.stack = clientOptions.isUseHashIndexedQueue() ? new HashIndexedQueue<>() : new ArrayDeque<>();
        Tracing tracing = clientResources.tracing();
        this.tracingEnabled = tracing.isEnabled();
        this.decodeBufferPolicy = clientOptions.getDecodeBufferPolicy();
    }

    public Endpoint getEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Queue<RedisCommand<?, ?, ?>> getStack() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setState(LifecycleState lifecycleState) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setReadBuffer(ByteBuf readBuffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<RedisCommand<?, ?, ?>> drainQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected LifecycleState getState() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void channelRegistered(ChannelHandlerContext ctx) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void channelUnregistered(ChannelHandlerContext ctx) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static <T> List<T> drainCommands(Queue<T> source) {
        List<T> target = new ArrayList<>(source.size());
        T cmd;
        while ((cmd = source.poll()) != null) {
            target.add(cmd);
        }
        return target;
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeSingleCommand(ChannelHandlerContext ctx, RedisCommand<?, ?, ?> command, ChannelPromise promise) {
        if (!isWriteable(command)) {
            promise.trySuccess();
            return;
        }
        addToStack(command, promise);
        attachTracing(ctx, command);
        ctx.write(command, promise);
    }

    private void writeBatch(ChannelHandlerContext ctx, Collection<RedisCommand<?, ?, ?>> batch, ChannelPromise promise) {
        Collection<RedisCommand<?, ?, ?>> deduplicated = new LinkedHashSet<>(batch.size(), 1);
        for (RedisCommand<?, ?, ?> command : batch) {
            if (isWriteable(command) && !deduplicated.add(command)) {
                deduplicated.remove(command);
                command.completeExceptionally(new RedisException("Attempting to write duplicate command that is already enqueued: " + command));
            }
        }
        try {
            validateWrite(deduplicated.size());
        } catch (Exception e) {
            for (RedisCommand<?, ?, ?> redisCommand : deduplicated) {
                redisCommand.completeExceptionally(e);
            }
            throw e;
        }
        for (RedisCommand<?, ?, ?> command : deduplicated) {
            attachTracing(ctx, command);
            addToStack(command, promise);
        }
        if (!deduplicated.isEmpty()) {
            ctx.write(deduplicated, promise);
        } else {
            promise.trySuccess();
        }
    }

    private void attachTracing(ChannelHandlerContext ctx, RedisCommand<?, ?, ?> command) {
        if (!tracingEnabled || !(command instanceof CompleteableCommand)) {
            return;
        }
        TracedCommand<?, ?, ?> traced = CommandWrapper.unwrap(command, TracedCommand.class);
        TraceContextProvider provider = (traced == null ? clientResources.tracing().initialTraceContextProvider() : traced);
        Tracer tracer = clientResources.tracing().getTracerProvider().getTracer();
        if (provider != null) {
            TraceContext context = provider.getTraceContext();
            Tracer.Span span = tracer.nextSpan(context);
            span.name(command.getType().toString());
            if (tracedEndpoint != null) {
                span.remoteEndpoint(tracedEndpoint);
            } else {
                span.remoteEndpoint(clientResources.tracing().createEndpoint(ctx.channel().remoteAddress()));
            }
            span.start(command);
            if (traced != null) {
                traced.setSpan(span);
            }
        }
    }

    private void addToStack(RedisCommand<?, ?, ?> command, ChannelPromise promise) {
        try {
            if (!ActivationCommand.isActivationCommand(command)) {
                validateWrite(1);
            }
            if (command.getOutput() == null) {
                // fire&forget commands are excluded from metrics and replies
                complete(command);
            }
            RedisCommand<?, ?, ?> redisCommand = potentiallyWrapLatencyCommand(command);
            stack.add(redisCommand);
            if (!promise.isVoid()) {
                promise.addListener(AddToStack.newInstance(stack, redisCommand));
            }
        } catch (Exception e) {
            command.completeExceptionally(e);
            throw e;
        }
    }

    private void validateWrite(int commands) {
        if (usesBoundedQueues()) {
            // number of maintenance commands (AUTH, CLIENT SETNAME, SELECT, READONLY) should be allowed on top
            // of number of user commands to ensure the driver recovers properly from a disconnect
            if (stack.size() + commands > clientOptions.getRequestQueueSize())
                throw new RedisException("Internal stack size exceeded: " + clientOptions.getRequestQueueSize() + ". Commands are not accepted until the stack size drops.");
        }
    }

    private boolean usesBoundedQueues() {
        return boundedQueues;
    }

    private static boolean isWriteable(RedisCommand<?, ?, ?> command) {
        return !command.isDone();
    }

    private RedisCommand<?, ?, ?> potentiallyWrapLatencyCommand(RedisCommand<?, ?, ?> command) {
        if (!latencyMetricsEnabled) {
            return command;
        }
        if (command instanceof WithLatency) {
            WithLatency withLatency = (WithLatency) command;
            withLatency.firstResponse(-1);
            withLatency.sent(nanoTime());
            return command;
        }
        LatencyMeteredCommand<?, ?, ?> latencyMeteredCommand = new LatencyMeteredCommand<>(command);
        latencyMeteredCommand.firstResponse(-1);
        latencyMeteredCommand.sent(nanoTime());
        return latencyMeteredCommand;
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void decode(ChannelHandlerContext ctx, ByteBuf buffer) throws InterruptedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void notifyPushListeners(PushMessage notification) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean canDecode(ByteBuf buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isPushMessage(ByteBuf buffer) {
        return buffer.getByte(buffer.readerIndex()) == RedisStateMachine.State.Type.PUSH.marker;
    }

    protected boolean isPushDecode(ByteBuf buffer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isMessageDecode() {
        return !stack.isEmpty();
    }

    protected boolean canComplete(RedisCommand<?, ?, ?> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void complete(RedisCommand<?, ?, ?> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decode a command.
     *
     * @param ctx
     * @param buffer
     * @param command
     * @return
     */
    private boolean decode(ChannelHandlerContext ctx, ByteBuf buffer, RedisCommand<?, ?, ?> command) {
        if (latencyMetricsEnabled && command instanceof WithLatency) {
            WithLatency withLatency = (WithLatency) command;
            if (withLatency.getFirstResponse() == -1) {
                withLatency.firstResponse(nanoTime());
            }
            if (!decode0(ctx, buffer, command)) {
                return false;
            }
            recordLatency(withLatency, command);
            return true;
        }
        return decode0(ctx, buffer, command);
    }

    /**
     * Decode to a {@link CommandOutput}.
     *
     * @param ctx
     * @param buffer
     * @param output
     * @return
     */
    private boolean decode(ChannelHandlerContext ctx, ByteBuf buffer, CommandOutput<?, ?, ?> output) {
        return decode0(ctx, buffer, output);
    }

    private boolean decode0(ChannelHandlerContext ctx, ByteBuf buffer, RedisCommand<?, ?, ?> command) {
        if (!decode(buffer, command, getCommandOutput(command))) {
            if (command instanceof DemandAware.Sink) {
                DemandAware.Sink sink = (DemandAware.Sink) command;
                sink.setSource(backpressureSource);
                ctx.channel().config().setAutoRead(sink.hasDemand());
            }
            return false;
        }
        if (!ctx.channel().config().isAutoRead()) {
            ctx.channel().config().setAutoRead(true);
        }
        return true;
    }

    private boolean decode0(ChannelHandlerContext ctx, ByteBuf buffer, CommandOutput<?, ?, ?> pushOutput) {
        if (rsm != null && !rsm.decode(buffer, pushOutput, ctx::fireExceptionCaught)) {
            return false;
        }
        if (!ctx.channel().config().isAutoRead()) {
            ctx.channel().config().setAutoRead(true);
        }
        return true;
    }

    protected CommandOutput<?, ?, ?> getCommandOutput(RedisCommand<?, ?, ?> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean decode(ByteBuf buffer, CommandOutput<?, ?, ?> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean decode(ByteBuf buffer, RedisCommand<?, ?, ?> command, CommandOutput<?, ?, ?> output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Consume a response without having a command on the stack.
     *
     * @param buffer
     * @return {@code true} if the buffer decode was successful. {@code false} if the buffer was not decoded.
     */
    private boolean consumeResponse(ByteBuf buffer) {
        PristineFallbackCommand command = this.fallbackCommand;
        if (command == null || !command.isDone()) {
            if (debugEnabled) {
                logger.debug("{} Consuming response using FallbackCommand", logPrefix());
            }
            if (command == null) {
                command = new PristineFallbackCommand();
                this.fallbackCommand = command;
            }
            if (!decode(buffer, command.getOutput())) {
                return false;
            }
            if (isProtectedMode(command)) {
                onProtectedMode(command.getOutput().getError());
            }
        }
        return true;
    }

    private boolean isProtectedMode(RedisCommand<?, ?, ?> command) {
        return command != null && command.getOutput() != null && command.getOutput().hasError() && RedisConnectionException.isProtectedMode(command.getOutput().getError());
    }

    private void onProtectedMode(String message) {
        RedisConnectionException exception = new RedisConnectionException(message);
        endpoint.notifyException(exception);
        stack.forEach(cmd -> cmd.completeExceptionally(exception));
        stack.clear();
        if (channel != null) {
            channel.disconnect();
        }
    }

    protected void afterDecode(ChannelHandlerContext ctx, RedisCommand<?, ?, ?> command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void recordLatency(WithLatency withLatency, RedisCommand<?, ?, ?> command) {
        if (withLatency != null && latencyMetricsEnabled && channel != null && remote() != null) {
            long firstResponseLatency = withLatency.getFirstResponse() - withLatency.getSent();
            long completionLatency = nanoTime() - withLatency.getSent();
            commandLatencyRecorder.recordCommandLatency(local(), remote(), command, firstResponseLatency, completionLatency);
        }
    }

    private SocketAddress remote() {
        return channel.remoteAddress();
    }

    private SocketAddress local() {
        if (channel.localAddress() != null) {
            return channel.localAddress();
        }
        return LocalAddress.ANY;
    }

    boolean isConnected() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void reset() {
        resetInternals();
        cancelCommands("Reset", drainCommands(stack));
    }

    private void resetInternals() {
        if (rsm != null) {
            rsm.reset();
        }
        if (readBuffer != null && readBuffer.refCnt() > 0) {
            readBuffer.clear();
        }
    }

    private static void cancelCommands(String message, List<RedisCommand<?, ?, ?>> toCancel) {
        for (RedisCommand<?, ?, ?> cmd : toCancel) {
            if (cmd.getOutput() != null) {
                cmd.getOutput().setError(message);
            }
            cmd.cancel();
        }
    }

    public String getChannelId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String logPrefix() {
        if (logPrefix != null) {
            return logPrefix;
        }
        String buffer = "[" + ChannelLogDescriptor.logDescriptor(channel) + ", epid=" + endpoint.getId() + ", chid=0x" + getCommandHandlerId() + ']';
        return logPrefix = buffer;
    }

    private String getCommandHandlerId() {
        return Long.toHexString(commandHandlerId);
    }

    private static long nanoTime() {
        return System.nanoTime();
    }

    public enum LifecycleState {

        NOT_CONNECTED,
        REGISTERED,
        CONNECTED,
        ACTIVATING,
        ACTIVE,
        DISCONNECTED,
        DEACTIVATING,
        DEACTIVATED,
        CLOSED
    }

    /**
     * Source for backpressure.
     */
    class BackpressureSource implements DemandAware.Source {

        @Override
        public void requestMore() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    enum EnableAutoRead {

        INSTANCE
    }

    /**
     * Add to stack listener. This listener is pooled and must be {@link #recycle() recycled after usage}.
     */
    static class AddToStack implements GenericFutureListener<Future<Void>> {

        private static final Recycler<AddToStack> RECYCLER = new Recycler<AddToStack>() {

            @Override
            protected AddToStack newObject(Handle<AddToStack> handle) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };

        private final Recycler.Handle<AddToStack> handle;

        private Queue<RedisCommand<?, ?, ?>> stack;

        private RedisCommand<?, ?, ?> command;

        AddToStack(Recycler.Handle<AddToStack> handle) {
            this.handle = handle;
        }

        @SuppressWarnings("unchecked")
        static AddToStack newInstance(Queue<RedisCommand<?, ?, ?>> stack, RedisCommand<?, ?, ?> command) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        public void operationComplete(Future<Void> future) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void recycle() {
            this.stack = null;
            this.command = null;
            handle.recycle(this);
        }
    }
}
