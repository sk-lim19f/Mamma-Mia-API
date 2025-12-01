package org.mammamia.store.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.api.dto.GetUnderReviewChallengeStoreDetailResponse;
import org.mammamia.store.query.domain.service.GetUnderReviewChallengeStoreDetailService;
import org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetUnderReviewChallengeStoreDetailExecutor {

    private final GetUnderReviewChallengeStoreDetailService getUnderReviewChallengeStoreDetailService;

    public GetUnderReviewChallengeStoreDetailResponse execute(Long memberId, Long reviewStoreId) {
        GetUnderReviewChallengeStoreDetailOutput output = getUnderReviewChallengeStoreDetailService.get(memberId, reviewStoreId);

        return GetUnderReviewChallengeStoreDetailResponse.of(output);
    }
}
