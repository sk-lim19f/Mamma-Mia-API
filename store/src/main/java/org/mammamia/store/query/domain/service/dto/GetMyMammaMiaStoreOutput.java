package org.mammamia.store.query.domain.service.dto;

public record GetMyMammaMiaStoreOutput(
    Long storeId,
    String storeName,
    String categoryName,
    String imageUrl,
    Double distanceToStationMeters,
    Boolean openNow,
    Long likeId
) {
}
