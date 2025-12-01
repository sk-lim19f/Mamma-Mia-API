package org.mammamia.store.query.domain.repository;

public interface QuerydslReadOnlyChallengeApplicationStoreHourRepository {

    boolean isChallengeApplicationStoreOpen(Long reviewStoreId);
}
