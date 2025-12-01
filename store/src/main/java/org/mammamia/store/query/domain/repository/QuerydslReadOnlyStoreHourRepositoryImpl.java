package org.mammamia.store.query.domain.repository;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.entity.QReadOnlyStore;
import org.mammamia.store.query.domain.entity.QReadOnlyStoreHour;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class QuerydslReadOnlyStoreHourRepositoryImpl implements QuerydslReadOnlyStoreHourRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public boolean isStoreOpen(Long storeId) {
        QReadOnlyStore store = QReadOnlyStore.readOnlyStore;
        QReadOnlyStoreHour storeHour = QReadOnlyStoreHour.readOnlyStoreHour;

        return queryFactory.selectOne()
            .from(store)
            .where(
                store.id.eq(storeId),
                QuerydslStoreHourExpression.isOpen(store, storeHour)
            )
            .fetchFirst() != null;
    }
}
