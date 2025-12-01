package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.common.config.BaseEntity;
import org.mammamia.store.query.domain.type.RankType;

import java.time.LocalDate;

@Getter
@Entity
@Table(name = "ranking_snapshot")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyRankingSnapshot extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "store_id", nullable = false)
    private Long storeId;

    @Column(nullable = false)
    @Convert(converter = RankType.EntityEnumConverter.class)
    private RankType type;

    @Column(name = "period_start", nullable = false)
    private LocalDate periodStart;

    @Column(name = "period_end", nullable = false)
    private LocalDate periodEnd;

    @Column(name = "likes_count", nullable = false)
    private int likesCount;

    private Integer rank;

    public ReadOnlyRankingSnapshot(Long storeId, RankType type, LocalDate periodStart, LocalDate periodEnd, int likesCount, Integer rank) {
        this.storeId = storeId;
        this.type = type;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.likesCount = likesCount;
        this.rank = rank;
    }
}
