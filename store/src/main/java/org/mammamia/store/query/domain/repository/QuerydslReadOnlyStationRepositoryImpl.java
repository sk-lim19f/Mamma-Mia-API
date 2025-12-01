package org.mammamia.store.query.domain.repository;

import com.querydsl.core.types.dsl.NumberTemplate;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import static org.mammamia.common.util.GeoDistanceUtils.haversineMetersExpr;
import static org.mammamia.store.query.domain.entity.QReadOnlyChallengeApplicationStore.readOnlyChallengeApplicationStore;
import static org.mammamia.store.query.domain.entity.QReadOnlyStation.readOnlyStation;
import static org.mammamia.store.query.domain.entity.QReadOnlyStore.readOnlyStore;

@Repository
@RequiredArgsConstructor
public class QuerydslReadOnlyStationRepositoryImpl implements QuerydslReadOnlyStationRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public Double findDistanceUserToStation(Long stationId, double userLatitude, double userLongitude) {
        NumberTemplate<Double> distance =
            haversineMetersExpr(readOnlyStation.latitude, readOnlyStation.longitude, userLatitude, userLongitude);

        return queryFactory
            .select(distance)
            .from(readOnlyStation)
            .where(readOnlyStation.id.eq(stationId))
            .fetchOne();
    }

    @Override
    public Double findDistanceStationToStore(Long stationId, Long storeId) {
        NumberTemplate<Double> distance =
            haversineMetersExpr(
                readOnlyStore.latitude,
                readOnlyStore.longitude,
                readOnlyStation.latitude,
                readOnlyStation.longitude
            );

        return queryFactory
            .select(distance)
            .from(readOnlyStation)
            .join(readOnlyStore).on(readOnlyStore.id.eq(storeId))
            .where(readOnlyStation.id.eq(stationId))
            .fetchOne();
    }

    @Override
    public Double findDistanceStationToReviewStore(Long stationId, Long reviewStoreId) {
        NumberTemplate<Double> distance =
            haversineMetersExpr(
                readOnlyChallengeApplicationStore.latitude,
                readOnlyChallengeApplicationStore.longitude,
                readOnlyStation.latitude,
                readOnlyStation.longitude
            );

        return queryFactory
            .select(distance)
            .from(readOnlyStation)
            .join(readOnlyChallengeApplicationStore).on(readOnlyChallengeApplicationStore.id.eq(reviewStoreId))
            .where(readOnlyStation.id.eq(stationId))
            .fetchOne();
    }
}
