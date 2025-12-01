package org.mammamia.store.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.api.dto.GetStoreBookmarkResponse;
import org.mammamia.store.query.domain.service.GetStoreBookmarkOutput;
import org.mammamia.store.query.domain.service.GetStoreBookmarkService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetStoreBookmarkExecutor {

    private final GetStoreBookmarkService getStoreBookmarkService;

    public GetStoreBookmarkResponse execute(Long memberId, Long storeId) {
        GetStoreBookmarkOutput output = getStoreBookmarkService.get(memberId, storeId);
        return GetStoreBookmarkResponse.from(output);
    }
}
