package org.mammamia.member.command.domain.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.domain.entity.Member;
import org.mammamia.member.command.domain.repository.MemberRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class RegisterNicknameService {

    private final MemberRepository memberRepository;

    public void update(Long memberId, String nickname) {
        Member member = memberRepository.retrieveById(memberId);

        member.updateNickname(nickname);
    }
}
