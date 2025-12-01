package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyStation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReadOnlyStationRepository extends JpaRepository<ReadOnlyStation, Long> {
}
