package org.mammamia.store.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.service.UncheckStoreBookmarkService;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UncheckStoreBookmarkExecutor {

    private final UncheckStoreBookmarkService uncheckStoreBookmarkService;

    public void execute(Long memberId, Long storeId) {
        uncheckStoreBookmarkService.uncheck(memberId, storeId);
    }
}
