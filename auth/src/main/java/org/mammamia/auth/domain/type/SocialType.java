package org.mammamia.auth.domain.type;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum SocialType {
    KAKAO("KAKAO", "카카오"),
    ;

    private final String code;
    private final String description;

    public static SocialType from(String code) {
        return Arrays.stream(SocialType.values())
                     .filter(type -> type.code.equals(code))
                     .findFirst()
                     .orElseThrow(() -> new BadRequestException(ErrorCode.INVALID_SOCIAL_TYPE));
    }
}
