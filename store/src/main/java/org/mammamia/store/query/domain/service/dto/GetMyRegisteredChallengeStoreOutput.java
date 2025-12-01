package org.mammamia.store.query.domain.service.dto;

public record GetMyRegisteredChallengeStoreOutput(
    Long storeId,
    String name,
    String status,
    String category,
    String imageUrl
) {
    public static GetMyRegisteredChallengeStoreOutput of(
        Long storeId,
        String name,
        String status,
        String category,
        String imageUrl
    ) {
        return new GetMyRegisteredChallengeStoreOutput(
            storeId,
            name,
            status,
            category,
            imageUrl
        );
    }
}
