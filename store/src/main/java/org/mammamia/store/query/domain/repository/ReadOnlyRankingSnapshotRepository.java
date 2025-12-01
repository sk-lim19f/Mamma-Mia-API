package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyRankingSnapshot;
import org.mammamia.store.query.domain.type.RankType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface ReadOnlyRankingSnapshotRepository extends JpaRepository<ReadOnlyRankingSnapshot, Long> {

    Optional<ReadOnlyRankingSnapshot> findByStoreIdAndTypeAndPeriodStartAndPeriodEnd(
        Long storeId,
        RankType type,
        LocalDate periodStart,
        LocalDate periodEnd
    );
}
