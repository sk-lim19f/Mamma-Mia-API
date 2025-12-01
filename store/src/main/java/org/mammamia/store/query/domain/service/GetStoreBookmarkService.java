package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.repository.ReadOnlyStoreBookmarkRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetStoreBookmarkService {

    private final ReadOnlyStoreBookmarkRepository readOnlyStoreBookmarkRepository;

    public GetStoreBookmarkOutput get(Long memberId, Long storeId) {
        boolean isBookmark = readOnlyStoreBookmarkRepository.existsByMemberIdAndStoreId(memberId, storeId);
        return new GetStoreBookmarkOutput(isBookmark);
    }
}
