package org.mammamia.member.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.auth.domain.service.TokenProvider;
import org.mammamia.auth.domain.service.dto.JwtTokenOutput;
import org.mammamia.member.command.api.dto.SaveAgreementRequest;
import org.mammamia.member.command.api.dto.SaveAgreementResponse;
import org.mammamia.member.command.domain.service.SaveAgreementService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SaveAgreementExecutor {

    private final SaveAgreementService saveAgreementService;
    private final TokenProvider tokenProvider;

    public SaveAgreementResponse execute(SaveAgreementRequest request) {
        saveAgreementService.save(request.toInput());

        var output = new JwtTokenOutput(
            tokenProvider.createAccessToken(request.memberId()),
            tokenProvider.createRefreshToken(request.memberId())
        );

        return SaveAgreementResponse.of(output);
    }
}
