package org.mammamia.store.command.domain.repository;

import org.mammamia.store.command.domain.entity.StoreLike;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface StoreLikeRepository extends JpaRepository<StoreLike, Long> {
    boolean existsByMemberIdAndStoreIdAndLikeType(Long memberId, Long storeId, String likeType);

    long countByStoreId(Long storeId);

    long countByStoreIdAndCreatedAtBetween(Long storeId, LocalDateTime start, LocalDateTime end);

    @Query("""
        SELECT sl.storeId AS storeId,
               COUNT(sl.id) AS likesCount
        FROM StoreLike sl
        WHERE sl.likeType = :likeType
          AND sl.createdAt >= :startDateTime
          AND sl.createdAt < :endDateTime
        GROUP BY sl.storeId
        ORDER BY likesCount DESC, sl.storeId ASC
        """)
    List<RankingAggregate> aggregateLikesByStoreAndLikeType(
        @Param("likeType") String likeType,
        @Param("startDateTime") LocalDateTime startDateTime,
        @Param("endDateTime") LocalDateTime endDateTime,
        Pageable pageable
    );

    Optional<StoreLike> findByMemberId(Long memberId);

    interface RankingAggregate {
        Long getStoreId();

        Long getLikesCount();
    }
}
