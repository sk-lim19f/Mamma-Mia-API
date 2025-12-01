package org.mammamia.member.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.domain.entity.Member;
import org.mammamia.member.command.domain.repository.MemberRepository;
import org.mammamia.member.command.domain.service.dto.JoinSocialMemberInput;
import org.mammamia.member.command.domain.service.dto.JoinSocialMemberOutput;
import org.mammamia.member.query.domain.service.NicknameGenerateService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class JoinSocialMemberService {

    private final MemberRepository memberRepository;
    private final NicknameGenerateService nicknameGenerateService;

    public JoinSocialMemberOutput join(JoinSocialMemberInput input) {
        return memberRepository.findBySocialId(input.socialId())
            .map(this::login)
            .orElseGet(() -> signup(input));
    }

    private JoinSocialMemberOutput login(Member member) {
        return new JoinSocialMemberOutput(member.getId(), false);
    }

    private JoinSocialMemberOutput signup(JoinSocialMemberInput input) {
        String userId = UUID.randomUUID().toString().substring(0, 12);
        String nickname = nicknameGenerateService.generate() + UUID.randomUUID().toString().substring(0, 4);

        Member saved = memberRepository.save(
            Member.of(userId, nickname, null, input.socialId(), input.socialType())
        );

        return new JoinSocialMemberOutput(saved.getId(), true);
    }
}
