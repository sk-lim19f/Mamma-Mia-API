package org.mammamia.member.query.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.member.query.api.dto.GetMyBookmarkStoreRequest;
import org.mammamia.member.query.api.dto.GetMyBookmarkStoreResponses;
import org.mammamia.member.query.executor.GetMyBookmarkStoreExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/member")
@RequiredArgsConstructor
public class GetMyBookmarkStoreController {

    private final GetMyBookmarkStoreExecutor getMyBookmarkStoreExecutor;

    @GetMapping("/bookmark-store")
    public ResponseEntity<GetMyBookmarkStoreResponses> list(
        @MemberId Long memberId,
        GetMyBookmarkStoreRequest request
    ) {
        GetMyBookmarkStoreResponses response = getMyBookmarkStoreExecutor.execute(memberId, request);
        return ResponseEntity.ok(response);
    }
}
