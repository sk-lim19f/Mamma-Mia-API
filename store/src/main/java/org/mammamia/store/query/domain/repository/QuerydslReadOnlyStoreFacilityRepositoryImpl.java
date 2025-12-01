package org.mammamia.store.query.domain.repository;

import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.type.FacilityCode;
import org.mammamia.store.query.domain.entity.QReadOnlyFacility;
import org.mammamia.store.query.domain.entity.QReadOnlyStoreFacility;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
@RequiredArgsConstructor
public class QuerydslReadOnlyStoreFacilityRepositoryImpl implements QuerydslReadOnlyStoreFacilityRepository {

    private final JPAQueryFactory queryFactory;

    @Override
    public Set<FacilityCode> findFacilityCodesByStoreId(Long storeId) {
        QReadOnlyStoreFacility readOnlyStoreFacility = QReadOnlyStoreFacility.readOnlyStoreFacility;
        QReadOnlyFacility readOnlyFacility = QReadOnlyFacility.readOnlyFacility;

        List<String> codes = queryFactory
            .select(readOnlyFacility.code)
            .from(readOnlyStoreFacility)
            .join(readOnlyStoreFacility.readOnlyFacility, readOnlyFacility)
            .where(readOnlyStoreFacility.readOnlyStore.id.eq(storeId))
            .fetch();

        return FacilityCode.fromCodes(codes);
    }
}
