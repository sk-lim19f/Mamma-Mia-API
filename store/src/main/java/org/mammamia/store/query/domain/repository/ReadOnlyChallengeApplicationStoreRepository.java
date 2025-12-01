package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStore;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReadOnlyChallengeApplicationStoreRepository extends JpaRepository<ReadOnlyChallengeApplicationStore, Long> {

    List<ReadOnlyChallengeApplicationStore> findByMemberId(Long memberId);

    @EntityGraph(attributePaths = "applicationStatusHistories")
    Optional<ReadOnlyChallengeApplicationStore> findByIdAndMemberId(Long reviewStoreId, Long memberId);
}
