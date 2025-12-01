package org.mammamia.member.command.domain.service.dto;

public record JoinSocialMemberOutput(
    Long memberId,
    Boolean isNew
) {
}
