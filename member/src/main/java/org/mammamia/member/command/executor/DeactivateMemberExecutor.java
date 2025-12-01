package org.mammamia.member.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.domain.service.DeactivateMemberService;
import org.mammamia.member.command.domain.service.LogoutService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DeactivateMemberExecutor {
    private final DeactivateMemberService deactivateMemberService;
    private final LogoutService logoutService;

    public void execute(Long memberId) {
        deactivateMemberService.deactivate(memberId);
        logoutService.logoutAll(memberId);
    }
}
