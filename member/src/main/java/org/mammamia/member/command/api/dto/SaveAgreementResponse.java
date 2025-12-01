package org.mammamia.member.command.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.auth.domain.service.dto.JwtTokenOutput;

public record SaveAgreementResponse(
    @Schema(description = "Access Token")
    String accessToken,
    @Schema(description = "Refresh Token")
    String refreshToken
) {
    public static SaveAgreementResponse of(JwtTokenOutput output) {
        return new SaveAgreementResponse(
            output.accessToken(),
            output.refreshToken()
        );
    }
}
