package org.mammamia.store.query.domain.service.dto;

import java.util.List;

public record GetNearByStoreOutputs(
    List<GetNearByStoreOutput> items,
    int pageSize
) {
}
