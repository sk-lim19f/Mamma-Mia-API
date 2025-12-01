package org.mammamia.member.command.domain.service.dto;

public record JoinSocialLoginInput(
    String socialType,
    String code
) {
    public JoinSocialMemberInput toJoinSocialMemberInput(String socialId) {
        return new JoinSocialMemberInput(
            socialId,
            socialType
        );
    }
}
