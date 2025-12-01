package org.mammamia.store.query.domain.repository;

import org.mammamia.store.query.domain.entity.ReadOnlyStoreLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReadOnlyStoreLikeRepository extends JpaRepository<ReadOnlyStoreLike, Long> {

    @Query("SELECT CAST(COUNT(l) AS int) FROM ReadOnlyStoreLike l WHERE l.memberId = :memberId AND l.likeType = :likeType")
    Integer countByMemberIdAndLikeType(@Param("memberId") Long memberId, @Param("likeType") String likeType);

    boolean existsByMemberIdAndStoreIdAndLikeType(Long memberId, Long storeId, String likeType);
}
