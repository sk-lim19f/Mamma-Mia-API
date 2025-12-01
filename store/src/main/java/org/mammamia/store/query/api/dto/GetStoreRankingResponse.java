package org.mammamia.store.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetStoreRankingOutput;

public record GetStoreRankingResponse(
    Integer rank,
    Long storeId,
    String name,
    String category,
    int likes,
    String mainImage
) {
    public static GetStoreRankingResponse of(GetStoreRankingOutput output) {
        return new GetStoreRankingResponse(
            output.rank(),
            output.storeId(),
            output.name(),
            output.category(),
            output.likes(),
            output.mainImage()
        );
    }
}
