package org.mammamia.store.query.domain.service.dto;

import org.mammamia.store.command.domain.type.FacilityCode;
import org.mammamia.store.query.domain.entity.ReadOnlyStoreHour;
import org.mammamia.store.query.domain.entity.ReadOnlyStoreMenu;
import org.mammamia.store.query.domain.type.DayOfWeek;
import org.mammamia.store.query.domain.type.PriceRange;

import java.time.LocalTime;
import java.util.List;
import java.util.Set;

public record GetStoreDetailOutput(
    Long storeId,
    String status,
    String name,
    String comment,
    String category,
    String address,
    Double latitude,
    Double longitude,
    List<String> imageUrls,
    List<GetStoreDetailOutputBusinessHour> businessHours,
    GetStoreDetailOutputFacility facilities,
    PriceRange priceRange,
    GetStoreDetailOutputLike likes,
    List<GetStoreDetailOutputMenu> menus,
    GetStoreDetailOutputStationDistance nearestStation,
    GetStoreDetailOutputRanking ranking
) {
    public static GetStoreDetailOutput of(
        Long storeId,
        String status,
        String name,
        String comment,
        String category,
        String address,
        Double latitude,
        Double longitude,
        List<String> imageUrls,
        List<GetStoreDetailOutputBusinessHour> businessHours,
        GetStoreDetailOutputFacility facilities,
        PriceRange priceRange,
        GetStoreDetailOutputLike likes,
        List<GetStoreDetailOutputMenu> menus,
        GetStoreDetailOutputStationDistance nearestStation,
        GetStoreDetailOutputRanking ranking
    ) {
        return new GetStoreDetailOutput(
            storeId,
            status,
            name,
            comment,
            category,
            address,
            latitude,
            longitude,
            imageUrls,
            businessHours,
            facilities,
            priceRange,
            likes,
            menus,
            nearestStation,
            ranking
        );
    }

    public record GetStoreDetailOutputFacility(
        boolean parking,
        boolean takeout,
        boolean delivery,
        boolean indoorRestroom,
        boolean outdoorRestroom,
        boolean groupSeating
    ) {
        public static GetStoreDetailOutputFacility of(Set<FacilityCode> facilities) {
            return new GetStoreDetailOutputFacility(
                facilities.contains(FacilityCode.PARKING),
                facilities.contains(FacilityCode.TAKEOUT),
                facilities.contains(FacilityCode.DELIVERY),
                facilities.contains(FacilityCode.INDOOR_RESTROOM),
                facilities.contains(FacilityCode.OUTDOOR_RESTROOM),
                facilities.contains(FacilityCode.GROUP_SEATING)
            );
        }
    }

    public record GetStoreDetailOutputBusinessHour(
        DayOfWeek dayOfWeek,
        LocalTime openTime,
        LocalTime closeTime,
        LocalTime breakStart,
        LocalTime breakEnd,
        LocalTime lastOrder,
        boolean isClosed
    ) {
        public static GetStoreDetailOutputBusinessHour of(ReadOnlyStoreHour storeHour, boolean isClosed) {
            return new GetStoreDetailOutputBusinessHour(
                storeHour.getDayOfWeek(),
                storeHour.getOpenTime(),
                storeHour.getCloseTime(),
                storeHour.getBreakStart(),
                storeHour.getBreakEnd(),
                storeHour.getLastOrder(),
                isClosed
            );
        }
    }

    public record GetStoreDetailOutputStationDistance(
        String name,
        double distanceMeters
    ) {
        public static GetStoreDetailOutputStationDistance of(
            String name,
            Double distanceMeters
        ) {
            return new GetStoreDetailOutputStationDistance(
                name,
                distanceMeters
            );
        }
    }

    public record GetStoreDetailOutputLike(
        Long total,
        Long weekly,
        Long monthly
    ) {
        public static GetStoreDetailOutputLike of(
            Long total,
            Long weekly,
            Long monthly
        ) {
            return new GetStoreDetailOutputLike(
                total,
                weekly,
                monthly
            );
        }
    }

    public record GetStoreDetailOutputRanking(
        Integer weeklyRank,
        Integer monthlyRank
    ) {
        public static GetStoreDetailOutputRanking of(Integer weeklyRank, Integer monthlyRank) {
            return new GetStoreDetailOutputRanking(
                weeklyRank,
                monthlyRank
            );
        }
    }

    public record GetStoreDetailOutputMenu(
        String name,
        Integer price,
        String imageUrl
    ) {
        public static GetStoreDetailOutputMenu of(ReadOnlyStoreMenu menu) {
            return new GetStoreDetailOutputMenu(
                menu.getName(),
                menu.getPrice(),
                menu.getImageUrl()
            );
        }
    }
}
