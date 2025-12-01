package org.mammamia.member.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.domain.entity.Agreement;
import org.mammamia.member.command.domain.entity.Member;
import org.mammamia.member.command.domain.repository.AgreementRepository;
import org.mammamia.member.command.domain.service.dto.SaveAgreementInput.SaveAgreementInputAgreement;
import org.mammamia.member.command.domain.type.AgreementType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AgreementService {

    private final AgreementRepository agreementRepository;

    public boolean check(Long memberId) {
        List<Agreement> agreements = agreementRepository.findByMemberId(memberId);

        Map<AgreementType, Boolean> agreedMap = agreements.stream()
            .collect(Collectors.toMap(
                Agreement::getType,
                Agreement::isAgreed,
                (existing, duplicate) -> duplicate
            ));

        return Arrays.stream(AgreementType.values())
            .filter(AgreementType::isRequired)
            .allMatch(type -> Boolean.TRUE.equals(agreedMap.get(type)));
    }

    public void save(Member member, List<SaveAgreementInputAgreement> inputs) {
        inputs.stream()
            .filter(SaveAgreementInputAgreement::isAgreed)
            .forEach(it -> member.agreeByType(it.type()));
    }
}
