package org.mammamia.store.query.domain.entity;

import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@Embeddable
public class ReadOnlyStoreFacilityId implements Serializable {
    private Long storeId;
    private Long facilityId;
}
