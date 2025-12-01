package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyStore;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReadOnlyStoreRepository extends JpaRepository<ReadOnlyStore, Long> {

    @EntityGraph(attributePaths = "readOnlyCategory")
    Optional<ReadOnlyStore> findWithCategoryById(Long id);
}
