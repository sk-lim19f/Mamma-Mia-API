package org.mammamia.store.query.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.store.query.api.dto.GetUnderReviewChallengeStoreDetailResponse;
import org.mammamia.store.query.executor.GetUnderReviewChallengeStoreDetailExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/store")
@RequiredArgsConstructor
public class GetUnderReviewChallengeStoreDetailController {

    private final GetUnderReviewChallengeStoreDetailExecutor getUnderReviewChallengeStoreDetailExecutor;

    @GetMapping("/pending/{reviewStoreId}")
    public ResponseEntity<GetUnderReviewChallengeStoreDetailResponse> get(
        @MemberId Long memberId,
        @PathVariable Long reviewStoreId
    ) {
        GetUnderReviewChallengeStoreDetailResponse response = getUnderReviewChallengeStoreDetailExecutor.execute(memberId, reviewStoreId);
        return ResponseEntity.ok(response);
    }
}
