package org.mammamia.auth.config;

import lombok.RequiredArgsConstructor;
import org.mammamia.auth.infra.JwtKeyHolder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;

@Configuration
@RequiredArgsConstructor
public class JwtDecoderConfig {

    private final JwtKeyHolder jwtKeyHolder;

    @Bean
    JwtDecoder jwtDecoder() {
        return NimbusJwtDecoder
            .withSecretKey(jwtKeyHolder.key())
            .macAlgorithm(MacAlgorithm.HS256)
            .build();
    }
}
