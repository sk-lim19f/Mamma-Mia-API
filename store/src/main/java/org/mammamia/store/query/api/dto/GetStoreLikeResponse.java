package org.mammamia.store.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetStoreLikeOutput;

public record GetStoreLikeResponse(
    boolean isLike
) {
    public static GetStoreLikeResponse from(GetStoreLikeOutput output) {
        return new GetStoreLikeResponse(output.isLike());
    }
}
