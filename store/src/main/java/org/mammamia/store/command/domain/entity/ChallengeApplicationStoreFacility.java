package org.mammamia.store.command.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(
    name = "challenge_application_store_facility",
    uniqueConstraints = @UniqueConstraint(name = "uk_challenge_application_store_facility", columnNames = {"challenge_application_store_id", "facility_id"}),
    indexes = @Index(name = "idx_store_facility", columnList = "challenge_application_store_id, facility_id")
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChallengeApplicationStoreFacility {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "challenge_application_store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_challenge_application_store_facility_store"))
    private ChallengeApplicationStore challengeApplicationStore;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "facility_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_facility_facility"))
    private Facility facility;

    public ChallengeApplicationStoreFacility(ChallengeApplicationStore challengeApplicationStore, Facility facility) {
        this.challengeApplicationStore = challengeApplicationStore;
        this.facility = facility;
    }
}
