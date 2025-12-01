package org.mammamia.store.command.domain.service.dto;

import org.mammamia.store.query.domain.type.DayOfWeek;

import java.util.List;

public record PatchChallengeStoreInput(
    Long storeId,
    String comment,

    List<PatchChallengeStoreInputMenu> patchChallengeStoreInputMenus,
    PatchChallengeStoreInputFacility facilities,
    List<PatchChallengeStoreInputBusinessHour> patchChallengeStoreInputBusinessHours
) {
    public PatchChallengeStoreInput {
        patchChallengeStoreInputMenus =
            patchChallengeStoreInputMenus == null ? List.of() : List.copyOf(patchChallengeStoreInputMenus);

        patchChallengeStoreInputBusinessHours =
            patchChallengeStoreInputBusinessHours == null ? List.of() : List.copyOf(patchChallengeStoreInputBusinessHours);
    }

    public record PatchChallengeStoreInputMenu(
        String name,
        Integer price
    ) {
    }

    public record PatchChallengeStoreInputFacility(
        Boolean parking,
        Boolean takeout,
        Boolean delivery,
        Boolean indoorRestroom,
        Boolean outdoorRestroom,
        Boolean groupSeating
    ) {
    }

    public record PatchChallengeStoreInputBusinessHour(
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
