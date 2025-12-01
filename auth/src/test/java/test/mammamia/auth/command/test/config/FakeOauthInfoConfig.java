package test.mammamia.auth.command.test.config;

import org.mammamia.auth.query.domain.service.dto.GetOauthMemberInfoOutput;
import org.mammamia.auth.query.infra.service.GetKakaoOauthMemberInfoService;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@TestConfiguration
public class FakeOauthInfoConfig {

    @Bean
    @Primary
    public GetKakaoOauthMemberInfoService fakeGetKakaoOauthMemberInfoService() {
        return new GetKakaoOauthMemberInfoService(null, null) {
            @Override
            public GetOauthMemberInfoOutput get(String idToken) {
                return new GetOauthMemberInfoOutput("kakao-sub-123", "test@test.com");
            }
        };
    }
}
