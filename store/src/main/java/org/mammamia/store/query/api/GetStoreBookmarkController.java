package org.mammamia.store.query.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.store.query.api.dto.GetStoreBookmarkResponse;
import org.mammamia.store.query.executor.GetStoreBookmarkExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/store")
@RestController
@RequiredArgsConstructor
public class GetStoreBookmarkController {

    private final GetStoreBookmarkExecutor getStoreBookmarkExecutor;

    @GetMapping("/{id}/bookmark")
    public ResponseEntity<GetStoreBookmarkResponse> get(
        @MemberId Long memberId,
        @PathVariable Long id
    ) {
        GetStoreBookmarkResponse response = getStoreBookmarkExecutor.execute(memberId, id);
        return ResponseEntity.ok(response);
    }
}
