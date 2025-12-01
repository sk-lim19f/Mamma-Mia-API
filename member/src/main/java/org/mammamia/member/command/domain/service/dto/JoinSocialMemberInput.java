package org.mammamia.member.command.domain.service.dto;

public record JoinSocialMemberInput(
    String socialId,
    String socialType
) {
}
