package org.mammamia.member.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetMyMammaMiaStoreInput;
import org.mammamia.store.query.domain.service.dto.MyMammaMiaCursorInput;

public record GetMyMammaMiaStoreRequest(
    Integer size,
    Long lastLikeId
) {
    public GetMyMammaMiaStoreInput toInput() {
        return new GetMyMammaMiaStoreInput(
            size,
            new MyMammaMiaCursorInput(
                lastLikeId
            )
        );
    }
}
