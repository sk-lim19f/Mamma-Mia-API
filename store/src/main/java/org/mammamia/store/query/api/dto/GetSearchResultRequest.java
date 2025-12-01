package org.mammamia.store.query.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.store.query.domain.service.dto.GetSearchResultInput;

@Schema(description = "검색 요청")
public record GetSearchResultRequest(
    @Schema(description = "검색 키워드", requiredMode = Schema.RequiredMode.REQUIRED, example = "맛집")
    String keyword
) {
    public GetSearchResultInput toInput() {
        return new GetSearchResultInput(
            keyword
        );
    }
}
