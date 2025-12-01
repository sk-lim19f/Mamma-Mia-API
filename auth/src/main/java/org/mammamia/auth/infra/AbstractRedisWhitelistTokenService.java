package org.mammamia.auth.infra;

import lombok.RequiredArgsConstructor;
import org.mammamia.auth.domain.service.WhiteListTokenService;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.time.Duration;
import java.time.Instant;
import java.util.Set;

@RequiredArgsConstructor
public abstract class AbstractRedisWhitelistTokenService implements WhiteListTokenService {

    private final StringRedisTemplate redisTemplate;
    private final String keyPrefix;

    @Override
    public void save(Long memberId, String token, Instant expiration) {
        Instant now = Instant.now();
        if (expiration.isAfter(now)) {
            Duration ttl = Duration.between(now, expiration);
            redisTemplate.opsForValue().set(getKey(memberId, token), "valid", ttl);
        }
    }

    @Override
    public void deleteByMemberIdAndToken(Long memberId, String token) {
        redisTemplate.delete(getKey(memberId, token));
    }

    @Override
    public void deleteAllByMemberId(Long memberId) {
        Set<String> keys = redisTemplate.keys(keyPrefix + ":" + memberId + ":*");
        redisTemplate.delete(keys);
    }

    private String getKey(Long memberId, String token) {
        return keyPrefix + ":" + memberId + ":" + token;
    }
}
