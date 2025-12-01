package org.mammamia.member.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetMyBookmarkStoreOutput;

import java.util.List;
import java.util.stream.Collectors;

public record GetMyBookmarkStoreResponse(
    Long storeId,
    String storeName,
    String categoryName,
    String imageUrl,
    Double distanceToStationMeters,
    Boolean openNow,
    Long bookmarkId
) {
    public static GetMyBookmarkStoreResponse from(GetMyBookmarkStoreOutput output) {
        return new GetMyBookmarkStoreResponse(
            output.storeId(),
            output.storeName(),
            output.categoryName(),
            output.imageUrl(),
            output.distanceToStationMeters(),
            output.openNow(),
            output.bookmarkId()
        );
    }

    public static List<GetMyBookmarkStoreResponse> from(List<GetMyBookmarkStoreOutput> output) {
        return output.stream().map(GetMyBookmarkStoreResponse::from).collect(Collectors.toList());
    }
}
