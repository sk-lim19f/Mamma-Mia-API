package org.mammamia.store.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.util.CursorPagingUtil.Slice;
import org.mammamia.store.query.api.dto.GetNearByResponse;
import org.mammamia.store.query.api.dto.GetNearByStoreRequest;
import org.mammamia.store.query.api.dto.GetNearByStoreResponses;
import org.mammamia.store.query.domain.service.GetNearByStoreService;
import org.mammamia.store.query.domain.service.GetUnifiedRankService;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreOutput;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreOutputs;
import org.mammamia.store.query.domain.service.dto.GetUnifiedRankOutput;
import org.mammamia.store.query.domain.service.dto.StoreCursorInput;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import static org.mammamia.common.util.CursorPagingUtil.toSlice;

@Component
@RequiredArgsConstructor
public class GetNearByStoreExecutor {

    private final GetNearByStoreService getNearByStoreService;
    private final GetUnifiedRankService getUnifiedRankService;

    public GetNearByStoreResponses execute(GetNearByStoreRequest request) {
        GetNearByStoreOutputs outputs = getNearByStoreService.get(request.toInput());

        Slice<StoreCursorInput, GetNearByStoreOutput> slice = toSlice(
            outputs.items(),
            outputs.pageSize(),
            last -> new StoreCursorInput(
                last.storeId(),
                last.distanceMeters()
            )
        );

        if (slice.getItems().isEmpty()) {
            return emptyResponse();
        }

        Map<Long, GetUnifiedRankOutput> rankByStoreId = fetchRanks(slice.getItems());
        List<GetNearByResponse> items = mergeItem(slice.getItems(), rankByStoreId);

        return GetNearByStoreResponses.of(items, slice.getNextCursor(), slice.isHasNext());
    }

    private Map<Long, GetUnifiedRankOutput> fetchRanks(List<GetNearByStoreOutput> pageItems) {
        Set<Long> storeIds = pageItems.stream()
            .map(GetNearByStoreOutput::storeId)
            .collect(Collectors.toSet());

        return getUnifiedRankService.get(storeIds).stream()
            .collect(Collectors.toMap(
                GetUnifiedRankOutput::storeId,
                it -> it,
                (prev, next) -> next
            ));
    }

    private List<GetNearByResponse> mergeItem(
        List<GetNearByStoreOutput> pageItems,
        Map<Long, GetUnifiedRankOutput> rankByStoreId
    ) {
        return pageItems.stream()
            .map(it -> GetNearByResponse.of(
                it,
                rankByStoreId.get(it.storeId())
            ))
            .toList();
    }

    private GetNearByStoreResponses emptyResponse() {
        return new GetNearByStoreResponses(List.of(), false, null, null);
    }
}
