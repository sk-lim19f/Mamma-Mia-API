package org.mammamia.store.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.api.dto.GetStoreRankingRequest;
import org.mammamia.store.query.api.dto.GetStoreRankingResponse;
import org.mammamia.store.query.api.dto.GetStoreRankingResponses;
import org.mammamia.store.query.domain.service.GetStoreRankingService;
import org.mammamia.store.query.domain.service.dto.GetStoreRankingOutput;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GetStoreRankingExecutor {

    private final GetStoreRankingService getStoreRankingService;

    public GetStoreRankingResponses execute(GetStoreRankingRequest request) {
        List<GetStoreRankingOutput> outputs = getStoreRankingService.get(request.toInput());

        List<GetStoreRankingResponse> stores =
            outputs.stream()
                .map(GetStoreRankingResponse::of)
                .toList();

        return new GetStoreRankingResponses(stores);
    }
}
