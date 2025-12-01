package org.mammamia.member.query.domain.repository;

import org.mammamia.member.command.domain.entity.NicknameNoun;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface NicknameNounRepository extends JpaRepository<NicknameNoun, Long> {

    @Query(value = "SELECT word FROM nickname_noun ORDER BY RANDOM() LIMIT 1", nativeQuery = true)
    String findRandomWord();
}
