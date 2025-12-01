package org.mammamia.store.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.store.command.domain.entity.StoreBookmark;
import org.mammamia.store.command.domain.repository.StoreBookmarkRepository;
import org.mammamia.store.command.domain.repository.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CheckStoreBookmarkService {

    private final StoreBookmarkRepository storeBookmarkRepository;
    private final StoreRepository storeRepository;

    public void check(Long memberId, Long storeId) {
        if (!storeRepository.existsById(storeId)) {
            throw new BadRequestException(ErrorCode.STORE_NOT_FOUND);
        }

        if (storeBookmarkRepository.existsByMemberIdAndStoreId(memberId, storeId)) {
            throw new BadRequestException(ErrorCode.ALREADY_BOOKMARKED);
        }

        storeBookmarkRepository.save(
            new StoreBookmark(
                memberId,
                storeId
            )
        );
    }
}
