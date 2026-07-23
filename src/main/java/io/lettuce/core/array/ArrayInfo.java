/*
 * Copyright 2025, Redis Ltd. and Contributors
 * All rights reserved.
 *
 * Licensed under the MIT License.
 */
package io.lettuce.core.array;

import java.util.Collections;
import java.util.Map;
import io.lettuce.core.annotations.Experimental;

/**
 * Immutable representation of metadata about a Redis array, returned by the {@code ARINFO} command.
 * <p>
 * Known fields are available via typed getters. The raw server map is accessible via {@link #getInfo()} so callers can read
 * fields added in future server versions without requiring a client release.
 *
 * @author Aleksandar Todorov
 * @since 7.6
 * @see <a href="https://redis.io/docs/latest/commands/arinfo/">Redis Documentation: ARINFO</a>
 */
@Experimental
public class ArrayInfo {

    public static final String COUNT = "count";

    public static final String LEN = "len";

    public static final String NEXT_INSERT_INDEX = "next-insert-index";

    public static final String SLICES = "slices";

    public static final String DIRECTORY_SIZE = "directory-size";

    public static final String SUPER_DIR_ENTRIES = "super-dir-entries";

    public static final String SLICE_SIZE = "slice-size";

    private final Long count;

    private final Long len;

    private final Long nextInsertIndex;

    private final Long slices;

    private final Long directorySize;

    private final Long superDirEntries;

    private final Long sliceSize;

    private final Map<String, Object> info;

    /**
     * Creates a new {@link ArrayInfo} from the raw server response map.
     *
     * @param map the raw key-value pairs from the ARINFO response.
     */
    public ArrayInfo(Map<String, Object> map) {
        this.info = Collections.unmodifiableMap(map);
        this.count = parseLong(map.get(COUNT));
        this.len = parseLong(map.get(LEN));
        this.nextInsertIndex = parseLong(map.get(NEXT_INSERT_INDEX));
        this.slices = parseLong(map.get(SLICES));
        this.directorySize = parseLong(map.get(DIRECTORY_SIZE));
        this.superDirEntries = parseLong(map.get(SUPER_DIR_ENTRIES));
        this.sliceSize = parseLong(map.get(SLICE_SIZE));
    }

    public Map<String, Object> getInfo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getLen() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getNextInsertIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getSlices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getDirectorySize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getSuperDirEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Long getSliceSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Long parseLong(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
