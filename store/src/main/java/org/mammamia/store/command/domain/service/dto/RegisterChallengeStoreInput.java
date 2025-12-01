package org.mammamia.store.command.domain.service.dto;

import org.mammamia.store.query.domain.type.DayOfWeek;

import java.util.List;

public record RegisterChallengeStoreInput(
    String name,
    String address,
    String category,
    String comment,
    double latitude,
    double longitude,

    List<RegisterChallengeStoreInputMenu> registerChallengeStoreInputMenus,
    RegisterChallengeStoreInputFacility facilities,
    List<RegisterChallengeStoreInputBusinessHour> registerChallengeStoreInputBusinessHours
) {
    public record RegisterChallengeStoreInputMenu(
        String name,
        Integer price
    ) {
    }

    public record RegisterChallengeStoreInputFacility(
        Boolean parking,
        Boolean takeout,
        Boolean delivery,
        Boolean indoorRestroom,
        Boolean outdoorRestroom,
        Boolean groupSeating
    ) {
    }

    public record RegisterChallengeStoreInputBusinessHour(
        DayOfWeek dayOfWeek,
        String mode,
        Boolean hasBreak,
        String openTime,
        String closeTime,
        Boolean closesNextDay,
        String breakStart,
        String breakEnd,
        String lastOrder
    ) {
    }
}
