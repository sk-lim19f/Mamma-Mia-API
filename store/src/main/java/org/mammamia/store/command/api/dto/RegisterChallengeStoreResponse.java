package org.mammamia.store.command.api.dto;

import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreOutput;

public record RegisterChallengeStoreResponse(
    Long reviewStoreId
) {
    public static RegisterChallengeStoreResponse from(RegisterChallengeStoreOutput output) {
        return new RegisterChallengeStoreResponse(
            output.reviewStoreId()
        );
    }
}
