package org.mammamia.auth.infra;

import org.springframework.context.annotation.Profile;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component("whitelistAccessTokenService")
@Profile("!test")
public class AbstractRedisWhitelistAccessTokenService extends AbstractRedisWhitelistTokenService {

    public AbstractRedisWhitelistAccessTokenService(StringRedisTemplate redisTemplate) {
        super(redisTemplate, "accessToken");
    }
}
