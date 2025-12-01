package org.mammamia.store.query.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.store.query.domain.type.RankType;

import java.util.List;
import java.util.Map;

@Schema(description = "검색 결과 응답")
public record GetSearchResultResponse(
    @Schema(description = "가게 목록")
    List<Store> stores
) {
    @Schema(description = "가게 정보")
    public record Store(
        @Schema(description = "가게 ID", requiredMode = Schema.RequiredMode.REQUIRED)
        Long storeId,
        @Schema(description = "가게 이름", requiredMode = Schema.RequiredMode.REQUIRED)
        String name,
        @Schema(description = "카테고리", requiredMode = Schema.RequiredMode.REQUIRED)
        String category,
        @Schema(description = "대표 이미지 URL")
        String imageUrl,
        @Schema(description = "랭킹 정보 (주간/월간)")
        Map<RankType, Integer> ranks
    ) {
    }
}
