package org.mammamia.member.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.member.command.domain.repository.MemberRepository;
import org.mammamia.member.command.domain.service.dto.JoinSocialMemberInput;
import org.mammamia.member.command.domain.type.MemberStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class JoinSocialMemberValidateService {

    private final MemberRepository memberRepository;

    public void validate(JoinSocialMemberInput input) {
        memberRepository.findBySocialIdAndSocialType(input.socialId(), input.socialType())
            .ifPresent(member -> {
                if (member.getStatus() == MemberStatus.INACTIVE && member.getUpdatedAt()
                    .isAfter(LocalDateTime.now().minusDays(7))) {
                    throw new BadRequestException(ErrorCode.REJOIN_RESTRICTED);
                }
            });
    }
}
