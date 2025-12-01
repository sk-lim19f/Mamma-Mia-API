package org.mammamia.member.command.domain.repository;

import org.mammamia.member.command.domain.entity.Agreement;
import org.mammamia.member.command.domain.type.AgreementType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AgreementRepository extends JpaRepository<Agreement, Long> {

    List<Agreement> findByMemberId(Long memberId);

    Optional<Agreement> findByMemberIdAndType(Long memberId, AgreementType type);
}
