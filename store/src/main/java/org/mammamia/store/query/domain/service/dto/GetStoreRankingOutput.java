package org.mammamia.store.query.domain.service.dto;

public record GetStoreRankingOutput(
    Integer rank,
    Long storeId,
    String name,
    String category,
    int likes,
    String mainImage
) {
}
