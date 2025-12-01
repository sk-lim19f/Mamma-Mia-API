package org.mammamia.store.query.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.store.query.domain.service.dto.StoreCursorInput;

import java.util.List;

@Schema(description = "근처 가게 조회 응답")
public record GetNearByStoreResponses(
    @Schema(description = "가게 목록")
    List<GetNearByResponse> items,
    @Schema(description = "다음 페이지 여부", example = "true")
    boolean hasNext,
    @Schema(description = "커서 ID", example = "123")
    Long cursorId,
    @Schema(description = "마지막 가게와의 거리", example = "1.234")
    Double lastDistance
) {
    public static GetNearByStoreResponses of(
        List<GetNearByResponse> items,
        StoreCursorInput cursor,
        boolean hasNext
    ) {
        if (!hasNext) {
            return new GetNearByStoreResponses(items, false, null, null);
        }

        return new GetNearByStoreResponses(
            items,
            true,
            cursor.lastStoreId(),
            cursor.lastDistance()
        );
    }
}
