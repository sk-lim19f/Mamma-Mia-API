package org.mammamia.store.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.service.CheckStoreBookmarkService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CheckStoreBookmarkExecutor {

    private final CheckStoreBookmarkService checkStoreBookmarkService;

    public void execute(Long memberId, Long storeId) {
        checkStoreBookmarkService.check(memberId, storeId);
    }
}
