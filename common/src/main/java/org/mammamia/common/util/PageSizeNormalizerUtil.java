package org.mammamia.common.util;

import lombok.experimental.UtilityClass;

@UtilityClass
public class PageSizeNormalizerUtil {

    private static final int DEFAULT_SIZE = 20;
    private static final int MAX_SIZE = 100;

    public int normalize(Integer size) {
        if (size == null || size <= 0) return DEFAULT_SIZE;
        return Math.min(size, MAX_SIZE);
    }
}
