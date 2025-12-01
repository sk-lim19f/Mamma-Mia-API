package org.mammamia.store.query.domain.repository;

import org.mammamia.store.command.domain.type.FacilityCode;

import java.util.Set;

public interface QuerydslReadOnlyStoreFacilityRepository {

    Set<FacilityCode> findFacilityCodesByStoreId(Long storeId);
}
