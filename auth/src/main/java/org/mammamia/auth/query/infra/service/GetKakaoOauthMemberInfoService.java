package org.mammamia.auth.query.infra.service;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.mammamia.auth.client.KakaoOidcClient;
import org.mammamia.auth.client.dto.PublicKeyResponses;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.auth.config.OauthProperty;
import org.mammamia.auth.query.domain.service.dto.GetOauthMemberInfoOutput;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.RSAPublicKeySpec;
import java.util.Base64;

@Service
@RequiredArgsConstructor
public class GetKakaoOauthMemberInfoService {

    private final KakaoOidcClient kakaoOidcClient;
    private final OauthProperty oauthProperty;

    public GetOauthMemberInfoOutput get(String idToken) {
        try {
            PublicKey publicKey = getPublicKey(idToken);

            var jwtParser = Jwts.parser()
                .verifyWith(publicKey)
                .requireIssuer(oauthProperty.getKakao().getIssuer())
                .requireAudience(oauthProperty.getKakao().getClientId())
                .build();

            var claims = jwtParser.parseSignedClaims(idToken).getPayload();

            String socialId = claims.getSubject();
            String email = claims.get("email", String.class);

            return new GetOauthMemberInfoOutput(socialId, email);

        } catch (JwtException | IllegalArgumentException | StringIndexOutOfBoundsException e) {
            throw new BadRequestException(ErrorCode.INVALID_CODE);
        }
    }

    private PublicKey getPublicKey(String idToken) {
        String kid = getKidFromHeader(idToken);

        var matchedKey = kakaoOidcClient.getPublicKeys().keys().stream()
            .filter(k -> kid.equals(k.kid()))
            .findFirst()
            .orElseThrow(() -> new BadRequestException(ErrorCode.KAKAO_PUBLIC_KEY_NOT_FOUND));

        return createPublicKey(matchedKey);
    }

    private String getKidFromHeader(String idToken) {
        int dotIdx = idToken.indexOf('.');
        if (dotIdx <= 0) throw new BadRequestException(ErrorCode.INVALID_CODE);

        String headerBase64Url = idToken.substring(0, dotIdx);
        String decodedHeaderJson = new String(Base64.getUrlDecoder().decode(headerBase64Url), StandardCharsets.UTF_8);

        String marker = "\"kid\":\"";
        int start = decodedHeaderJson.indexOf(marker);
        if (start < 0) throw new BadRequestException(ErrorCode.INVALID_CODE);
        start += marker.length();
        int end = decodedHeaderJson.indexOf("\"", start);
        if (end < 0) throw new BadRequestException(ErrorCode.INVALID_CODE);

        return decodedHeaderJson.substring(start, end);
    }

    private PublicKey createPublicKey(PublicKeyResponses.PublicKeyResponse key) {
        byte[] nBytes = Base64.getUrlDecoder().decode(key.n());
        byte[] eBytes = Base64.getUrlDecoder().decode(key.e());

        BigInteger n = new BigInteger(1, nBytes);
        BigInteger e = new BigInteger(1, eBytes);

        try {
            KeyFactory keyFactory = KeyFactory.getInstance(key.kty());
            RSAPublicKeySpec keySpec = new RSAPublicKeySpec(n, e);
            return keyFactory.generatePublic(keySpec);
        } catch (Exception ex) {
            throw new BadRequestException(ErrorCode.KAKAO_PUBLIC_KEY_NOT_FOUND);
        }
    }
}
