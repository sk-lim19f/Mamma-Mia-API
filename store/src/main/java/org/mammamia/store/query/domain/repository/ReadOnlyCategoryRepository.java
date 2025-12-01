package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReadOnlyCategoryRepository extends JpaRepository<ReadOnlyCategory, Long> {
}
