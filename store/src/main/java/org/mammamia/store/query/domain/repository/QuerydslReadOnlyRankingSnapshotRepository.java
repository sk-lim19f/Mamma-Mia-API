package org.mammamia.store.query.domain.repository;

import org.mammamia.store.command.domain.type.StoreStatus;
import org.mammamia.store.query.domain.service.dto.GetStoreRankingOutput;
import org.mammamia.store.query.domain.type.RankType;

import java.time.LocalDate;
import java.util.List;

public interface QuerydslReadOnlyRankingSnapshotRepository {

    List<GetStoreRankingOutput> findRankingsByStatusAndPeriodType(
        StoreStatus storeStatus,
        RankType type,
        LocalDate periodStart,
        LocalDate periodEnd
    );
}
