package org.mammamia.member.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetMyRegisteredChallengeStoreOutput;

public record GetMyRegisteredChallengeStoreResponse(
    Long storeId,
    String name,
    String status,
    String category,
    String imageUrl
) {
    public static GetMyRegisteredChallengeStoreResponse of(GetMyRegisteredChallengeStoreOutput output) {
        return new GetMyRegisteredChallengeStoreResponse(
            output.storeId(),
            output.name(),
            output.status(),
            output.category(),
            output.imageUrl()
        );
    }
}
