package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.NotFoundException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.store.query.domain.entity.ReadOnlyStore;
import org.mammamia.store.query.domain.repository.ReadOnlyStoreLikeRepository;
import org.mammamia.store.query.domain.repository.ReadOnlyStoreRepository;
import org.mammamia.store.query.domain.service.dto.GetStoreLikeInput;
import org.mammamia.store.query.domain.service.dto.GetStoreLikeOutput;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static org.mammamia.store.command.domain.type.StoreStatus.toLikeType;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetStoreLikeService {

    private final ReadOnlyStoreRepository readOnlyStoreRepository;
    private final ReadOnlyStoreLikeRepository readOnlyStoreLikeRepository;

    public GetStoreLikeOutput get(Long memberId, GetStoreLikeInput input) {
        ReadOnlyStore store = readOnlyStoreRepository.findById(input.storeId())
            .orElseThrow(() -> new NotFoundException(ErrorCode.NOT_FOUND_STORE));

        String likeType = toLikeType(store.getStatus());

        boolean isLike = readOnlyStoreLikeRepository.existsByMemberIdAndStoreIdAndLikeType(
            memberId,
            input.storeId(),
            likeType
        );

        return new GetStoreLikeOutput(isLike);
    }
}
