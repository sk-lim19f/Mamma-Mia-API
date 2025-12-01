package org.mammamia.store.query.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.store.query.domain.service.dto.GetStoreDetailOutput;
import org.mammamia.store.query.domain.service.dto.GetStoreDetailOutput.GetStoreDetailOutputBusinessHour;
import org.mammamia.store.query.domain.service.dto.GetStoreDetailOutput.GetStoreDetailOutputFacility;
import org.mammamia.store.query.domain.service.dto.GetStoreDetailOutput.GetStoreDetailOutputMenu;
import org.mammamia.store.query.domain.type.DayOfWeek;
import org.mammamia.store.query.domain.type.PriceRange;
import org.mammamia.store.query.domain.type.RankType;

import java.time.format.DateTimeFormatter;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public record GetStoreDetailResponse(
    @Schema(description = "가게 ID", requiredMode = Schema.RequiredMode.REQUIRED)
    Long storeId,
    @Schema(description = "가게 상태", requiredMode = Schema.RequiredMode.REQUIRED)
    String status,
    @Schema(description = "가게 이름", requiredMode = Schema.RequiredMode.REQUIRED)
    String name,
    @Schema(description = "코멘트", requiredMode = Schema.RequiredMode.REQUIRED)
    String comment,
    @Schema(description = "카테고리", requiredMode = Schema.RequiredMode.REQUIRED)
    String category,
    @Schema(description = "주소", requiredMode = Schema.RequiredMode.REQUIRED)
    String address,
    @Schema(description = "위도", requiredMode = Schema.RequiredMode.REQUIRED)
    Double latitude,
    @Schema(description = "경도", requiredMode = Schema.RequiredMode.REQUIRED)
    Double longitude,
    @Schema(description = "가게 이미지 URL 목록", requiredMode = Schema.RequiredMode.REQUIRED)
    List<String> images,
    @Schema(description = "영업 시간 정보", requiredMode = Schema.RequiredMode.REQUIRED)
    List<GetStoreDetailResponseBusinessHour> businessHours,
    @Schema(description = "편의 시설 여부", requiredMode = Schema.RequiredMode.REQUIRED)
    GetStoreDetailResponseFacility facilities,
    @Schema(description = "가격대", requiredMode = Schema.RequiredMode.REQUIRED)
    PriceRange priceRange,
    @Schema(description = "가장 가까운 지하철 역 정보", nullable = true)
    GetStoreDetailResponseStation station,
    @Schema(description = "좋아요 집계 정보", nullable = true)
    GetStoreDetailResponseLike likes,
    @Schema(description = "메뉴 목록", requiredMode = Schema.RequiredMode.REQUIRED)
    List<GetStoreDetailResponseMenu> menus,
    @Schema(
        description = "랭킹 정보 (주간/월간)",
        example = "{ \"WEEKLY\": 10, \"MONTHLY\": 5 }",
        requiredMode = Schema.RequiredMode.REQUIRED)
    Map<RankType, Integer> ranks
) {
    public static GetStoreDetailResponse of(GetStoreDetailOutput output) {
        Map<RankType, Integer> ranks = new EnumMap<>(RankType.class);
        ranks.put(RankType.WEEKLY, output.ranking().weeklyRank());
        ranks.put(RankType.MONTHLY, output.ranking().monthlyRank());

        return new GetStoreDetailResponse(
            output.storeId(),
            output.status(),
            output.name(),
            output.comment(),
            output.category(),
            output.address(),
            output.latitude(),
            output.longitude(),
            output.imageUrls(),
            output.businessHours().stream().map(GetStoreDetailResponseBusinessHour::of).toList(),
            GetStoreDetailResponseFacility.of(output.facilities()),
            output.priceRange(),
            output.nearestStation() == null
                ? null
                : new GetStoreDetailResponseStation(
                output.nearestStation().name(),
                output.nearestStation().distanceMeters()),
            output.likes() == null
                ? null
                : new GetStoreDetailResponseLike(
                output.likes().total(),
                output.likes().weekly(),
                output.likes().monthly()),
            output.menus().stream().map(GetStoreDetailResponseMenu::of).toList(),
            ranks);
    }

    public record GetStoreDetailResponseFacility(
        boolean parking,
        boolean takeout,
        boolean delivery,
        boolean indoorRestroom,
        boolean outdoorRestroom,
        boolean groupSeating
    ) {
        public static GetStoreDetailResponseFacility of(GetStoreDetailOutputFacility facilities) {
            if (facilities == null) {
                return new GetStoreDetailResponseFacility(false, false, false, false, false, false);
            }

            return new GetStoreDetailResponseFacility(
                facilities.parking(),
                facilities.takeout(),
                facilities.delivery(),
                facilities.indoorRestroom(),
                facilities.outdoorRestroom(),
                facilities.groupSeating()
            );
        }
    }

    public record GetStoreDetailResponseBusinessHour(
        @Schema(description = "요일", requiredMode = Schema.RequiredMode.REQUIRED)
        DayOfWeek dayOfWeek,
        @Schema(description = "오픈 시간", nullable = true, example = "10:00")
        String openTime,
        @Schema(description = "마감 시간", nullable = true, example = "22:00")
        String closeTime,
        @Schema(description = "휴게 시작 시간", nullable = true, example = "15:00")
        String breakStart,
        @Schema(description = "휴게 종료 시간", nullable = true, example = "17:00")
        String breakEnd,
        @Schema(description = "마지막 주문 시간", nullable = true, example = "21:30")
        String lastOrder,
        @Schema(description = "휴무 여부", requiredMode = Schema.RequiredMode.REQUIRED)
        boolean isClosed
    ) {
        private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

        public static GetStoreDetailResponseBusinessHour of(GetStoreDetailOutputBusinessHour outPutGetStoreDetailOutputBusinessHour) {
            return new GetStoreDetailResponseBusinessHour(
                outPutGetStoreDetailOutputBusinessHour.dayOfWeek(),
                Optional.ofNullable(outPutGetStoreDetailOutputBusinessHour.openTime())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                Optional.ofNullable(outPutGetStoreDetailOutputBusinessHour.closeTime())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                Optional.ofNullable(outPutGetStoreDetailOutputBusinessHour.breakStart())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                Optional.ofNullable(outPutGetStoreDetailOutputBusinessHour.breakEnd())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                Optional.ofNullable(outPutGetStoreDetailOutputBusinessHour.lastOrder())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                outPutGetStoreDetailOutputBusinessHour.isClosed()
            );
        }
    }

    public record GetStoreDetailResponseStation(
        @Schema(description = "지하철 역 이름", requiredMode = Schema.RequiredMode.REQUIRED)
        String name,
        @Schema(description = "가게로부터의 거리(미터)", requiredMode = Schema.RequiredMode.REQUIRED)
        double distanceMeters
    ) {
    }

    public record GetStoreDetailResponseLike(
        @Schema(description = "전체 좋아요 수", nullable = true)
        Long total,
        @Schema(description = "주간 좋아요 수", nullable = true)
        Long weekly,
        @Schema(description = "월간 좋아요 수", nullable = true)
        Long monthly
    ) {
    }

    public record GetStoreDetailResponseMenu(
        @Schema(description = "메뉴 이름", requiredMode = Schema.RequiredMode.REQUIRED)
        String name,
        @Schema(description = "가격", requiredMode = Schema.RequiredMode.REQUIRED)
        Integer price,
        @Schema(description = "메뉴 이미지 URL", requiredMode = Schema.RequiredMode.REQUIRED)
        String imageUrl
    ) {
        public static GetStoreDetailResponseMenu of(GetStoreDetailOutputMenu outPutGetStoreDetailOutputMenu) {
            return new GetStoreDetailResponseMenu(outPutGetStoreDetailOutputMenu.name(), outPutGetStoreDetailOutputMenu.price(), outPutGetStoreDetailOutputMenu.imageUrl());
        }
    }
}
