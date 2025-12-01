package org.mammamia.auth.infra.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.auth.domain.type.SocialType;
import org.mammamia.auth.query.domain.service.GetOauthMemberInfoService;
import org.mammamia.auth.query.domain.service.dto.GetOauthMemberInfoOutput;
import org.mammamia.auth.query.infra.service.GetKakaoOauthMemberInfoService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DefaultOauthMemberInfoService implements GetOauthMemberInfoService {

    private final GetKakaoOauthMemberInfoService getKakaoOauthMemberInfoService;

    @Override
    public GetOauthMemberInfoOutput get(String idToken, SocialType socialType) {
        return switch (socialType) {
            case KAKAO -> getKakaoOauthMemberInfoService.get(idToken);
        };
    }
}
