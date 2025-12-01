package org.mammamia.member.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetMyMammaMiaStoreOutput;

import java.util.List;
import java.util.stream.Collectors;

public record GetMyMammaMiaStoreResponse(
    Long storeId,
    String storeName,
    String categoryName,
    String imageUrl,
    Double distanceToStationMeters,
    Boolean openNow,
    Long likeId
) {
    public static GetMyMammaMiaStoreResponse from(GetMyMammaMiaStoreOutput output) {
        return new GetMyMammaMiaStoreResponse(
            output.storeId(),
            output.storeName(),
            output.categoryName(),
            output.imageUrl(),
            output.distanceToStationMeters(),
            output.openNow(),
            output.likeId()
        );
    }

    public static List<GetMyMammaMiaStoreResponse> from(List<GetMyMammaMiaStoreOutput> output) {
        return output.stream().map(GetMyMammaMiaStoreResponse::from).collect(Collectors.toList());
    }
}
