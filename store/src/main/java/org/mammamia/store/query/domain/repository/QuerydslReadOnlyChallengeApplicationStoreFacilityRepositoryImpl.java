package org.mammamia.store.query.domain.repository;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.type.FacilityCode;
import org.mammamia.store.query.domain.entity.QReadOnlyChallengeApplicationStoreFacility;
import org.mammamia.store.query.domain.entity.QReadOnlyFacility;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
@RequiredArgsConstructor
public class QuerydslReadOnlyChallengeApplicationStoreFacilityRepositoryImpl implements QuerydslReadOnlyChallengeApplicationStoreFacilityRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public Set<FacilityCode> findFacilityCodesByReviewStoreId(Long reviewStoreId) {
        QReadOnlyChallengeApplicationStoreFacility readOnlyChallengeApplicationStoreFacility = QReadOnlyChallengeApplicationStoreFacility.readOnlyChallengeApplicationStoreFacility;
        QReadOnlyFacility readOnlyFacility = QReadOnlyFacility.readOnlyFacility;

        List<String> codes = queryFactory
            .select(readOnlyFacility.code)
            .from(readOnlyChallengeApplicationStoreFacility)
            .join(readOnlyChallengeApplicationStoreFacility.readOnlyFacility, readOnlyFacility)
            .where(readOnlyChallengeApplicationStoreFacility.readOnlyChallengeApplicationStore.id.eq(reviewStoreId))
            .fetch();

        return FacilityCode.fromCodes(codes);
    }
}
