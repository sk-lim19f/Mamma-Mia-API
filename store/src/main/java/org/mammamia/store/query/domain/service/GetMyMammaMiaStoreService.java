package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.type.StoreStatus;
import org.mammamia.store.query.domain.repository.QuerydslReadOnlyStoreLikeRepository;
import org.mammamia.store.query.domain.service.dto.GetMyMammaMiaStoreInput;
import org.mammamia.store.query.domain.service.dto.GetMyMammaMiaStoreOutput;
import org.mammamia.store.query.domain.service.dto.GetMyMammaMiaStoreOutputs;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.mammamia.common.util.PageSizeNormalizerUtil.normalize;

@Service
@RequiredArgsConstructor
@Transactional
public class GetMyMammaMiaStoreService {

    private final QuerydslReadOnlyStoreLikeRepository querydslReadOnlyStoreLikeRepository;

    public GetMyMammaMiaStoreOutputs list(Long memberId, GetMyMammaMiaStoreInput input) {
        int pageSize = normalize(input.size());
        int limit = pageSize + 1;

        Long lastLikeId = (input.cursor() != null) ? input.cursor().lastLikeId() : null;

        List<GetMyMammaMiaStoreOutput> items = querydslReadOnlyStoreLikeRepository.findLikedStores(
            memberId,
            StoreStatus.NORMAL.getLikeType(),
            lastLikeId,
            limit
        );

        return new GetMyMammaMiaStoreOutputs(items, pageSize);
    }
}
