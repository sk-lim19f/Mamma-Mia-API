package org.mammamia.store.query.domain.service.dto;

import org.mammamia.store.command.domain.type.FacilityCode;
import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStoreHour;
import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStoreMenu;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.time.LocalTime;
import java.util.List;
import java.util.Set;

public record GetUnderReviewChallengeStoreDetailOutput(
    Long reviewStoreId,
    String reviewStatus,
    String name,
    String comment,
    String category,
    String address,
    Double latitude,
    Double longitude,
    List<String> imageUrls,
    List<GetUnderReviewChallengeStoreDetailOutputBusinessHour> businessHours,
    GetUnderReviewChallengeStoreDetailOutputFacility facilities,
    List<GetUnderReviewChallengeStoreDetailOutputMenu> menus,
    GetUnderReviewChallengeStoreDetailOutputStation nearestStation
) {
    public static GetUnderReviewChallengeStoreDetailOutput of(
        Long reviewStoreId,
        String reviewStatus,
        String name,
        String comment,
        String category,
        String address,
        Double latitude,
        Double longitude,
        List<String> imageUrls,
        List<GetUnderReviewChallengeStoreDetailOutputBusinessHour> businessHours,
        GetUnderReviewChallengeStoreDetailOutputFacility facilities,
        List<GetUnderReviewChallengeStoreDetailOutputMenu> menus,
        GetUnderReviewChallengeStoreDetailOutputStation nearestStation
    ) {
        return new GetUnderReviewChallengeStoreDetailOutput(
            reviewStoreId,
            reviewStatus,
            name,
            comment,
            category,
            address,
            latitude,
            longitude,
            imageUrls,
            businessHours,
            facilities,
            menus,
            nearestStation
        );
    }

    public record GetUnderReviewChallengeStoreDetailOutputFacility(
        boolean parking,
        boolean takeout,
        boolean delivery,
        boolean indoorRestroom,
        boolean outdoorRestroom,
        boolean groupSeating
    ) {
        public static GetUnderReviewChallengeStoreDetailOutputFacility of(Set<FacilityCode> facilities) {
            return new GetUnderReviewChallengeStoreDetailOutputFacility(
                facilities.contains(FacilityCode.PARKING),
                facilities.contains(FacilityCode.TAKEOUT),
                facilities.contains(FacilityCode.DELIVERY),
                facilities.contains(FacilityCode.INDOOR_RESTROOM),
                facilities.contains(FacilityCode.OUTDOOR_RESTROOM),
                facilities.contains(FacilityCode.GROUP_SEATING)
            );
        }
    }

    public record GetUnderReviewChallengeStoreDetailOutputBusinessHour(
        DayOfWeek dayOfWeek,
        LocalTime openTime,
        LocalTime closeTime,
        LocalTime breakStart,
        LocalTime breakEnd,
        LocalTime lastOrder,
        boolean isClosed
    ) {
        public static GetUnderReviewChallengeStoreDetailOutputBusinessHour of(ReadOnlyChallengeApplicationStoreHour challengeApplicationStoreHour, boolean isClosed) {
            return new GetUnderReviewChallengeStoreDetailOutputBusinessHour(
                challengeApplicationStoreHour.getDayOfWeek(),
                challengeApplicationStoreHour.getOpenTime(),
                challengeApplicationStoreHour.getCloseTime(),
                challengeApplicationStoreHour.getBreakStart(),
                challengeApplicationStoreHour.getBreakEnd(),
                challengeApplicationStoreHour.getLastOrder(),
                isClosed
            );
        }
    }

    public record GetUnderReviewChallengeStoreDetailOutputStation(
        String name,
        double distanceMeters
    ) {
        public static GetUnderReviewChallengeStoreDetailOutputStation of(
            String name, double distanceMeters
        ) {
            return new GetUnderReviewChallengeStoreDetailOutputStation(
                name,
                distanceMeters
            );
        }
    }

    public record GetUnderReviewChallengeStoreDetailOutputMenu(
        String name,
        Integer price,
        String imageUrl
    ) {
        public static GetUnderReviewChallengeStoreDetailOutputMenu of(ReadOnlyChallengeApplicationStoreMenu menu) {
            return new GetUnderReviewChallengeStoreDetailOutputMenu(
                menu.getName(),
                menu.getPrice(),
                menu.getImageUrl()
            );
        }
    }
}
