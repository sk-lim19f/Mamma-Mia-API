package org.mammamia.member.command.domain.type;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.mammamia.common.converter.EnumTypeConverter;
import org.mammamia.common.type.EnumType;

@Getter
@AllArgsConstructor
public enum MemberStatus implements EnumType {
    ACTIVE("ACTIVE", "활성"),
    INACTIVE("INACTIVE", "비활성");

    private final String code;
    private final String message;

    public static class EntityEnumConverter extends EnumTypeConverter<MemberStatus> {
        public EntityEnumConverter() {
            super(MemberStatus.class);
        }
    }
}
