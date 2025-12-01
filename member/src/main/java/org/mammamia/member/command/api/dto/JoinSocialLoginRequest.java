package org.mammamia.member.command.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.member.command.domain.service.dto.JoinSocialLoginInput;

@Schema(description = "소셜 로그인 요청 DTO")
public record JoinSocialLoginRequest(
    @Schema(description = "소셜 프로바이더", example = "KAKAO")
    String socialType,
    @Schema(description = "인증 코드", example = "authorization_code")
    String code
) {
    public JoinSocialLoginInput toInput() {
        return new JoinSocialLoginInput(
            socialType,
            code
        );
    }
}
