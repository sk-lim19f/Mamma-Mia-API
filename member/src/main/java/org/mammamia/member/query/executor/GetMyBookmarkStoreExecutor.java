package org.mammamia.member.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.query.api.dto.GetMyBookmarkStoreRequest;
import org.mammamia.member.query.api.dto.GetMyBookmarkStoreResponses;
import org.mammamia.store.query.domain.service.GetMyBookmarkStoreService;
import org.mammamia.store.query.domain.service.dto.GetMyBookmarkStoreOutputs;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetMyBookmarkStoreExecutor {

    private final GetMyBookmarkStoreService getMyBookmarkStoreService;

    public GetMyBookmarkStoreResponses execute(Long memberId, GetMyBookmarkStoreRequest request) {
        GetMyBookmarkStoreOutputs outputs = getMyBookmarkStoreService.list(memberId, request.toInput());

        return GetMyBookmarkStoreResponses.from(outputs);
    }
}
