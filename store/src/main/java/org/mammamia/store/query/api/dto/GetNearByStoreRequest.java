package org.mammamia.store.query.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreInput;
import org.mammamia.store.query.domain.service.dto.StoreCursorInput;

import java.util.List;

@Schema(description = "근처 가게 조회 요청")
public record GetNearByStoreRequest(
    @Schema(description = "사용자 위도", requiredMode = Schema.RequiredMode.REQUIRED, example = "37.123456")
    Double userLatitude,
    @Schema(description = "사용자 경도", requiredMode = Schema.RequiredMode.REQUIRED, example = "127.123456")
    Double userLongitude,
    @Schema(description = "최소 위도", requiredMode = Schema.RequiredMode.REQUIRED, example = "37.000000")
    Double minLatitude,
    @Schema(description = "최대 위도", requiredMode = Schema.RequiredMode.REQUIRED, example = "37.200000")
    Double maxLatitude,
    @Schema(description = "최소 경도", requiredMode = Schema.RequiredMode.REQUIRED, example = "127.000000")
    Double minLongitude,
    @Schema(description = "최대 경도", requiredMode = Schema.RequiredMode.REQUIRED, example = "127.200000")
    Double maxLongitude,
    @Schema(description = "페이지 크기", example = "10")
    Integer size,
    @Schema(description = "마지막 가게와의 거리", example = "1.234")
    Double lastDistance,
    @Schema(description = "마지막 가게 ID", example = "123")
    Long lastStoreId,
    @Schema(description = "영업 중 여부", example = "true")
    Boolean isOpen,
    @Schema(description = "최소 가격", example = "10000")
    Integer minPrice,
    @Schema(description = "최대 가격", example = "20000")
    Integer maxPrice,
    @Schema(description = "카테고리 목록", example = "한식,일식")
    List<String> category
) {
    public GetNearByStoreInput toInput() {
        return new GetNearByStoreInput(
            userLatitude,
            userLongitude,
            minLatitude,
            maxLatitude,
            minLongitude,
            maxLongitude,
            size,
            new StoreCursorInput(
                lastStoreId,
                lastDistance
            ),
            isOpen,
            minPrice,
            maxPrice,
            category
        );
    }
}
