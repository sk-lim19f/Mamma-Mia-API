package org.mammamia.store.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.store.command.domain.repository.StoreBookmarkRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UncheckStoreBookmarkService {

    private final StoreBookmarkRepository storeBookmarkRepository;

    public void uncheck(Long memberId, Long storeId) {
        if (!storeBookmarkRepository.existsByMemberIdAndStoreId(memberId, storeId)) {
            throw new BadRequestException(ErrorCode.NOT_BOOKMARKED);
        }

        storeBookmarkRepository.deleteByMemberIdAndStoreId(memberId, storeId);
    }
}
