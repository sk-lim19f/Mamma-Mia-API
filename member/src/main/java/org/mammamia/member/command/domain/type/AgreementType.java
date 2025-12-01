package org.mammamia.member.command.domain.type;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.mammamia.common.converter.EnumTypeConverter;
import org.mammamia.common.type.EnumType;

@Getter
@AllArgsConstructor
public enum AgreementType implements EnumType {

    TERMS_OF_SERVICE("TERMS_OF_SERVICE", "서비스 이용약관", true),
    PRIVACY_POLICY("PRIVACY_POLICY", "개인정보 처리방침", true),
    LOCATION_SERVICE("LOCATION_SERVICE", "위치정보 처리방침", true),
    ;

    private final String code;
    private final String message;
    private final boolean required;

    public static class EntityEnumConverter extends EnumTypeConverter<AgreementType> {
        public EntityEnumConverter() {
            super(AgreementType.class);
        }
    }
}
