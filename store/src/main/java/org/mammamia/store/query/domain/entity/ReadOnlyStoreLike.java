package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "store_like",
    uniqueConstraints = @UniqueConstraint(
        name = "ux_likes_member_store_type",
        columnNames = {"member_id", "store_id", "like_type"}
    )
)
@Getter
public class ReadOnlyStoreLike {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "like_id")
    private Long id;

    @Column(name = "member_id", nullable = false)
    private Long memberId;

    @Column(name = "store_id", nullable = false)
    private Long storeId;

    @Column(name = "like_type", nullable = false, length = 20)
    private String likeType;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected ReadOnlyStoreLike() {
    }

    public ReadOnlyStoreLike(Long memberId, Long storeId, String likeType) {
        this.memberId = memberId;
        this.storeId = storeId;
        this.likeType = likeType;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
