package org.mammamia.store.query.domain.service.dto;

import java.util.List;

public record GetSearchResultOutput(List<Store> stores) {
    public record Store(
        Long storeId,
        String name,
        String category,
        String imageUrl
    ) {
    }
}

