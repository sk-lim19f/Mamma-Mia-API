package org.mammamia.member.command.domain.service.dto;

public record JoinSocialLoginOutput(
    Long memberId,
    String accessToken,
    String refreshToken,
    boolean isNew,
    boolean needAdditionalAgreements
) {
}
