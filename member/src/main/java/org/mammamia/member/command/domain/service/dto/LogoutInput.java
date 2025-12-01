package org.mammamia.member.command.domain.service.dto;

public record LogoutInput(
    String accessToken,
    String refreshToken
) {
}
