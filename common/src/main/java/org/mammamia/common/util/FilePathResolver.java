package org.mammamia.common.util;

import java.time.LocalDateTime;

public class FilePathResolver {

    public static String resolve() {
        LocalDateTime now = LocalDateTime.now();
        return now.getYear()
            + "/" + now.getMonthValue()
            + "/" + now.getDayOfMonth()
            + "/" + now.getHour();
    }

    public static String resolve(String prefix) {
        return prefix + "/" + resolve();
    }
}
