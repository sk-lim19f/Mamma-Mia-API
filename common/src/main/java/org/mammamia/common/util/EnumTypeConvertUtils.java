package org.mammamia.common.util;

import java.util.EnumSet;

import org.apache.commons.lang3.StringUtils;
import org.mammamia.common.type.EnumType;

public class EnumTypeConvertUtils {
    public static <E extends Enum<E> & EnumType> E ofCode(Class<E> enumClass, String code) {
        if (StringUtils.isBlank(code)) {
            return null;
        }

        return EnumSet.allOf(enumClass).stream()
                      .filter(o -> StringUtils.equals(o.getCode(), code))
                      .findAny()
                      .orElseThrow(() -> new IllegalArgumentException("Enum not found. Enum: " + enumClass.getName() + ", code: " + code));
    }

    public static <E extends Enum<E> & EnumType> String toCode(E enumValue) {
        if (enumValue == null) {
            return null;
        }

        return enumValue.getCode();
    }
}
