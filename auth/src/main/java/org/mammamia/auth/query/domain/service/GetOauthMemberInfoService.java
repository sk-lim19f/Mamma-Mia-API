package org.mammamia.auth.query.domain.service;

import org.mammamia.auth.domain.type.SocialType;
import org.mammamia.auth.query.domain.service.dto.GetOauthMemberInfoOutput;

public interface GetOauthMemberInfoService {
    GetOauthMemberInfoOutput get(
        String idToken,
        SocialType socialType
    );
}
