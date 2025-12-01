package org.mammamia.store.query.domain.service.dto;

import java.util.List;

public record GetMyMammaMiaStoreOutputs(
    List<GetMyMammaMiaStoreOutput> items,
    int pageSize
) {
}
