package org.mammamia.auth.config;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@ConfigurationProperties("oauth")
public class OauthProperty {
    private KakaoProperty kakao;
    private GoogleProperty google;
    private AppleProperty apple;

    @Getter
    @Setter
    public static class KakaoProperty {
        private String clientId;
        private String jwksUri;
        private String tokenUri;
        private String redirectUri;
        private String issuer;
    }

    @Getter
    @Setter
    public static class GoogleProperty {
        private String aosClientId;
        private String iosClientId;
    }

    @Getter
    @Setter
    public static class AppleProperty {
        private String aosClientId;
        private String iosClientId;
        private String jwksUri;
        private String tokenUri;
        private String issuer;
    }
}
