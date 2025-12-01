package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "store_bookmark",
    uniqueConstraints = @UniqueConstraint(
        name = "store_bookmark_member_id_store_id_key",
        columnNames = {"member_id", "store_id"}
    )
)
@Getter
public class ReadOnlyStoreBookmark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "member_id", nullable = false)
    private Long memberId;

    @Column(name = "store_id", nullable = false)
    private Long storeId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected ReadOnlyStoreBookmark() {
    }

    public ReadOnlyStoreBookmark(Long memberId, Long storeId) {
        this.memberId = memberId;
        this.storeId = storeId;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
