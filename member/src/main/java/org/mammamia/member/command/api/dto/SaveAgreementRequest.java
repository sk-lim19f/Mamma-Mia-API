package org.mammamia.member.command.api.dto;

import org.mammamia.member.command.domain.service.dto.SaveAgreementInput;
import org.mammamia.member.command.domain.service.dto.SaveAgreementInput.SaveAgreementInputAgreement;
import org.mammamia.member.command.domain.type.AgreementType;

import java.util.List;

public record SaveAgreementRequest(
    Long memberId,
    List<SaveAgreementRequestAgreement> agreements
) {
    public SaveAgreementInput toInput() {
        List<SaveAgreementInputAgreement> saveAgreementInputAgreements = agreements == null
            ? List.of()
            : agreements.stream()
            .map(it -> new SaveAgreementInputAgreement(
                it.type(), it.isAgreed()
            ))
            .toList();

        return new SaveAgreementInput(
            memberId,
            saveAgreementInputAgreements
        );
    }

    public record SaveAgreementRequestAgreement(
        AgreementType type,
        boolean isAgreed
    ) {
    }
}
