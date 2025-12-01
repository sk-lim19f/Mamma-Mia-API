package org.mammamia.member.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetMyBookmarkStoreInput;
import org.mammamia.store.query.domain.service.dto.MyBookmarkCursorInput;

public record GetMyBookmarkStoreRequest(
    Integer size,
    Long lastBookmarkId
) {
    public GetMyBookmarkStoreInput toInput() {
        return new GetMyBookmarkStoreInput(
            size,
            new MyBookmarkCursorInput(
                lastBookmarkId
            )
        );
    }
}
