package test.mammamia.test.factory;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.domain.entity.Agreement;
import org.mammamia.member.command.domain.entity.Member;
import org.mammamia.member.command.domain.repository.AgreementRepository;
import org.mammamia.member.command.domain.repository.MemberRepository;
import org.mammamia.member.command.domain.type.AgreementType;
import org.springframework.stereotype.Component;
import test.mammamia.test.fixture.MemberFixture;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class MemberFactory {

    private final MemberRepository memberRepository;
    private final AgreementRepository agreementRepository;

    public Member get() {
        Member member = MemberFixture.create();

        Set<Agreement> agreements = defaultAgreements(member);

        memberRepository.save(member);
        agreementRepository.saveAll(agreements);

        return member;
    }

    private Set<Agreement> defaultAgreements(Member member) {
        return Arrays.stream(AgreementType.values())
            .map(type -> Agreement.createAgreed(member, type))
            .collect(Collectors.toSet());
    }
}
