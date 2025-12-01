package org.mammamia.auth.domain.service;

import java.time.Instant;

public interface WhiteListTokenService {

    void save(Long memberId, String token, Instant expiration);

    void deleteByMemberIdAndToken(Long memberId, String token);

    void deleteAllByMemberId(Long memberId);
}
