package test.mammamia.auth.command.test.config;

import org.mammamia.auth.client.KakaoAuthClient;
import org.mammamia.auth.client.dto.KakaoTokenResponse;
import org.mammamia.auth.query.domain.service.dto.GetOauthMemberInfoOutput;
import org.mammamia.auth.query.infra.service.GetKakaoOauthMemberInfoService;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@Primary
@TestConfiguration
public class FakeAuthConfig {
    @Bean
    public KakaoAuthClient fakeKakaoAuthClient() {
        return (grantType, clientId, redirectUri, code) -> {
            if ("invalid_code".equals(code)) {
                throw new RuntimeException("Invalid Code from Kakao");
            }
            return new KakaoTokenResponse("Bearer", "fake_access_token", "fake_id_token", 3600, "fake_refresh_token", 7200, "scope");
        };
    }

    @Bean
    public GetKakaoOauthMemberInfoService fakeGetKakaoOauthMemberInfoService() {
        return new GetKakaoOauthMemberInfoService(null, null) {
            @Override
            public GetOauthMemberInfoOutput get(String idToken) {
                if ("fake_id_token".equals(idToken)) {
                    return new GetOauthMemberInfoOutput("test-social-id-123", null);
                }
                return new GetOauthMemberInfoOutput("kakao-sub-123", "test@test.com");
            }
        };
    }
}
