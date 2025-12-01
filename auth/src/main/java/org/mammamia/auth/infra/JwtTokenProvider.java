package org.mammamia.auth.infra;

import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.mammamia.auth.domain.service.TokenProvider;
import org.mammamia.auth.domain.service.WhiteListTokenService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtTokenProvider implements TokenProvider {

    private final JwtKeyHolder jwtKeyHolder;

    private final WhiteListTokenService whitelistAccessTokenService;
    private final WhiteListTokenService whitelistRefreshTokenService;
    @Value("${security.jwt.access-token-expiration-minutes}")
    private long accessTokenExpirationMinutes;
    @Value("${security.jwt.refresh-token-expiration-minutes}")
    private long refreshTokenExpirationMinutes;

    @Override
    public String createAccessToken(Long memberId) {
        Instant now = Instant.now();
        Instant validity = now.plus(accessTokenExpirationMinutes, ChronoUnit.MINUTES);

        String accessToken = Jwts.builder()
            .subject(memberId.toString())
            .issuedAt(Date.from(now))
            .expiration(Date.from(validity))
            .signWith(jwtKeyHolder.key(), Jwts.SIG.HS256)
            .compact();

        whitelistAccessTokenService.save(memberId, accessToken, validity);

        return accessToken;
    }

    @Override
    public String createRefreshToken(Long memberId) {
        Instant now = Instant.now();
        Instant validity = now.plus(refreshTokenExpirationMinutes, ChronoUnit.MINUTES);

        String refreshToken = Jwts.builder()
            .subject(memberId.toString())
            .issuedAt(Date.from(now))
            .expiration(Date.from(validity))
            .signWith(jwtKeyHolder.key(), Jwts.SIG.HS256)
            .compact();

        whitelistRefreshTokenService.save(memberId, refreshToken, validity);

        return refreshToken;
    }
}
