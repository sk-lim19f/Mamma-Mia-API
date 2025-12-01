package org.mammamia.member.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.domain.entity.Member;
import org.mammamia.member.command.domain.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class DeactivateMemberService {
    private final MemberRepository memberRepository;

    public void deactivate(Long memberId) {
        Member member = memberRepository.retrieveById(memberId);
        member.deactivate();
    }
}
