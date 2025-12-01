package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyStoreHour;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReadOnlyStoreHourRepository extends JpaRepository<ReadOnlyStoreHour, Long> {

    List<ReadOnlyStoreHour> findByReadOnlyStoreId(Long storeId);
}
