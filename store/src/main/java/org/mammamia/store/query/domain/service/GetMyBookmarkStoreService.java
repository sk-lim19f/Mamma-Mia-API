package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.repository.QuerydslReadOnlyStoreBookmarkRepository;
import org.mammamia.store.query.domain.service.dto.GetMyBookmarkStoreInput;
import org.mammamia.store.query.domain.service.dto.GetMyBookmarkStoreOutput;
import org.mammamia.store.query.domain.service.dto.GetMyBookmarkStoreOutputs;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.mammamia.common.util.PageSizeNormalizerUtil.normalize;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetMyBookmarkStoreService {

    private final QuerydslReadOnlyStoreBookmarkRepository querydslReadOnlyStoreBookmarkRepository;

    public GetMyBookmarkStoreOutputs list(Long memberId, GetMyBookmarkStoreInput input) {
        int pageSize = normalize(input.size());
        int limit = pageSize + 1;

        Long lastBookmarkId = (input.cursor() != null) ? input.cursor().lastBookmarkId() : null;

        List<GetMyBookmarkStoreOutput> items = querydslReadOnlyStoreBookmarkRepository.findBookmarkedStores(
            memberId,
            lastBookmarkId,
            limit
        );

        return new GetMyBookmarkStoreOutputs(items, pageSize);
    }
}
