package org.mammamia.store.query.domain.repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.NumberTemplate;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.entity.*;
import org.mammamia.store.query.domain.service.dto.GetMyBookmarkStoreOutput;
import org.springframework.stereotype.Repository;

import java.util.List;

import static org.mammamia.common.util.GeoDistanceUtils.haversineMetersExpr;
import static org.mammamia.store.query.domain.repository.QuerydslStoreHourExpression.isOpen;

@Repository
@RequiredArgsConstructor
public class QuerydslReadOnlyStoreBookmarkRepository {

    private final JPAQueryFactory queryFactory;

    public List<GetMyBookmarkStoreOutput> findBookmarkedStores(
        Long memberId,
        Long lastBookmarkId,
        int limit
    ) {
        QReadOnlyStore store = QReadOnlyStore.readOnlyStore;
        QReadOnlyStoreImage image = QReadOnlyStoreImage.readOnlyStoreImage;
        QReadOnlyStoreHour storeHour = QReadOnlyStoreHour.readOnlyStoreHour;
        QReadOnlyStation station = QReadOnlyStation.readOnlyStation;
        QReadOnlyStoreBookmark bookmark = QReadOnlyStoreBookmark.readOnlyStoreBookmark;

        NumberTemplate<Double> distanceStoreToStation = haversineMetersExpr(
            store.latitude, store.longitude,
            station.latitude, station.longitude
        );

        var where = new BooleanBuilder()
            .and(bookmark.memberId.eq(memberId));

        if (lastBookmarkId != null) {
            where.and(bookmark.id.lt(lastBookmarkId));
        }

        return queryFactory
            .select(Projections.constructor(
                GetMyBookmarkStoreOutput.class,
                store.id,
                store.name,
                store.readOnlyCategory.name,
                image.imageUrl,
                distanceStoreToStation,
                isOpen(store, storeHour),
                bookmark.id
            ))
            .from(bookmark)
            .join(store).on(store.id.eq(bookmark.storeId))
            .leftJoin(image).on(image.readOnlyStore.eq(store).and(image.sortOrder.eq(1)))
            .leftJoin(station).on(store.nearestReadOnlyStation.eq(station))
            .where(where)
            .orderBy(bookmark.id.desc())
            .limit(limit)
            .fetch();
    }
}
