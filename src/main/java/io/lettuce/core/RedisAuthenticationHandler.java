/*
 * Copyright 2024, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core;

import io.lettuce.core.api.async.RedisAsyncCommands;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.event.connection.ReauthenticationEvent;
import io.lettuce.core.event.connection.ReauthenticationFailedEvent;
import io.lettuce.core.internal.LettuceAssert;
import io.lettuce.core.output.StatusOutput;
import io.lettuce.core.protocol.AsyncCommand;
import io.lettuce.core.protocol.Command;
import io.lettuce.core.protocol.CommandArgs;
import io.lettuce.core.protocol.CommandExpiryWriter;
import io.lettuce.core.protocol.CompleteableCommand;
import io.lettuce.core.protocol.Endpoint;
import io.lettuce.core.protocol.ProtocolVersion;
import io.lettuce.core.protocol.RedisCommand;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import reactor.core.Disposable;
import reactor.core.publisher.Flux;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import static io.lettuce.core.protocol.CommandType.AUTH;
import static io.lettuce.core.protocol.CommandType.DISCARD;
import static io.lettuce.core.protocol.CommandType.EXEC;
import static io.lettuce.core.protocol.CommandType.MULTI;

/**
 * Redis authentication handler. Internally used to authenticate a Redis connection. This class is part of the internal API.
 *
 * @author Ivo Gaydazhiev
 * @since 6.6.0
 */
public class RedisAuthenticationHandler<K, V> {

    private static final InternalLogger log = InternalLoggerFactory.getInstance(RedisAuthenticationHandler.class);

    private final StatefulRedisConnectionImpl<K, V> connection;

    private final RedisCredentialsProvider credentialsProvider;

    private final AtomicReference<Disposable> credentialsSubscription = new AtomicReference<>();

    private final Boolean isPubSubConnection;

    private final AtomicReference<RedisCredentials> credentialsRef = new AtomicReference<>();

    private final ReentrantLock reAuthSafety = new ReentrantLock();

    private final AtomicBoolean inTransaction = new AtomicBoolean(false);

    /**
     * Creates a new {@link RedisAuthenticationHandler}.
     *
     * @param connection the connection to authenticate
     * @param credentialsProvider the implementation of {@link RedisCredentialsProvider} to use
     * @param isPubSubConnection {@code true} if the connection is a pub/sub connection
     */
    public RedisAuthenticationHandler(StatefulRedisConnectionImpl<K, V> connection, RedisCredentialsProvider credentialsProvider, Boolean isPubSubConnection) {
        this.connection = connection;
        this.credentialsProvider = credentialsProvider;
        this.isPubSubConnection = isPubSubConnection;
    }

    public static <K, V> RedisAuthenticationHandler<K, V> createHandler(StatefulRedisConnectionImpl<K, V> connection, RedisCredentialsProvider credentialsProvider, Boolean isPubSubConnection, ClientOptions options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <K, V> RedisAuthenticationHandler<K, V> createDefaultAuthenticationHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void subscribe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unsubscribe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void complete() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onNext(RedisCredentials credentials) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onError(Throwable e) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void reauthenticate(RedisCredentials credentials) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isSupportedConnection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isSupported(ClientOptions clientOptions) {
        LettuceAssert.notNull(clientOptions, "ClientOptions must not be null");
        switch(clientOptions.getReauthenticateBehaviour()) {
            case ON_NEW_CREDENTIALS:
                return true;
            case DEFAULT:
            default:
                return false;
        }
    }

    protected void postProcess(RedisCommand<K, V, ?> toSend) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void postProcess(Collection<? extends RedisCommand<K, V, ?>> dispatched) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void startTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void endTransaction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCredentials(RedisCredentials credentials) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void dispatchAuth(RedisCredentials credentials) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private AsyncCommand<K, V, String> authCommand(RedisCredentials credentials) {
        RedisCodec<K, V> codec = connection.getCodec();
        CommandArgs<K, V> args = new CommandArgs<>(codec);
        if (credentials.getUsername() != null) {
            args.add(credentials.getUsername()).add(credentials.getPassword());
        } else {
            args.add(credentials.getPassword());
        }
        return new AsyncCommand<>(new Command<>(AUTH, new StatusOutput<>(codec), args));
    }

    private void publishReauthEvent() {
        connection.getResources().eventBus().publish(new ReauthenticationEvent(getEpid()));
    }

    private void publishReauthFailedEvent(Throwable throwable) {
        connection.getResources().eventBus().publish(new ReauthenticationFailedEvent(getEpid(), throwable));
    }

    private String getEpid() {
        RedisChannelWriter writer = connection.getChannelWriter();
        while (!(writer instanceof Endpoint)) {
            if (writer instanceof CommandListenerWriter) {
                writer = ((CommandListenerWriter) writer).getDelegate();
                continue;
            }
            if (writer instanceof CommandExpiryWriter) {
                writer = ((CommandExpiryWriter) writer).getDelegate();
                continue;
            }
            return null;
        }
        return ((Endpoint) writer).getId();
    }

    private static final class DisabledAuthenticationHandler<K, V> extends RedisAuthenticationHandler<K, V> {

        public DisabledAuthenticationHandler(StatefulRedisConnectionImpl<K, V> connection, RedisCredentialsProvider credentialsProvider, Boolean isPubSubConnection) {
            super(null, null, null);
        }

        public DisabledAuthenticationHandler() {
            super(null, null, null);
        }

        @Override
        protected void postProcess(RedisCommand<K, V, ?> toSend) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void postProcess(Collection<? extends RedisCommand<K, V, ?>> dispatched) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void startTransaction() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void endTransaction() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setCredentials(RedisCredentials credentials) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void unsubscribe() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void subscribe() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
