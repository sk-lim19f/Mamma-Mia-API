package org.mammamia.member.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.query.api.dto.GetMyMammaMiaStoreRequest;
import org.mammamia.member.query.api.dto.GetMyMammaMiaStoreResponses;
import org.mammamia.store.query.domain.service.GetMyMammaMiaStoreService;
import org.mammamia.store.query.domain.service.dto.GetMyMammaMiaStoreOutputs;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetMyMammaMiaStoreExecutor {

    private final GetMyMammaMiaStoreService getMyMammaMiaStoreService;

    public GetMyMammaMiaStoreResponses execute(Long memberId, GetMyMammaMiaStoreRequest request) {
        GetMyMammaMiaStoreOutputs outputs = getMyMammaMiaStoreService.list(memberId, request.toInput());

        return GetMyMammaMiaStoreResponses.from(outputs);
    }
}
