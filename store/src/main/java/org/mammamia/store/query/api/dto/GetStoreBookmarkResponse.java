package org.mammamia.store.query.api.dto;

import org.mammamia.store.query.domain.service.GetStoreBookmarkOutput;

public record GetStoreBookmarkResponse(
    boolean isBookmark
) {
    public static GetStoreBookmarkResponse from(GetStoreBookmarkOutput output) {
        return new GetStoreBookmarkResponse(output.isBookmark());
    }
}
