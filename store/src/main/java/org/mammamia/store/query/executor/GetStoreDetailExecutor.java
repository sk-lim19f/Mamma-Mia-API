package org.mammamia.store.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.api.dto.GetStoreDetailResponse;
import org.mammamia.store.query.domain.service.GetStoreDetailStoreService;
import org.mammamia.store.query.domain.service.dto.GetStoreDetailOutput;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetStoreDetailExecutor {

    private final GetStoreDetailStoreService getStoreDetailStoreService;

    public GetStoreDetailResponse execute(Long storeId) {
        GetStoreDetailOutput output = getStoreDetailStoreService.get(storeId);
        return GetStoreDetailResponse.of(output);
    }
}
