package org.mammamia.auth.domain.service;

public interface TokenProvider {
    String createAccessToken(Long memberId);

    String createRefreshToken(Long memberId);
}
