package org.mammamia.store.command.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "가게 좋아요 요청 DTO")
public record ApplyStoreLikeRequest(
    @Schema(description = "가게 ID", example = "100")
    Long storeId
) {
}
