package org.mammamia.store.query.domain.service.dto;

public record GetNearByStoreOutput(
    Long storeId,
    String name,
    String address,
    String category,
    double latitude,
    double longitude,
    double distanceMeters,
    Integer totalLike,
    Boolean parking,
    Boolean takeout,
    Boolean delivery,
    String imageUrl,
    Boolean isOpen
) {
}
