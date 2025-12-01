package org.mammamia.store.query.domain.service.dto;

public record GetMyMammaMiaStoreInput(
    Integer size,
    MyMammaMiaCursorInput cursor
) {
}
