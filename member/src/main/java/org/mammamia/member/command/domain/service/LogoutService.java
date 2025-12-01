package org.mammamia.member.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.auth.domain.service.WhiteListTokenService;
import org.mammamia.member.command.domain.service.dto.LogoutInput;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LogoutService {

    private final WhiteListTokenService whitelistAccessTokenService;
    private final WhiteListTokenService whitelistRefreshTokenService;

    public void logout(Long memberId, LogoutInput input) {
        whitelistAccessTokenService.deleteByMemberIdAndToken(memberId, input.accessToken());
        whitelistRefreshTokenService.deleteByMemberIdAndToken(memberId, input.refreshToken());
    }

    public void logoutAll(Long memberId) {
        whitelistAccessTokenService.deleteAllByMemberId(memberId);
    }
}
