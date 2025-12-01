package test.mammamia.test.factory;

import lombok.RequiredArgsConstructor;
import org.mammamia.auth.domain.service.TokenProvider;
import org.mammamia.auth.domain.service.dto.JwtTokenOutput;
import org.springframework.stereotype.Component;
import test.mammamia.test.fixture.TokenFixture;

@Component
@RequiredArgsConstructor
public class TokenFactory {

    private final TokenProvider tokenProvider;

    public JwtTokenOutput get(Long memberId) {
        return TokenFixture.create(
            tokenProvider.createAccessToken(memberId),
            tokenProvider.createRefreshToken(memberId)
        );
    }
}
