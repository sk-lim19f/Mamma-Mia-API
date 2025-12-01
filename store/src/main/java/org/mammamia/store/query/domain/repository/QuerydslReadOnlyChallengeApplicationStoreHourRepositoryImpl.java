package org.mammamia.store.query.domain.repository;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.entity.QReadOnlyChallengeApplicationStore;
import org.mammamia.store.query.domain.entity.QReadOnlyChallengeApplicationStoreHour;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class QuerydslReadOnlyChallengeApplicationStoreHourRepositoryImpl implements QuerydslReadOnlyChallengeApplicationStoreHourRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public boolean isChallengeApplicationStoreOpen(Long reviewStoreId) {
        QReadOnlyChallengeApplicationStore challengeApplicationStore = QReadOnlyChallengeApplicationStore.readOnlyChallengeApplicationStore;
        QReadOnlyChallengeApplicationStoreHour challengeApplicationStoreHour = QReadOnlyChallengeApplicationStoreHour.readOnlyChallengeApplicationStoreHour;

        return queryFactory.selectOne()
            .from(challengeApplicationStore)
            .where(
                challengeApplicationStore.id.eq(reviewStoreId),
                QuerydslStoreHourExpression.isOpen(challengeApplicationStore, challengeApplicationStoreHour)
            )
            .fetchFirst() != null;
    }
}
