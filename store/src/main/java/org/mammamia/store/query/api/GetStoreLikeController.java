package org.mammamia.store.query.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.store.query.api.dto.GetStoreLikeRequest;
import org.mammamia.store.query.api.dto.GetStoreLikeResponse;
import org.mammamia.store.query.executor.GetStoreLikeExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/store")
@RequiredArgsConstructor
public class GetStoreLikeController {

    private final GetStoreLikeExecutor getStoreLikeExecutor;

    @GetMapping("/like")
    public ResponseEntity<GetStoreLikeResponse> get(
        @MemberId Long memberId,
        GetStoreLikeRequest request
    ) {
        GetStoreLikeResponse response = getStoreLikeExecutor.execute(memberId, request);
        return ResponseEntity.ok(response);
    }
}
