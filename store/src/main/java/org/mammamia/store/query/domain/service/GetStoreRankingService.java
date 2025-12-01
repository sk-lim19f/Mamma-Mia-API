package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.util.PeriodRange;
import org.mammamia.store.command.domain.type.StoreStatus;
import org.mammamia.store.query.domain.repository.QuerydslReadOnlyRankingSnapshotRepository;
import org.mammamia.store.query.domain.service.dto.GetStoreRankingInput;
import org.mammamia.store.query.domain.service.dto.GetStoreRankingOutput;
import org.mammamia.store.query.domain.type.RankType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.mammamia.common.util.RankingPeriodUtil.currentMonthKst;
import static org.mammamia.common.util.RankingPeriodUtil.currentWeekKst;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetStoreRankingService {

    private final QuerydslReadOnlyRankingSnapshotRepository querydslReadOnlyRankingSnapshotRepository;

    public List<GetStoreRankingOutput> get(GetStoreRankingInput input) {
        StoreStatus storeStatus = StoreStatus.fromStatus(input.status());
        RankType rankType = RankType.fromCode(input.type());

        PeriodRange period = switch (rankType) {
            case WEEKLY -> currentWeekKst();
            case MONTHLY -> currentMonthKst();
        };

        List<GetStoreRankingOutput> store = querydslReadOnlyRankingSnapshotRepository.findRankingsByStatusAndPeriodType(
            storeStatus,
            rankType,
            period.startDate(),
            period.endDate()
        );

        return store.isEmpty() ? List.of() : store;
    }
}
