package org.mammamia.common.util;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;

@UtilityClass
public final class CursorPagingUtil {

    public static <T, C> Slice<C, T> toSlice(
        List<T> itemsSizePlusOne,
        int size,
        Function<T, C> cursorExtractor
    ) {
        Objects.requireNonNull(itemsSizePlusOne, "itemsSizePlusOne");
        if (size <= 0) throw new IllegalArgumentException("size must be > 0");

        boolean hasNext = itemsSizePlusOne.size() > size;
        List<T> pageItems = hasNext
            ? itemsSizePlusOne.subList(0, size)
            : itemsSizePlusOne;

        C nextCursor = null;
        if (!pageItems.isEmpty()) {
            T last = pageItems.getLast();
            nextCursor = cursorExtractor.apply(last);
        }

        return new Slice<>(List.copyOf(pageItems), hasNext, nextCursor);
    }

    @Getter
    @RequiredArgsConstructor
    public static class Slice<C, T> {
        private final List<T> items;
        private final boolean hasNext;
        private final C nextCursor;
    }
}
