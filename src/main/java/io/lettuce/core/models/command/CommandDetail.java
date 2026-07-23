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
package io.lettuce.core.models.command;

import io.lettuce.core.AclCategory;
import java.io.Serializable;
import java.util.Set;

/**
 * Domain object describing Redis Command details.
 *
 * @author Mark Paluch
 * @author Mikhael Sokolov
 * @since 3.0
 */
@SuppressWarnings("serial")
public class CommandDetail implements Serializable {

    private String name;

    private int arity;

    private Set<Flag> flags;

    private int firstKeyPosition;

    private int lastKeyPosition;

    private int keyStepCount;

    private Set<AclCategory> aclCategories;

    public CommandDetail() {
    }

    /**
     * Constructs a {@link CommandDetail}
     *
     * @param name name of the command, must not be {@code null}
     * @param arity command arity specification
     * @param flags set of flags, must not be {@code null} but may be empty
     * @param firstKeyPosition position of first key in argument list
     * @param lastKeyPosition position of last key in argument list
     * @param keyStepCount step count for locating repeating keys
     * @deprecated since 6.1
     */
    @Deprecated
    public CommandDetail(String name, int arity, Set<Flag> flags, int firstKeyPosition, int lastKeyPosition, int keyStepCount) {
        this(name, arity, flags, firstKeyPosition, lastKeyPosition, keyStepCount, null);
    }

    /**
     * Constructs a {@link CommandDetail}
     *
     * @param name name of the command, must not be {@code null}
     * @param arity command arity specification
     * @param flags set of flags, must not be {@code null} but may be empty
     * @param firstKeyPosition position of first key in argument list
     * @param lastKeyPosition position of last key in argument list
     * @param keyStepCount step count for locating repeating keys
     * @param aclCategories command ACL details
     * @since 6.1
     */
    public CommandDetail(String name, int arity, Set<Flag> flags, int firstKeyPosition, int lastKeyPosition, int keyStepCount, Set<AclCategory> aclCategories) {
        this.name = name;
        this.arity = arity;
        this.flags = flags;
        this.firstKeyPosition = firstKeyPosition;
        this.lastKeyPosition = lastKeyPosition;
        this.keyStepCount = keyStepCount;
        this.aclCategories = aclCategories;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getArity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<Flag> getFlags() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFirstKeyPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLastKeyPosition() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getKeyStepCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setArity(int arity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFlags(Set<Flag> flags) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirstKeyPosition(int firstKeyPosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLastKeyPosition(int lastKeyPosition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKeyStepCount(int keyStepCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<AclCategory> getAclCategories() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAclCategories(Set<AclCategory> aclCategories) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum Flag {

        /**
         * command may result in modifications.
         */
        WRITE,
        /**
         * command will never modify keys.
         */
        READONLY,
        /**
         * reject command if currently OOM.
         */
        DENYOOM,
        /**
         * server admin command.
         */
        ADMIN,
        /**
         * pubsub-related command.
         */
        PUBSUB,
        /**
         * deny this command from scripts.
         */
        NOSCRIPT,
        /**
         * command has random results, dangerous for scripts.
         */
        RANDOM,
        /**
         * if called from script, sort output.
         */
        SORT_FOR_SCRIPT,
        /**
         * allow command while database is loading.
         */
        LOADING,
        /**
         * allow command while replica has stale data.
         */
        STALE,
        /**
         * do not show this command in MONITOR.
         */
        SKIP_MONITOR,
        /**
         * cluster related - accept even if importing.
         */
        ASKING,
        /**
         * command operates in constant or log(N) time. Used for latency monitoring.
         */
        FAST,
        /**
         * keys have no pre-determined position. You must discover keys yourself.
         */
        MOVABLEKEYS
    }
}
