package org.mammamia.store.command.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreInput;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreInput.RegisterChallengeStoreInputBusinessHour;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreInput.RegisterChallengeStoreInputFacility;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreInput.RegisterChallengeStoreInputMenu;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.util.List;

@Schema(description = "도전 맛집 등록")
public record RegisterChallengeStoreRequest(
    @Schema(description = "가게 이름", requiredMode = Schema.RequiredMode.REQUIRED)
    String name,
    @Schema(description = "주소", requiredMode = Schema.RequiredMode.REQUIRED)
    String address,
    @Schema(description = "카테고리", requiredMode = Schema.RequiredMode.REQUIRED)
    String category,
    @Schema(description = "추천 코멘트", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    String comment,
    @Schema(description = "위도", requiredMode = Schema.RequiredMode.REQUIRED)
    double latitude,
    @Schema(description = "경도", requiredMode = Schema.RequiredMode.REQUIRED)
    double longitude,

    @Schema(description = "메뉴 목록")
    List<RegisterChallengeStoreRequestMenu> registerChallengeStoreMenus,
    @Schema(description = "편의시설 정보")
    RegisterChallengeStoreRequestFacility facilities,
    @Schema(description = "요일별 영업시간(최대 7개)")
    List<RegisterChallengeStoreRequestBusinessHour> registerChallengeStoreBusinessHours
) {
    public RegisterChallengeStoreInput toInput() {
        return new RegisterChallengeStoreInput(
            name,
            address,
            category,
            comment,
            latitude,
            longitude,
            registerChallengeStoreMenus.stream()
                .map(it -> new RegisterChallengeStoreInputMenu(
                    it.name(),
                    it.price()
                ))
                .toList(),
            new RegisterChallengeStoreInputFacility(
                facilities.parking(),
                facilities.takeout(),
                facilities.delivery(),
                facilities.indoorRestroom(),
                facilities.outdoorRestroom(),
                facilities.groupSeating()
            ),
            registerChallengeStoreBusinessHours.stream()
                .map(it -> new RegisterChallengeStoreInputBusinessHour(
                    it.dayOfWeek(),
                    it.mode(),
                    it.hasBreak(),
                    it.openTime(),
                    it.closeTime(),
                    it.closesNextDay(),
                    it.breakStart(),
                    it.breakEnd(),
                    it.lastOrder()
                ))
                .toList()
        );
    }

    public record RegisterChallengeStoreRequestMenu(
        @Schema(description = "메뉴 이름", requiredMode = Schema.RequiredMode.REQUIRED)
        String name,
        @Schema(description = "가격", requiredMode = Schema.RequiredMode.REQUIRED, example = "12000")
        Integer price
    ) {
    }

    public record RegisterChallengeStoreRequestFacility(
        @Schema(description = "주차 가능 여부")
        Boolean parking,
        @Schema(description = "포장 가능 여부")
        Boolean takeout,
        @Schema(description = "배달 가능 여부")
        Boolean delivery,
        @Schema(description = "내부 화장실 보유")
        Boolean indoorRestroom,
        @Schema(description = "외부 화장실 보유")
        Boolean outdoorRestroom,
        @Schema(description = "단체석 보유")
        Boolean groupSeating
    ) {
    }

    public record RegisterChallengeStoreRequestBusinessHour(
        @Schema(description = "요일", requiredMode = Schema.RequiredMode.REQUIRED)
        DayOfWeek dayOfWeek,
        @Schema(description = "영업 모드(CLOSED/OPEN_24H/OPEN_RANGE)", requiredMode = Schema.RequiredMode.REQUIRED)
        String mode,
        @Schema(description = "브레이크 타임 여부")
        Boolean hasBreak,
        @Schema(description = "오픈 시간 (OPEN_RANGE일 때 필수)", example = "11:00")
        String openTime,
        @Schema(description = "마감 시간 (OPEN_RANGE일 때 필수)", example = "22:00")
        String closeTime,
        @Schema(description = "익일 마감 여부 (예: 18:00~02:00)")
        Boolean closesNextDay,
        @Schema(description = "브레이크 시작 (hasBreak=true일 때 필수)", example = "15:00")
        String breakStart,
        @Schema(description = "브레이크 종료 (hasBreak=true일 때 필수)", example = "17:00")
        String breakEnd,
        @Schema(description = "라스트 오더(선택, close 이전)", example = "21:30")
        String lastOrder
    ) {
    }
}
