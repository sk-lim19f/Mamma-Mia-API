package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyStoreImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReadOnlyStoreImageRepository extends JpaRepository<ReadOnlyStoreImage, Long> {

    List<ReadOnlyStoreImage> findByReadOnlyStoreId(Long storeId);
}
