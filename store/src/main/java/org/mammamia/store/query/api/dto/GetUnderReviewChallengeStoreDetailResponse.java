package org.mammamia.store.query.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput;
import org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput.GetUnderReviewChallengeStoreDetailOutputBusinessHour;
import org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput.GetUnderReviewChallengeStoreDetailOutputFacility;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import static org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput.GetUnderReviewChallengeStoreDetailOutputMenu;
import static org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput.GetUnderReviewChallengeStoreDetailOutputStation;

public record GetUnderReviewChallengeStoreDetailResponse(
    @Schema(description = "가게 ID", requiredMode = Schema.RequiredMode.REQUIRED)
    Long reviewStoreId,
    @Schema(description = "가게 상태", requiredMode = Schema.RequiredMode.REQUIRED)
    String reviewStatus,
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
    List<GetUnderReviewChallengeStoreDetailResponseBusinessHour> businessHours,
    @Schema(description = "편의 시설 여부", requiredMode = Schema.RequiredMode.REQUIRED)
    GetUnderReviewChallengeStoreDetailResponseFacility facilities,
    @Schema(description = "가장 가까운 지하철 역 정보", nullable = true)
    GetUnderReviewChallengeStoreDetailResponseStation station,
    @Schema(description = "메뉴 목록", requiredMode = Schema.RequiredMode.REQUIRED)
    List<GetUnderReviewChallengeStoreDetailResponseMenu> menus
) {
    public static GetUnderReviewChallengeStoreDetailResponse of(GetUnderReviewChallengeStoreDetailOutput output) {
        return new GetUnderReviewChallengeStoreDetailResponse(
            output.reviewStoreId(),
            output.reviewStatus(),
            output.name(),
            output.comment(),
            output.category(),
            output.address(),
            output.latitude(),
            output.longitude(),
            output.imageUrls(),
            output.businessHours().stream().map(GetUnderReviewChallengeStoreDetailResponseBusinessHour::of).toList(),
            GetUnderReviewChallengeStoreDetailResponseFacility.of(output.facilities()),
            GetUnderReviewChallengeStoreDetailResponseStation.of(output.nearestStation()),
            output.menus().stream().map(GetUnderReviewChallengeStoreDetailResponseMenu::of).toList()
        );
    }

    public record GetUnderReviewChallengeStoreDetailResponseFacility(
        boolean parking,
        boolean takeout,
        boolean delivery,
        boolean indoorRestroom,
        boolean outdoorRestroom,
        boolean groupSeating
    ) {
        public static GetUnderReviewChallengeStoreDetailResponseFacility of(GetUnderReviewChallengeStoreDetailOutputFacility facilities) {
            if (facilities == null) {
                return new GetUnderReviewChallengeStoreDetailResponseFacility(false, false, false, false, false, false);
            }

            return new GetUnderReviewChallengeStoreDetailResponseFacility(
                facilities.parking(),
                facilities.takeout(),
                facilities.delivery(),
                facilities.indoorRestroom(),
                facilities.outdoorRestroom(),
                facilities.groupSeating()
            );
        }
    }

    public record GetUnderReviewChallengeStoreDetailResponseBusinessHour(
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

        public static GetUnderReviewChallengeStoreDetailResponseBusinessHour of(GetUnderReviewChallengeStoreDetailOutputBusinessHour output) {
            return new GetUnderReviewChallengeStoreDetailResponseBusinessHour(
                output.dayOfWeek(),
                Optional.ofNullable(output.openTime())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                Optional.ofNullable(output.closeTime())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                Optional.ofNullable(output.breakStart())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                Optional.ofNullable(output.breakEnd())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                Optional.ofNullable(output.lastOrder())
                    .map(TIME_FORMATTER::format)
                    .orElse(null),
                output.isClosed()
            );
        }
    }

    public record GetUnderReviewChallengeStoreDetailResponseStation(
        @Schema(description = "지하철 역 이름", requiredMode = Schema.RequiredMode.REQUIRED)
        String name,
        @Schema(description = "가게로부터의 거리(미터)", requiredMode = Schema.RequiredMode.REQUIRED)
        double distanceMeters
    ) {
        public static GetUnderReviewChallengeStoreDetailResponseStation of(GetUnderReviewChallengeStoreDetailOutputStation output) {
            return new GetUnderReviewChallengeStoreDetailResponseStation(
                output.name(),
                output.distanceMeters()
            );
        }
    }

    public record GetUnderReviewChallengeStoreDetailResponseMenu(
        @Schema(description = "메뉴 이름", requiredMode = Schema.RequiredMode.REQUIRED)
        String name,
        @Schema(description = "가격", requiredMode = Schema.RequiredMode.REQUIRED)
        Integer price,
        @Schema(description = "메뉴 이미지 URL", requiredMode = Schema.RequiredMode.REQUIRED)
        String imageUrl
    ) {
        public static GetUnderReviewChallengeStoreDetailResponseMenu of(GetUnderReviewChallengeStoreDetailOutputMenu output) {
            return new GetUnderReviewChallengeStoreDetailResponseMenu(
                output.name(),
                output.price(),
                output.imageUrl()
            );
        }
    }
}
