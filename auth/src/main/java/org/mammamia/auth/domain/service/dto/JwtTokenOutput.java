package org.mammamia.auth.domain.service.dto;

public record JwtTokenOutput(
    String accessToken,
    String refreshToken
) {
}
