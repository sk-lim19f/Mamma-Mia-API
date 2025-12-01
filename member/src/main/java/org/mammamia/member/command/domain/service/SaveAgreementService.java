package org.mammamia.member.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.NotFoundException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.member.command.domain.entity.Member;
import org.mammamia.member.command.domain.repository.MemberRepository;
import org.mammamia.member.command.domain.service.dto.SaveAgreementInput;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class SaveAgreementService {

    private final MemberRepository memberRepository;
    private final AgreementService agreementService;

    public void save(SaveAgreementInput input) {
        Member member = memberRepository.findById(input.memberId())
            .orElseThrow(() -> new NotFoundException(ErrorCode.MEMBER_NOT_FOUND));

        agreementService.save(member, input.agreements());
    }
}
