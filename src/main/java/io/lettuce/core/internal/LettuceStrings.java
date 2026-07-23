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
package io.lettuce.core.internal;

import java.util.Collection;
import java.util.Iterator;

/**
 * Helper for {@link String} checks. This class is part of the internal API and may change without further notice.
 *
 * @author Mark Paluch
 * @since 3.0
 */
public class LettuceStrings {

    /**
     * Utility constructor.
     */
    private LettuceStrings() {
    }

    public static boolean isEmpty(String cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isEmpty(CharSequence cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNotEmpty(String cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNotEmpty(CharSequence cs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String string(double n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double toDouble(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String arrayToDelimitedString(Object[] arr, String delim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String collectionToDelimitedString(Collection<?> coll, String delim, String prefix, String suffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static char[] toCharArray(CharSequence seq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
