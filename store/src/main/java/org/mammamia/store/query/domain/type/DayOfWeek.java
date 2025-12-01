package org.mammamia.store.query.domain.type;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.mammamia.common.converter.EnumTypeConverter;
import org.mammamia.common.type.EnumType;

@Getter
@AllArgsConstructor
public enum DayOfWeek implements EnumType {
    MONDAY("MONDAY", "월요일"),
    TUESDAY("TUESDAY", "화요일"),
    WEDNESDAY("WEDNESDAY", "수요일"),
    THURSDAY("THURSDAY", "목요일"),
    FRIDAY("FRIDAY", "금요일"),
    SATURDAY("SATURDAY", "토요일"),
    SUNDAY("SUNDAY", "일요일"),
    ;

    private final String code;
    private final String message;

    public static class EntityEnumConverter extends EnumTypeConverter<DayOfWeek> {
        public EntityEnumConverter() {
            super(DayOfWeek.class);
        }
    }
}
