package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.repository.QuerydslReadOnlyStoreRepository;
import org.mammamia.store.query.domain.service.dto.GetSearchResultInput;
import org.mammamia.store.query.domain.service.dto.GetSearchResultOutput;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetSearchResultStoreService {

    private final QuerydslReadOnlyStoreRepository querydslReadOnlyStoreRepository;

    public GetSearchResultOutput get(GetSearchResultInput input) {
        if (input == null || input.keyword().isBlank()) {
            return new GetSearchResultOutput(List.of());
        }
        List<GetSearchResultOutput.Store> stores = querydslReadOnlyStoreRepository.searchByKeyword(input.keyword());
        return new GetSearchResultOutput(stores);
    }
}
