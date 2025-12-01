package org.mammamia.store.command.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.common.config.BaseEntity;

@Getter
@Table(name = "challenge_application_store_menu")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChallengeApplicationStoreMenu extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "challenge_application_store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_challenge_application_store_menu"))
    private ChallengeApplicationStore challengeApplicationStore;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private Integer price;

    @Column(nullable = false, columnDefinition = "text")
    private String imageUrl;

    public ChallengeApplicationStoreMenu(ChallengeApplicationStore challengeApplicationStore, String name, Integer price, String imageUrl) {
        this.challengeApplicationStore = challengeApplicationStore;
        this.name = name;
        this.price = price;
        this.imageUrl = imageUrl;
    }
}
