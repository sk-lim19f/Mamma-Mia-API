package org.mammamia.store.command.api.dto;

import org.mammamia.store.command.domain.service.dto.PatchChallengeStoreInput;
import org.mammamia.store.command.domain.service.dto.PatchChallengeStoreInput.PatchChallengeStoreInputBusinessHour;
import org.mammamia.store.command.domain.service.dto.PatchChallengeStoreInput.PatchChallengeStoreInputFacility;
import org.mammamia.store.command.domain.service.dto.PatchChallengeStoreInput.PatchChallengeStoreInputMenu;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.util.List;

public record PatchChallengeStoreRequest(
    Long storeId,
    String comment,

    List<PatchChallengeStoreRequestMenu> menus,
    PatchChallengeStoreRequestFacility facilities,
    List<PatchChallengeStoreRequestBusinessHour> businessHours
) {
    public PatchChallengeStoreInput toInput() {
        return new PatchChallengeStoreInput(
            storeId,
            comment,
            menus.stream()
                .map(it -> new PatchChallengeStoreInputMenu(
                    it.name(),
                    it.price()
                ))
                .toList(),
            new PatchChallengeStoreInputFacility(
                facilities.parking(),
                facilities.takeout(),
                facilities.delivery(),
                facilities.indoorRestroom(),
                facilities.outdoorRestroom(),
                facilities.groupSeating()
            ),
            businessHours.stream()
                .map(it -> new PatchChallengeStoreInputBusinessHour(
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

    public record PatchChallengeStoreRequestMenu(
        String name,
        Integer price
    ) {
    }

    public record PatchChallengeStoreRequestFacility(
        Boolean parking,
        Boolean takeout,
        Boolean delivery,
        Boolean indoorRestroom,
        Boolean outdoorRestroom,
        Boolean groupSeating
    ) {
    }

    public record PatchChallengeStoreRequestBusinessHour(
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
