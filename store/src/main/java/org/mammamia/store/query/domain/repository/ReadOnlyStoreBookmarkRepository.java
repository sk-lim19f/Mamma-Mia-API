package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyStoreBookmark;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReadOnlyStoreBookmarkRepository extends JpaRepository<ReadOnlyStoreBookmark, Long> {
    boolean existsByMemberIdAndStoreId(Long memberId, Long memberId1);
}
