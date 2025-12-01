package org.mammamia.store.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetStoreRankingInput;

public record GetStoreRankingRequest(
    String status,
    String type
) {
    public GetStoreRankingInput toInput() {
        return new GetStoreRankingInput(
            status,
            type
        );
    }
}
