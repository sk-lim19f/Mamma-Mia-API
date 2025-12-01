package org.mammamia.store.query.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreOutput;
import org.mammamia.store.query.domain.service.dto.GetUnifiedRankOutput;
import org.mammamia.store.query.domain.type.RankType;

import java.util.Map;

public record GetNearByResponse(
    @Schema(description = "가게 ID", requiredMode = Schema.RequiredMode.REQUIRED)
    Long storeId,
    @Schema(description = "가게 이름", requiredMode = Schema.RequiredMode.REQUIRED)
    String name,
    @Schema(description = "주소", requiredMode = Schema.RequiredMode.REQUIRED)
    String address,
    @Schema(description = "카테고리", requiredMode = Schema.RequiredMode.REQUIRED)
    String category,
    @Schema(description = "위도", requiredMode = Schema.RequiredMode.REQUIRED)
    double latitude,
    @Schema(description = "경도", requiredMode = Schema.RequiredMode.REQUIRED)
    double longitude,
    @Schema(description = "현재 위치로부터의 거리(미터)", requiredMode = Schema.RequiredMode.REQUIRED)
    double distanceMeters,
    @Schema(description = "전체 좋아요 수", nullable = true)
    Integer totalLike,
    @Schema(description = "주차 가능 여부", nullable = true)
    Boolean parking,
    @Schema(description = "포장 가능 여부", nullable = true)
    Boolean takeout,
    @Schema(description = "배달 가능 여부", nullable = true)
    Boolean delivery,
    @Schema(description = "대표 이미지 URL", nullable = true)
    String imageUrl,
    @Schema(
        description = "랭킹 정보 (주간/월간)",
        example = "{ \"WEEKLY\": 10, \"MONTHLY\": 5 }",
        requiredMode = Schema.RequiredMode.REQUIRED)
    Map<RankType, Integer> ranks,
    @Schema(description = "영업 중 여부", example = "true")
    Boolean isOpen
) {
    public static GetNearByResponse of(
        GetNearByStoreOutput storeOutput, GetUnifiedRankOutput unifiedRankOutput) {
        return new GetNearByResponse(
            storeOutput.storeId(),
            storeOutput.name(),
            storeOutput.address(),
            storeOutput.category(),
            storeOutput.latitude(),
            storeOutput.longitude(),
            storeOutput.distanceMeters(),
            storeOutput.totalLike(),
            storeOutput.parking(),
            storeOutput.takeout(),
            storeOutput.delivery(),
            storeOutput.imageUrl(),
            unifiedRankOutput.ranks(),
            storeOutput.isOpen()
        );
    }
}
