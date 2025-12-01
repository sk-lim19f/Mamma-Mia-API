package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "store_facility",
    indexes = @Index(name = "idx_store_facility", columnList = "store_id, facility_id"))
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyStoreFacility {

    @EmbeddedId
    private ReadOnlyStoreFacilityId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("storeId")
    @JoinColumn(name = "store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_facility_store"))
    private ReadOnlyStore readOnlyStore;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("facilityId")
    @JoinColumn(name = "facility_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_facility_facility"))
    private ReadOnlyFacility readOnlyFacility;
}
