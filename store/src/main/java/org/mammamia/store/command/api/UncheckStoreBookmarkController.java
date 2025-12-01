package org.mammamia.store.command.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.store.command.executor.UncheckStoreBookmarkExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/store")
@RestController
@RequiredArgsConstructor
public class UncheckStoreBookmarkController {

    private final UncheckStoreBookmarkExecutor uncheckStoreBookmarkExecutor;

    @DeleteMapping("/{id}/bookmark")
    public ResponseEntity<Void> uncheck(
        @MemberId Long memberId,
        @PathVariable Long id
    ) {
        uncheckStoreBookmarkExecutor.execute(memberId, id);
        return ResponseEntity.ok().build();
    }
}
