package org.mammamia.store.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetStoreLikeInput;

public record GetStoreLikeRequest(
    Long storeId
) {
    public GetStoreLikeInput toInput() {
        return new GetStoreLikeInput(
            storeId
        );
    }
}
