package org.mammamia.store.command.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.store.command.executor.CheckStoreBookmarkExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/store")
@RestController
@RequiredArgsConstructor
public class CheckStoreBookmarkController {

    private final CheckStoreBookmarkExecutor checkStoreBookmarkExecutor;

    @PostMapping("/{id}/bookmark")
    public ResponseEntity<Void> check(
        @MemberId Long memberId,
        @PathVariable Long id
    ) {
        checkStoreBookmarkExecutor.execute(memberId, id);
        return ResponseEntity.ok().build();
    }
}
