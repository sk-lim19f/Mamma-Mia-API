package org.mammamia.store.query.domain.type;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.mammamia.common.converter.EnumTypeConverter;
import org.mammamia.common.type.EnumType;

@Getter
@AllArgsConstructor
public enum PriceRange implements EnumType {
    WON_1("T1", "1만원 대"),
    WON_2("T2", "2만원 대"),
    WON_3("T3", "3만원 대"),
    ;

    private final String code;
    private final String message;

    public static class EntityEnumConverter extends EnumTypeConverter<PriceRange> {
        public EntityEnumConverter() {
            super(PriceRange.class);
        }
    }
}
