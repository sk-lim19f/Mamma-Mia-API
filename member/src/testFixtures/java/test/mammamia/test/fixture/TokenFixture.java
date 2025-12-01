package test.mammamia.test.fixture;

import org.mammamia.auth.domain.service.dto.JwtTokenOutput;

public class TokenFixture {

    public static JwtTokenOutput create(
        String accessToken,
        String refreshToken
    ) {
        return new JwtTokenOutput(
            accessToken,
            refreshToken
        );
    }
}
