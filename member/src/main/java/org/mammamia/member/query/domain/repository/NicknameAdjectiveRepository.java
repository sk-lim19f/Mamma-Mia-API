package org.mammamia.member.query.domain.repository;

import org.mammamia.member.command.domain.entity.NicknameAdjective;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface NicknameAdjectiveRepository extends JpaRepository<NicknameAdjective, Long> {

    @Query(value = "SELECT word FROM nickname_noun ORDER BY RANDOM() LIMIT 1", nativeQuery = true)
    String findRandomWord();
}
