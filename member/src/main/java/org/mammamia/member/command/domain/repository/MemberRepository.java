package org.mammamia.member.command.domain.repository;

import org.mammamia.common.exception.NotFoundException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.member.command.domain.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findBySocialIdAndSocialType(String socialId, String socialType);

    Optional<Member> findBySocialId(String socialId);

    default Member retrieveById(Long id) {
        return findById(id).orElseThrow(() -> new NotFoundException(ErrorCode.MEMBER_NOT_FOUND));
    }

    boolean existsByNickname(String nickname);
}
