package org.mammamia.store.query.domain.repository;

public interface QuerydslReadOnlyStoreHourRepository {

    boolean isStoreOpen(Long storeId);
}
