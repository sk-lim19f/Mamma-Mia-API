package test.mammamia.test.fixture;

import org.mammamia.member.command.domain.entity.Member;

import java.util.UUID;

public class MemberFixture {

    public static Member create() {
        return Member.of(
            UUID.randomUUID().toString().substring(0, 12),
            UUID.randomUUID().toString().substring(0, 12),
            null,
            "44" + String.format("%08d", (int)(Math.random() * 100_000_000)),
            "KAKAO"
            );
    }
}
