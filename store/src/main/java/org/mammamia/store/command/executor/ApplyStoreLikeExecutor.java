package org.mammamia.store.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.api.dto.ApplyStoreLikeRequest;
import org.mammamia.store.command.domain.service.ApplyStoreLikeService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ApplyStoreLikeExecutor {

    private final ApplyStoreLikeService applyStoreLikeService;

    public void execute(Long memberId, ApplyStoreLikeRequest request) {
        applyStoreLikeService.apply(memberId, request.storeId());
    }
}
