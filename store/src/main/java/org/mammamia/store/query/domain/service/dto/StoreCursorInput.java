package org.mammamia.store.query.domain.service.dto;

public record StoreCursorInput(
    Long lastStoreId,
    Double lastDistance
) {
}
