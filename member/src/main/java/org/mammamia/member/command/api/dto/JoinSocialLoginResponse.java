package org.mammamia.member.command.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import org.mammamia.member.command.domain.service.dto.JoinSocialLoginOutput;

@Builder
@Schema(description = "소셜 로그인 응답 DTO")
public record JoinSocialLoginResponse(
    @Schema(description = "회원 ID")
    Long memberId,
    @Schema(description = "Access Token")
    String accessToken,
    @Schema(description = "Refresh Token")
    String refreshToken,
    @Schema(description = "신규 회원 여부")
    Boolean isNew,
    @Schema(description = "약관 동의 여부")
    Boolean needAdditionalAgreements
) {
    public static JoinSocialLoginResponse of(JoinSocialLoginOutput output) {
        return new JoinSocialLoginResponse(
            output.memberId(),
            output.accessToken(),
            output.refreshToken(),
            output.isNew(),
            output.needAdditionalAgreements()
        );
    }
}
