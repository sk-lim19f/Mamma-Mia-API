package org.mammamia.store.query.domain.repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.NumberTemplate;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.entity.*;
import org.mammamia.store.query.domain.service.dto.GetMyMammaMiaStoreOutput;
import org.springframework.stereotype.Repository;

import java.util.List;

import static org.mammamia.common.util.GeoDistanceUtils.haversineMetersExpr;
import static org.mammamia.store.query.domain.repository.QuerydslStoreHourExpression.isOpen;

@Repository
@RequiredArgsConstructor
public class QuerydslReadOnlyStoreLikeRepository {

    private final JPAQueryFactory queryFactory;

    public List<GetMyMammaMiaStoreOutput> findLikedStores(
        Long memberId,
        String likeType,
        Long lastLikeId,
        int limit
    ) {
        QReadOnlyStoreLike like = QReadOnlyStoreLike.readOnlyStoreLike;
        QReadOnlyStore store = QReadOnlyStore.readOnlyStore;
        QReadOnlyStoreImage image = QReadOnlyStoreImage.readOnlyStoreImage;
        QReadOnlyStoreHour storeHour = QReadOnlyStoreHour.readOnlyStoreHour;
        QReadOnlyStation station = QReadOnlyStation.readOnlyStation;

        NumberTemplate<Double> distanceStoreToStation = haversineMetersExpr(
            store.latitude, store.longitude,
            station.latitude, station.longitude
        );

        BooleanBuilder where = new BooleanBuilder()
            .and(like.memberId.eq(memberId));

        if (likeType != null) {
            where.and(like.likeType.eq(likeType));
        }

        if (lastLikeId != null) {
            where.and(like.id.lt(lastLikeId));
        }

        return queryFactory
            .select(Projections.constructor(
                GetMyMammaMiaStoreOutput.class,
                store.id,
                store.name,
                store.readOnlyCategory.name,
                image.imageUrl,
                distanceStoreToStation,
                isOpen(store, storeHour),
                like.id
            ))
            .from(like)
            .join(store).on(store.id.eq(like.storeId))
            .leftJoin(image).on(image.readOnlyStore.eq(store).and(image.sortOrder.eq(1)))
            .leftJoin(station).on(store.nearestReadOnlyStation.eq(station))
            .where(where)
            .orderBy(like.id.desc())
            .limit(limit)
            .fetch();
    }
}
