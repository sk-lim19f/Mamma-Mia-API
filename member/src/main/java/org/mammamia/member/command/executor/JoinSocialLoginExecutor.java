package org.mammamia.member.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.api.dto.JoinSocialLoginRequest;
import org.mammamia.member.command.api.dto.JoinSocialLoginResponse;
import org.mammamia.member.command.domain.service.JoinSocialLoginService;
import org.mammamia.member.command.domain.service.dto.JoinSocialLoginOutput;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class JoinSocialLoginExecutor {

    private final JoinSocialLoginService joinSocialLoginService;

    public JoinSocialLoginResponse execute(JoinSocialLoginRequest request, String origin) {
        JoinSocialLoginOutput output = joinSocialLoginService.join(request.toInput(), origin);
        return JoinSocialLoginResponse.of(output);
    }
}
