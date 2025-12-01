package org.mammamia.member.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.api.dto.LogoutRequest;
import org.mammamia.member.command.domain.service.LogoutService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LogoutExecutor {

    private final LogoutService logoutService;

    public void execute(Long memberId, LogoutRequest request) {
        logoutService.logout(memberId, request.toInput());
    }
}
