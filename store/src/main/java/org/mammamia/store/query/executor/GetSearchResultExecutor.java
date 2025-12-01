package org.mammamia.store.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.service.GetUnifiedRankService;
import org.mammamia.store.query.domain.service.dto.GetUnifiedRankOutput;
import org.mammamia.store.query.domain.type.RankType;
import org.mammamia.store.query.api.dto.GetSearchResultRequest;
import org.mammamia.store.query.api.dto.GetSearchResultResponse;
import org.mammamia.store.query.domain.service.GetSearchResultStoreService;
import org.mammamia.store.query.domain.service.dto.GetSearchResultOutput;
import org.mammamia.store.query.domain.service.dto.GetSearchResultOutput.Store;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.Collections.emptyList;
import static java.util.stream.Collectors.toList;

@Component
@RequiredArgsConstructor
public class GetSearchResultExecutor {

    private final GetSearchResultStoreService getSearchResultStoreService;
    private final GetUnifiedRankService getUnifiedRankService;

    public GetSearchResultResponse execute(GetSearchResultRequest request) {
        GetSearchResultOutput getSearchResultOutput = getSearchResultStoreService.get(request.toInput());
        List<Store> stores = getSearchResultOutput.stores();

        if (stores.isEmpty()) {
            return new GetSearchResultResponse(emptyList());
        }

        Set<Long> storeIds = stores.stream()
            .map(Store::storeId)
            .collect(Collectors.toSet());

        List<GetUnifiedRankOutput> getUnifiedRankOutputs = getUnifiedRankService.get(storeIds);

        Map<Long, Map<RankType, Integer>> ranksMap = getUnifiedRankOutputs.stream()
            .filter(rankOutput -> Objects.nonNull(rankOutput.ranks()))
            .collect(Collectors.toMap(GetUnifiedRankOutput::storeId, GetUnifiedRankOutput::ranks));

        List<GetSearchResultResponse.Store> responseStores = stores.stream()
            .map(store -> new GetSearchResultResponse.Store(
                store.storeId(),
                store.name(),
                store.category(),
                store.imageUrl(),
                ranksMap.get(store.storeId())
            ))
            .collect(toList());

        return new GetSearchResultResponse(responseStores);
    }
}
