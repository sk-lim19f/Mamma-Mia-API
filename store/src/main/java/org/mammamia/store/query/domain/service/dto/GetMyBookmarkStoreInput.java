package org.mammamia.store.query.domain.service.dto;

public record GetMyBookmarkStoreInput(
    Integer size,
    MyBookmarkCursorInput cursor
) {
}
