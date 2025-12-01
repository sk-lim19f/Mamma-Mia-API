package org.mammamia.store.query.domain.repository;

import com.querydsl.core.types.Projections;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.type.StoreStatus;
import org.mammamia.store.query.domain.entity.QReadOnlyRankingSnapshot;
import org.mammamia.store.query.domain.service.dto.GetRankSnapShotOutput;
import org.mammamia.store.query.domain.service.dto.GetStoreRankingOutput;
import org.mammamia.store.query.domain.type.RankType;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static org.mammamia.store.query.domain.entity.QReadOnlyRankingSnapshot.readOnlyRankingSnapshot;
import static org.mammamia.store.query.domain.entity.QReadOnlyStore.readOnlyStore;
import static org.mammamia.store.query.domain.entity.QReadOnlyStoreImage.readOnlyStoreImage;
import static org.mammamia.store.query.domain.entity.QReadOnlyStoreLike.readOnlyStoreLike;

@Repository
@RequiredArgsConstructor
public class QuerydslReadOnlyRankingSnapshotRepositoryImpl implements QuerydslReadOnlyRankingSnapshotRepository {

    private final JPAQueryFactory queryFactory;

    public List<GetRankSnapShotOutput> findCurrentWeekByStoreIds(Set<Long> storeIds, LocalDate start, LocalDate end) {
        var rankingSnapshot = QReadOnlyRankingSnapshot.readOnlyRankingSnapshot;
        return queryFactory
            .select(Projections.constructor(
                GetRankSnapShotOutput.class,
                rankingSnapshot.storeId,
                rankingSnapshot.type,
                rankingSnapshot.rank
            ))
            .from(rankingSnapshot)
            .where(
                rankingSnapshot.type.eq(RankType.WEEKLY),
                rankingSnapshot.periodStart.eq(start),
                rankingSnapshot.periodEnd.eq(end),
                rankingSnapshot.storeId.in(storeIds)
            )
            .fetch();
    }

    public List<GetRankSnapShotOutput> findCurrentMonthByStoreIds(Set<Long> storeIds, LocalDate start, LocalDate end) {
        var rankingSnapshot = QReadOnlyRankingSnapshot.readOnlyRankingSnapshot;
        return queryFactory
            .select(Projections.constructor(
                GetRankSnapShotOutput.class,
                rankingSnapshot.storeId,
                rankingSnapshot.type,
                rankingSnapshot.rank
            ))
            .from(rankingSnapshot)
            .where(
                rankingSnapshot.type.eq(RankType.MONTHLY),
                rankingSnapshot.periodStart.eq(start),
                rankingSnapshot.periodEnd.eq(end),
                rankingSnapshot.storeId.in(storeIds)
            )
            .fetch();
    }

    @Override
    public List<GetStoreRankingOutput> findRankingsByStatusAndPeriodType(
        StoreStatus storeStatus,
        RankType type,
        LocalDate periodStart,
        LocalDate periodEnd
    ) {
        var s = readOnlyRankingSnapshot;
        var sSub = new QReadOnlyRankingSnapshot("sSub");
        String likeType = storeStatus.getLikeType();

        return queryFactory
            .select(Projections.constructor(
                GetStoreRankingOutput.class,
                s.rank,
                readOnlyStore.id,
                readOnlyStore.name,
                readOnlyStore.readOnlyCategory.name,
                JPAExpressions
                    .select(readOnlyStoreLike.id.count().intValue())
                    .from(readOnlyStoreLike)
                    .where(
                        readOnlyStoreLike.storeId.eq(readOnlyStore.id),
                        readOnlyStoreLike.likeType.eq(likeType)
                    ),
                JPAExpressions
                    .select(readOnlyStoreImage.imageUrl)
                    .from(readOnlyStoreImage)
                    .where(readOnlyStoreImage.readOnlyStore.eq(readOnlyStore))
                    .orderBy(
                        readOnlyStoreImage.sortOrder.asc(),
                        readOnlyStoreImage.id.asc()
                    )
                    .limit(1)
            ))
            .from(s)
            .join(readOnlyStore).on(readOnlyStore.id.eq(s.storeId))
            .where(
                s.type.eq(type),
                s.periodStart.eq(periodStart),
                s.periodEnd.eq(periodEnd),

                s.createdAt.eq(
                    JPAExpressions
                        .select(sSub.createdAt.max())
                        .from(sSub)
                        .where(
                            sSub.type.eq(type),
                            sSub.periodStart.eq(periodStart),
                            sSub.periodEnd.eq(periodEnd),
                            sSub.storeId.eq(s.storeId)
                        )
                ),

                readOnlyStore.status.eq(storeStatus.getStatus())
            )
            .orderBy(s.rank.asc())
            .fetch();
    }
}
