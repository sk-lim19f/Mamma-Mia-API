package org.mammamia.store.command.domain.repository;

import org.mammamia.store.command.domain.entity.ChallengeApplicationStoreStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChallengeApplicationStoreStatusHistoryRepository extends JpaRepository<ChallengeApplicationStoreStatusHistory, Long> {
}
