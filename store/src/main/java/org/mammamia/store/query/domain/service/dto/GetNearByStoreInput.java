package org.mammamia.store.query.domain.service.dto;

import java.util.List;

public record GetNearByStoreInput(
    Double userLatitude,
    Double userLongitude,
    Double minLatitude,
    Double maxLatitude,
    Double minLongitude,
    Double maxLongitude,
    Integer size,
    StoreCursorInput storeCursorInput,
    Boolean isOpen,
    Integer minPrice,
    Integer maxPrice,
    List<String> category
) {
}
