package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStoreStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReadOnlyChallengeApplicationStoreStatusHistoryRepository extends JpaRepository<ReadOnlyChallengeApplicationStoreStatusHistory, Long> {
}
