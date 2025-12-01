package org.mammamia.store.query.domain.service.dto;

public record GetMyBookmarkStoreOutput(
    Long storeId,
    String storeName,
    String categoryName,
    String imageUrl,
    Double distanceToStationMeters,
    Boolean openNow,
    Long bookmarkId
) {
}
