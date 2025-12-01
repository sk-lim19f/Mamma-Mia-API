package org.mammamia.member.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.auth.client.KakaoAuthClient;
import org.mammamia.auth.client.dto.KakaoTokenResponse;
import org.mammamia.auth.config.OauthProperty;
import org.mammamia.auth.domain.service.TokenProvider;
import org.mammamia.auth.domain.service.dto.JwtTokenOutput;
import org.mammamia.auth.domain.type.SocialType;
import org.mammamia.auth.query.domain.service.GetOauthMemberInfoService;
import org.mammamia.auth.query.domain.service.dto.GetOauthMemberInfoOutput;
import org.mammamia.member.command.domain.service.dto.JoinSocialLoginInput;
import org.mammamia.member.command.domain.service.dto.JoinSocialLoginOutput;
import org.mammamia.member.command.domain.service.dto.JoinSocialMemberInput;
import org.mammamia.member.command.domain.service.dto.JoinSocialMemberOutput;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JoinSocialLoginService {

    private static final String GRANT_TYPE_AUTH_CODE = "authorization_code";

    private final KakaoAuthClient kakaoAuthClient;
    private final OauthProperty oauthProperty;
    private final GetOauthMemberInfoService getOauthMemberInfoService;
    private final JoinSocialMemberService joinSocialMemberService;
    private final JoinSocialMemberValidateService joinSocialMemberValidateService;
    private final AgreementService agreementService;
    private final TokenProvider tokenProvider;

    public JoinSocialLoginOutput join(JoinSocialLoginInput input, String origin) {
        KakaoTokenResponse kakaoToken = exchangeToken(input, origin);
        GetOauthMemberInfoOutput oauthMember =
            getOauthMemberInfoService.get(kakaoToken.idToken(), SocialType.from(input.socialType()));

        JoinSocialMemberInput memberInput = input.toJoinSocialMemberInput(oauthMember.socialId());

        joinSocialMemberValidateService.validate(memberInput);
        JoinSocialMemberOutput memberOutput = joinSocialMemberService.join(memberInput);

        boolean allRequiredAgreed = agreementService.check(memberOutput.memberId());

        JwtTokenOutput tokens = issueTokens(memberOutput.memberId());

        if (!allRequiredAgreed) {
            return new JoinSocialLoginOutput(
                memberOutput.memberId(),
                null,
                null,
                memberOutput.isNew(),
                true
            );
        }

        return new JoinSocialLoginOutput(
            memberOutput.memberId(),
            tokens.accessToken(),
            tokens.refreshToken(),
            memberOutput.isNew(),
            false
        );
    }

    private KakaoTokenResponse exchangeToken(JoinSocialLoginInput input, String origin) {
        return kakaoAuthClient.getToken(
            GRANT_TYPE_AUTH_CODE,
            oauthProperty.getKakao().getClientId(),
            origin + "/login/oauth",
            input.code()
        );
    }

    private JwtTokenOutput issueTokens(Long memberId) {
        return new JwtTokenOutput(
            tokenProvider.createAccessToken(memberId),
            tokenProvider.createRefreshToken(memberId)
        );
    }
}
