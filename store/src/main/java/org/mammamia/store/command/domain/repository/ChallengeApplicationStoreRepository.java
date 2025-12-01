package org.mammamia.store.command.domain.repository;

import org.mammamia.store.command.domain.entity.ChallengeApplicationStore;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChallengeApplicationStoreRepository extends JpaRepository<ChallengeApplicationStore, Long> {
}
