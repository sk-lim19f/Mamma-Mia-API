package org.mammamia.store.command.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(
    name = "store_facility",
    uniqueConstraints = @UniqueConstraint(name = "uk_store_facility", columnNames = {"store_id", "facility_id"}),
    indexes = @Index(name = "idx_store_facility", columnList = "store_id, facility_id")
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StoreFacility {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_facility_store"))
    private Store store;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "facility_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_facility_facility"))
    private Facility facility;
}
