package org.mammamia.auth.infra;

import org.springframework.context.annotation.Profile;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

@Component("whitelistRefreshTokenService")
@Profile("!test")
public class AbstractRedisWhitelistRefreshTokenService extends AbstractRedisWhitelistTokenService {

    public AbstractRedisWhitelistRefreshTokenService(StringRedisTemplate redisTemplate) {
        super(redisTemplate, "refreshToken");
    }
}
