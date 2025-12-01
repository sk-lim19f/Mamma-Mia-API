package test.mammamia.auth.command.test.config;

import org.mammamia.auth.domain.service.WhiteListTokenService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

import java.time.Instant;

@Configuration
@Profile("test")
public class FakeTokenConfig {

    @Bean
    @Primary
    public WhiteListTokenService testWhiteListTokenService() {
        return new WhiteListTokenService() {
            @Override
            public void save(Long memberId, String token, Instant expiration) {
            }

            @Override
            public void deleteByMemberIdAndToken(Long memberId, String token) {
            }

            @Override
            public void deleteAllByMemberId(Long memberId) {
            }
        };
    }
}
