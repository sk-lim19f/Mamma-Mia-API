package org.mammamia.store.command.domain.repository;

import org.mammamia.store.command.domain.entity.StoreBookmark;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoreBookmarkRepository extends JpaRepository<StoreBookmark, Long> {
    boolean existsByMemberIdAndStoreId(Long memberId, Long storeId);

    void deleteByMemberIdAndStoreId(Long memberId, Long storeId);
}
