package org.mammamia.store.command.domain.repository;

import org.mammamia.store.command.domain.entity.Store;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreRepository extends JpaRepository<Store, Long> {
}
