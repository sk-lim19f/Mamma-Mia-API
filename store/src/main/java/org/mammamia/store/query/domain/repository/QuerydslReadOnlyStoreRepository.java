package org.mammamia.store.query.domain.repository;

import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.NumberTemplate;
import com.querydsl.jpa.JPAExpressions;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.entity.QReadOnlyStore;
import org.mammamia.store.query.domain.entity.QReadOnlyStoreHour;
import org.mammamia.store.query.domain.entity.QReadOnlyStoreImage;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreInput;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreOutput;
import org.mammamia.store.query.domain.service.dto.GetSearchResultOutput.Store;
import org.mammamia.store.query.domain.service.dto.StoreCursorInput;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.mammamia.common.util.GeoDistanceUtils.haversineMetersExpr;
import static org.mammamia.store.query.domain.entity.QReadOnlyCategory.readOnlyCategory;
import static org.mammamia.store.query.domain.entity.QReadOnlyStore.readOnlyStore;
import static org.mammamia.store.query.domain.entity.QReadOnlyStoreImage.readOnlyStoreImage;
import static org.mammamia.store.query.domain.entity.QReadOnlyStoreMenu.readOnlyStoreMenu;
import static org.mammamia.store.query.domain.repository.QuerydslStoreHourExpression.isOpen;

@Repository
@RequiredArgsConstructor
public class QuerydslReadOnlyStoreRepository {

    private final JPAQueryFactory queryFactory;

    private static final double EPS_M = 1.0;

    public List<GetNearByStoreOutput> findByDistanceWithinBounds(
        GetNearByStoreInput input,
        double minLatitude,
        double maxLatitude,
        double minLongitude,
        double maxLongitude,
        int limit
    ) {
        QReadOnlyStore store = QReadOnlyStore.readOnlyStore;
        QReadOnlyStoreImage image = QReadOnlyStoreImage.readOnlyStoreImage;
        QReadOnlyStoreHour storeHour = QReadOnlyStoreHour.readOnlyStoreHour;

        NumberTemplate<Double> distanceUserToStore =
            haversineMetersExpr(
                store.latitude,
                store.longitude,
                input.userLatitude(),
                input.userLongitude()
            );

        BooleanBuilder nearByStore = new BooleanBuilder()
            .and(store.latitude.between(minLatitude, maxLatitude))
            .and(store.longitude.between(minLongitude, maxLongitude));

        StoreCursorInput cursor = input.storeCursorInput();

        Double lastDistance = cursor != null ? cursor.lastDistance() : null;
        Long lastStoreId = cursor != null ? cursor.lastStoreId() : null;

        applyCursorFilter(nearByStore, store, distanceUserToStore, lastDistance, lastStoreId);
        applyFiltering(nearByStore, store, storeHour, input);

        return executeWithLimit(
            findNearByStoresInformation(store, image, storeHour, distanceUserToStore, nearByStore),
            limit
        );
    }

    private void applyFiltering(
        BooleanBuilder nearByStore,
        QReadOnlyStore store,
        QReadOnlyStoreHour storeHour,
        GetNearByStoreInput input
    ) {
        if (input.isOpen() != null && input.isOpen()) {
            nearByStore.and(isOpen(store, storeHour));
        }

        if (input.minPrice() != null && input.maxPrice() != null) {
            nearByStore.and(
                JPAExpressions
                    .selectOne()
                    .from(readOnlyStoreMenu)
                    .where(
                        readOnlyStoreMenu.readOnlyStore.eq(store),
                        readOnlyStoreMenu.price.goe(input.minPrice()),
                        readOnlyStoreMenu.price.loe(input.maxPrice())
                    )
                    .exists()
            );
        }

        if (input.category() != null && !input.category().isEmpty()) {
            nearByStore.and(store.readOnlyCategory.name.in(input.category()));
        }
    }

    private void applyCursorFilter(
        BooleanBuilder nearByStore,
        QReadOnlyStore store,
        NumberTemplate<Double> distanceUserToStore,
        Double lastDistance,
        Long lastStoreId
    ) {
        if (lastDistance == null || lastStoreId == null) return;

        NumberTemplate<Double> diff = Expressions.numberTemplate(Double.class, "abs({0}-{1})", distanceUserToStore, lastDistance);
        nearByStore.and(
            distanceUserToStore.gt(lastDistance + EPS_M)
                .or(diff.loe(EPS_M).and(store.id.gt(lastStoreId)))
        );
    }

    private JPAQuery<GetNearByStoreOutput> findNearByStoresInformation(
        QReadOnlyStore store,
        QReadOnlyStoreImage image,
        QReadOnlyStoreHour storeHour,
        NumberTemplate<Double> distanceUserToStore,
        BooleanBuilder nearByStore
    ) {
        return queryFactory
            .select(toGetNearByStoreOutput(store, image, storeHour, distanceUserToStore))
            .from(store)
            .leftJoin(image).on(image.readOnlyStore.eq(store)
                .and(image.sortOrder.eq(1)))
            .where(nearByStore)
            .orderBy(distanceUserToStore.asc(), store.totalLike.desc());
    }

    private Expression<GetNearByStoreOutput> toGetNearByStoreOutput(
        QReadOnlyStore store,
        QReadOnlyStoreImage image,
        QReadOnlyStoreHour storeHour,
        NumberTemplate<Double> distanceUserToStore
    ) {
        return Projections.constructor(
            GetNearByStoreOutput.class,
            store.id,
            store.name,
            store.address,
            store.readOnlyCategory.name,
            store.latitude,
            store.longitude,
            distanceUserToStore,
            store.totalLike,
            store.parking,
            store.takeout,
            store.delivery,
            image.imageUrl,
            isOpen(store, storeHour)
        );
    }

    private List<GetNearByStoreOutput> executeWithLimit(JPAQuery<GetNearByStoreOutput> query, int limit) {
        return query.limit(limit).fetch();
    }

    public List<Store> searchByKeyword(String keyword) {
        NumberExpression<Double> nameSim = Expressions.numberTemplate(
            Double.class,
            "similarity({0}, {1})",
            readOnlyStore.name,
            keyword
        );

        NumberExpression<Double> categorySim = Expressions.numberTemplate(
            Double.class,
            "similarity({0}, {1})",
            readOnlyCategory.name,
            keyword
        );

        NumberExpression<Double> menuSim = Expressions.numberTemplate(
            Double.class,
            "coalesce(similarity({0}, {1}), 0)",
            readOnlyStoreMenu.name,
            keyword
        );

        OrderSpecifier<Integer> priority = new CaseBuilder()
            .when(readOnlyStore.name.equalsIgnoreCase(keyword)).then(1)
            .when(readOnlyStore.name.containsIgnoreCase(keyword)).then(2)
            .when(readOnlyCategory.name.equalsIgnoreCase(keyword)).then(3)
            .when(readOnlyCategory.name.containsIgnoreCase(keyword)).then(4)
            .when(readOnlyStoreMenu.name.equalsIgnoreCase(keyword)).then(5)
            .when(readOnlyStoreMenu.name.containsIgnoreCase(keyword)).then(6)
            .otherwise(7)
            .asc();

        BooleanBuilder predicate = new BooleanBuilder()
            .and(
                readOnlyStore.name.containsIgnoreCase(keyword)
                    .or(readOnlyCategory.name.containsIgnoreCase(keyword))
                    .or(readOnlyStoreMenu.name.containsIgnoreCase(keyword))
            );

        List<Tuple> queryResult = queryFactory
            .select(
                readOnlyStore.id,
                readOnlyStore.name,
                readOnlyCategory.name,
                readOnlyStoreImage.imageUrl
            )
            .from(readOnlyStore)
            .leftJoin(readOnlyStore.readOnlyCategory, readOnlyCategory)
            .leftJoin(readOnlyStore.readOnlyStoreMenus, readOnlyStoreMenu)
            .leftJoin(readOnlyStore.images, readOnlyStoreImage)
            .where(predicate)
            .orderBy(
                priority,
                nameSim.desc(),
                categorySim.desc(),
                menuSim.desc(),
                readOnlyStore.id.desc()
            )
            .fetch();

        Map<Long, Store> resultMap = new LinkedHashMap<>();
        for (Tuple tuple : queryResult) {
            Long storeId = tuple.get(readOnlyStore.id);
            String imageUrl = tuple.get(readOnlyStoreImage.imageUrl);

            resultMap.computeIfAbsent(storeId, id -> new Store(
                id,
                tuple.get(readOnlyStore.name),
                tuple.get(readOnlyCategory.name),
                imageUrl
            ));
        }

        return new ArrayList<>(resultMap.values());
    }
}
