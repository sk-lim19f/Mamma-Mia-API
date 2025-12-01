package org.mammamia.store.command.domain.service.dto;

public record RegisterChallengeStoreOutput(
    Long reviewStoreId
) {
    public static RegisterChallengeStoreOutput from(Long reviewStoreId) {
        return new RegisterChallengeStoreOutput(reviewStoreId);
    }
}
