package org.mammamia.store.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.api.dto.GetStoreLikeRequest;
import org.mammamia.store.query.api.dto.GetStoreLikeResponse;
import org.mammamia.store.query.domain.service.GetStoreLikeService;
import org.mammamia.store.query.domain.service.dto.GetStoreLikeOutput;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetStoreLikeExecutor {

    private final GetStoreLikeService getStoreLikeService;

    public GetStoreLikeResponse execute(Long memberId, GetStoreLikeRequest request) {
        GetStoreLikeOutput output = getStoreLikeService.get(memberId, request.toInput());

        return GetStoreLikeResponse.from(output);
    }
}
