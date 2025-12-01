package org.mammamia.auth.client;

import org.mammamia.auth.client.dto.PublicKeyResponses;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "kakao-oidc-client", url = "${oauth.kakao.jwks-uri}")
public interface KakaoOidcClient {

    @GetMapping
    PublicKeyResponses getPublicKeys();
}
