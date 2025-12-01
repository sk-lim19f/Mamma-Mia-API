package org.mammamia.member.command.domain.service.dto;

import org.mammamia.member.command.domain.type.AgreementType;

import java.util.List;

public record SaveAgreementInput(
    Long memberId,
    List<SaveAgreementInputAgreement> agreements
) {
    public record SaveAgreementInputAgreement(
        AgreementType type,
        boolean isAgreed
    ) {
    }
}
