package org.mammamia.store.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.NotFoundException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.store.command.domain.entity.Store;
import org.mammamia.store.command.domain.entity.StoreLike;
import org.mammamia.store.command.domain.repository.StoreLikeRepository;
import org.mammamia.store.command.domain.repository.StoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static org.mammamia.store.command.domain.type.StoreStatus.toLikeType;

@Service
@RequiredArgsConstructor
@Transactional
public class ApplyStoreLikeService {

    private final StoreLikeRepository storeLikeRepository;
    private final StoreRepository storeRepository;

    public void apply(Long memberId, Long storeId) {
        Store store = storeRepository.findById(storeId)
            .orElseThrow(() -> new NotFoundException(ErrorCode.NOT_FOUND_STORE));

        String likeType = toLikeType(store.getStatus());

        if (storeLikeRepository.existsByMemberIdAndStoreIdAndLikeType(
            memberId,
            storeId,
            likeType
        )) {
            throw new BadRequestException(ErrorCode.DUPLICATE_LIKE);
        }

        storeLikeRepository.save(
            new StoreLike(
                memberId,
                storeId,
                likeType
            )
        );
    }
}
