package org.mammamia.store.command.domain.repository;

import org.mammamia.store.command.domain.entity.RankingSnapshot;
import org.mammamia.store.query.domain.type.RankType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface RankingSnapshotRepository extends JpaRepository<RankingSnapshot, Long> {

    void deleteByTypeAndPeriodStartAndPeriodEnd(RankType type, LocalDate periodStart, LocalDate periodEnd);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            delete from RankingSnapshot rs
            where rs.type = :type
              and rs.periodStart = :start
              and rs.periodEnd = :end
        """)
    int bulkDeleteByTypeAndPeriod(@Param("type") RankType type,
                                  @Param("start") LocalDate periodStart,
                                  @Param("end") LocalDate periodEnd);
}
