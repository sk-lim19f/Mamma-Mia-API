package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.util.PeriodRange;
import org.mammamia.store.query.domain.repository.QuerydslReadOnlyRankingSnapshotRepositoryImpl;
import org.mammamia.store.query.domain.service.dto.GetRankSnapShotOutput;
import org.mammamia.store.query.domain.service.dto.GetUnifiedRankOutput;
import org.mammamia.store.query.domain.type.RankType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

import static org.mammamia.common.util.RankingPeriodUtil.currentMonthKst;
import static org.mammamia.common.util.RankingPeriodUtil.currentWeekKst;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetUnifiedRankService {

    private final QuerydslReadOnlyRankingSnapshotRepositoryImpl querydslReadOnlyRankingSnapshotRepositoryImpl;

    public List<GetUnifiedRankOutput> get(Set<Long> storeIds) {
        PeriodRange week = currentWeekKst();
        PeriodRange month = currentMonthKst();

        List<GetRankSnapShotOutput> weeklyRankInfo =
            querydslReadOnlyRankingSnapshotRepositoryImpl.findCurrentWeekByStoreIds(
                storeIds, week.startDate(), week.endDate());

        List<GetRankSnapShotOutput> monthlyRankInfo =
            querydslReadOnlyRankingSnapshotRepositoryImpl.findCurrentMonthByStoreIds(
                storeIds, month.startDate(), month.endDate());

        return mergeWeeklyMonthly(weeklyRankInfo, monthlyRankInfo, storeIds);
    }

    private List<GetUnifiedRankOutput> mergeWeeklyMonthly(
        List<GetRankSnapShotOutput> weekly,
        List<GetRankSnapShotOutput> monthly,
        Set<Long> allStoreIds
    ) {
        Map<Long, EnumMap<RankType, Integer>> rankByStore = new HashMap<>();

        for (GetRankSnapShotOutput w : weekly) {
            rankByStore
                .computeIfAbsent(w.storeId(), id -> new EnumMap<>(RankType.class))
                .put(RankType.WEEKLY, w.rank());
        }
        for (GetRankSnapShotOutput m : monthly) {
            rankByStore
                .computeIfAbsent(m.storeId(), id -> new EnumMap<>(RankType.class))
                .put(RankType.MONTHLY, m.rank());
        }

        return allStoreIds.stream()
            .sorted()
            .map(id -> {
                Map<RankType, Integer> ranks = rankByStore.get(id);
                return new GetUnifiedRankOutput(
                    id,
                    (ranks == null || ranks.isEmpty()) ? null : ranks
                );
            })
            .toList();
    }
}
