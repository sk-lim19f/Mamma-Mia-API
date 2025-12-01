package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.store.command.domain.entity.Facility;

@Getter
@Entity
@Table(
    name = "challenge_application_store_facility",
    uniqueConstraints = @UniqueConstraint(name = "uk_challenge_application_store_facility", columnNames = {"challenge_application_store_id", "facility_id"}),
    indexes = @Index(name = "idx_store_facility", columnList = "challenge_application_store_id, facility_id")
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyChallengeApplicationStoreFacility {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "challenge_application_store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_challenge_application_store_facility_store"))
    private ReadOnlyChallengeApplicationStore readOnlyChallengeApplicationStore;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "facility_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_facility_facility"))
    private ReadOnlyFacility readOnlyFacility;

    public ReadOnlyChallengeApplicationStoreFacility(ReadOnlyChallengeApplicationStore readOnlyChallengeApplicationStore, ReadOnlyFacility readOnlyFacility) {
        this.readOnlyChallengeApplicationStore = readOnlyChallengeApplicationStore;
        this.readOnlyFacility = readOnlyFacility;
    }
}
