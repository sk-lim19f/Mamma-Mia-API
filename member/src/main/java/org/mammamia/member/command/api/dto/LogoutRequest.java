package org.mammamia.member.command.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.member.command.domain.service.dto.LogoutInput;

@Schema(description = "로그아웃")
public record LogoutRequest(
    String accessToken,
    String refreshToken
) {
    public LogoutInput toInput() {
        return new LogoutInput(
            accessToken,
            refreshToken
        );
    }
}
