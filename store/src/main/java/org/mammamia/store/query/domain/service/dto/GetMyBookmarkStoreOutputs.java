package org.mammamia.store.query.domain.service.dto;

import java.util.List;

public record GetMyBookmarkStoreOutputs(
    List<GetMyBookmarkStoreOutput> items,
    int pageSize
) {
}
