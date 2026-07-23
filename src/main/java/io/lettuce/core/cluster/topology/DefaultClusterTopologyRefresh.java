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
package io.lettuce.core.cluster.topology;

import java.io.IOException;
import java.net.SocketAddress;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeSet;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import io.lettuce.core.ConnectionFuture;
import io.lettuce.core.RedisConnectionException;
import io.lettuce.core.RedisException;
import io.lettuce.core.RedisURI;
import io.lettuce.core.api.StatefulConnection;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.cluster.models.partitions.Partitions;
import io.lettuce.core.cluster.models.partitions.RedisClusterNode;
import io.lettuce.core.codec.StringCodec;
import io.lettuce.core.internal.ExceptionFactory;
import io.lettuce.core.internal.Exceptions;
import io.lettuce.core.internal.Futures;
import io.lettuce.core.internal.LettuceStrings;
import io.lettuce.core.resource.ClientResources;
import io.netty.util.Timeout;
import io.netty.util.concurrent.EventExecutorGroup;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/**
 * Utility to refresh the cluster topology view based on {@link Partitions}.
 *
 * @author Mark Paluch
 */
class DefaultClusterTopologyRefresh implements ClusterTopologyRefresh {

    private static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultClusterTopologyRefresh.class);

    private final NodeConnectionFactory nodeConnectionFactory;

    private final ClientResources clientResources;

    public DefaultClusterTopologyRefresh(NodeConnectionFactory nodeConnectionFactory, ClientResources clientResources) {
        this.nodeConnectionFactory = nodeConnectionFactory;
        this.clientResources = clientResources;
    }

    @Override
    public CompletionStage<Map<RedisURI, Partitions>> loadViews(Iterable<RedisURI> seed, Duration connectTimeout, boolean discovery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Exception tryFail(Requests requestedTopology, ConnectionTracker tracker, Iterable<RedisURI> seed) {
        Map<RedisURI, String> failures = new LinkedHashMap<>();
        CannotRetrieveClusterPartitions exception = new CannotRetrieveClusterPartitions(seed, failures);
        for (RedisURI node : requestedTopology.nodes()) {
            TimedAsyncCommand<String, String, String> request = requestedTopology.getRequest(node);
            if (request == null || !request.isCompletedExceptionally()) {
                continue;
            }
            Throwable cause = getException(request);
            if (cause != null) {
                failures.put(node, getExceptionDetail(cause));
                exception.addSuppressed(cause);
            }
        }
        for (Map.Entry<RedisURI, CompletableFuture<StatefulRedisConnection<String, String>>> entry : tracker.connections.entrySet()) {
            CompletableFuture<StatefulRedisConnection<String, String>> future = entry.getValue();
            if (!future.isDone() || !future.isCompletedExceptionally()) {
                continue;
            }
            try {
                future.join();
            } catch (CompletionException e) {
                Throwable cause = e.getCause();
                if (cause != null) {
                    failures.put(entry.getKey(), getExceptionDetail(cause));
                    exception.addSuppressed(cause);
                }
            }
        }
        return exception;
    }

    private static String getExceptionDetail(Throwable exception) {
        if (exception instanceof RedisConnectionException && exception.getCause() instanceof IOException) {
            exception = exception.getCause();
        }
        return LettuceStrings.isNotEmpty(exception.getMessage()) ? exception.getMessage() : exception.toString();
    }

    private Set<RedisURI> toSet(Iterable<RedisURI> seed) {
        return StreamSupport.stream(seed.spliterator(), false).collect(Collectors.toCollection(HashSet::new));
    }

    NodeTopologyViews getNodeSpecificViews(Requests requestedTopology, Requests requestedInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean validNode(RedisClusterNode redisClusterNode) {
        if (redisClusterNode.is(RedisClusterNode.NodeFlag.NOADDR)) {
            return false;
        }
        if (redisClusterNode.getUri() == null || redisClusterNode.getUri().getPort() == 0 || LettuceStrings.isEmpty(redisClusterNode.getUri().getHost())) {
            return false;
        }
        return true;
    }

    /*
     * Open connections where an address can be resolved.
     */
    private void openConnections(ConnectionTracker tracker, Iterable<RedisURI> redisURIs, long timeout, TimeUnit timeUnit) {
        for (RedisURI redisURI : redisURIs) {
            CompletableFuture<StatefulRedisConnection<String, String>> sync = new CompletableFuture<>();
            try {
                if (redisURI.getHost() == null || tracker.contains(redisURI) || !isEventLoopActive()) {
                    continue;
                }
                SocketAddress socketAddress = clientResources.socketAddressResolver().resolve(redisURI);
                ConnectionFuture<StatefulRedisConnection<String, String>> connectionFuture = nodeConnectionFactory.connectToNodeAsync(StringCodec.UTF8, socketAddress);
                // Note: timeout skew due to potential socket address resolution and connection work possible.
                Timeout cancelTimeout = clientResources.timer().newTimeout(it -> {
                    String message = String.format("Unable to connect to [%s]: Timeout after %s", socketAddress, ExceptionFactory.formatTimeout(Duration.ofNanos(timeUnit.toNanos(timeout))));
                    sync.completeExceptionally(new RedisConnectionException(message));
                }, timeout, timeUnit);
                connectionFuture.whenComplete((connection, throwable) -> {
                    cancelTimeout.cancel();
                    if (throwable != null) {
                        Throwable throwableToUse = Exceptions.unwrap(throwable);
                        String message = String.format("Unable to connect to [%s]: %s", socketAddress, throwableToUse.getMessage() != null ? throwableToUse.getMessage() : throwableToUse.toString());
                        if (throwableToUse instanceof RedisConnectionException || throwableToUse instanceof IOException) {
                            if (logger.isDebugEnabled()) {
                                logger.debug(message, throwableToUse);
                            } else {
                                logger.warn(message);
                            }
                        } else {
                            logger.warn(message, throwableToUse);
                        }
                        sync.completeExceptionally(new RedisConnectionException(message, throwableToUse));
                    } else {
                        connection.async().clientSetname("lettuce#ClusterTopologyRefresh");
                        // avoid leaking resources
                        if (!sync.complete(connection)) {
                            connection.close();
                        }
                    }
                });
                tracker.addConnection(redisURI, sync);
            } catch (RuntimeException e) {
                String message = String.format("Unable to connect to [%s]", redisURI);
                logger.warn(message, e);
                sync.completeExceptionally(new RedisConnectionException(message, e));
                tracker.addConnection(redisURI, sync);
            }
        }
    }

    private boolean isEventLoopActive() {
        EventExecutorGroup eventExecutors = clientResources.eventExecutorGroup();
        return !eventExecutors.isShuttingDown();
    }

    private static Set<RedisURI> difference(Set<RedisURI> allKnown, Set<RedisURI> seed) {
        Set<RedisURI> result = new TreeSet<>(TopologyComparators.RedisURIComparator.INSTANCE);
        for (RedisURI e : allKnown) {
            if (!seed.contains(e)) {
                result.add(e);
            }
        }
        return result;
    }

    private static long getCommandTimeoutNs(Iterable<RedisURI> redisURIs) {
        RedisURI redisURI = redisURIs.iterator().next();
        return redisURI.getTimeout().toNanos();
    }

    /**
     * Retrieve the exception from a {@link Future}.
     *
     * @param future
     * @return
     */
    private static Throwable getException(Future<?> future) {
        try {
            future.get();
        } catch (Exception e) {
            return Exceptions.bubble(e);
        }
        return null;
    }

    static class ConnectionTracker {

        private final Map<RedisURI, CompletableFuture<StatefulRedisConnection<String, String>>> connections = new LinkedHashMap<>();

        public void addConnection(RedisURI uri, CompletableFuture<StatefulRedisConnection<String, String>> future) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("rawtypes")
        public CompletableFuture<Void> close() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean contains(RedisURI uri) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public <T> CompletableFuture<T> whenComplete(Function<? super Map<RedisURI, StatefulRedisConnection<String, String>>, ? extends T> mappingFunction) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected Map<RedisURI, StatefulRedisConnection<String, String>> collectConnections() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @SuppressWarnings("serial")
    static class CannotRetrieveClusterPartitions extends RedisException {

        private final Map<RedisURI, String> failure;

        public CannotRetrieveClusterPartitions(Iterable<RedisURI> seedNodes, Map<RedisURI, String> failure) {
            super(String.format("Cannot retrieve cluster partitions from %s", seedNodes));
            this.failure = failure;
        }

        @Override
        public String getMessage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Throwable fillInStackTrace() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
