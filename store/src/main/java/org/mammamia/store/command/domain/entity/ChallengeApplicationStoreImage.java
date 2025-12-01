package org.mammamia.store.command.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "challenge_application_store_image",
    indexes = @Index(name = "idx_challenge_application_store_image_store_sort", columnList = "challenge_application_store_id, sort_order"))
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChallengeApplicationStoreImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "challenge_application_store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_challenge_application_store_image_store"))
    private ChallengeApplicationStore challengeApplicationStore;

    @Column(nullable = false, columnDefinition = "text")
    private String imageUrl;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    public ChallengeApplicationStoreImage(ChallengeApplicationStore challengeApplicationStore, String imageUrl, Integer sortOrder) {
        this.challengeApplicationStore = challengeApplicationStore;
        this.imageUrl = imageUrl;
        this.sortOrder = sortOrder;
    }
}
