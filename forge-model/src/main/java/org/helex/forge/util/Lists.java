package org.helex.forge.util;

import java.util.ArrayList;
import java.util.List;

/**
 * Null-safe chainable list-append helper.
 *
 * <p>Every hand-written datatype and resource that exposes an {@code addX} helper for a list field delegates to
 * {@link #add(List, Object)}. The helper creates a new {@link ArrayList} when the supplied list
 * is {@code null} and silently ignores {@code null} items so callers can chain freely.
 */
public final class Lists {

    private Lists() {}

    public static <T> List<T> add(List<T> list, T item) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (item != null) {
            list.add(item);
        }
        return list;
    }
}
