package org.mammamia.store.query.domain.type;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.mammamia.common.converter.EnumTypeConverter;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.common.type.EnumType;

@Getter
@AllArgsConstructor
public enum RankType implements EnumType {
    WEEKLY("WEEKLY", "주간 랭킹"),
    MONTHLY("MONTHLY", "월간 랭킹"),
    ;

    private final String code;
    private final String message;

    public static RankType fromCode(String code) {
        return switch (code.toUpperCase()) {
            case "WEEKLY" -> WEEKLY;
            case "MONTHLY" -> MONTHLY;
            default -> throw new BadRequestException(ErrorCode.INVALID_RANK_TYPE);
        };
    }

    public static class EntityEnumConverter extends EnumTypeConverter<RankType> {
        public EntityEnumConverter() {
            super(RankType.class);
        }
    }
}
