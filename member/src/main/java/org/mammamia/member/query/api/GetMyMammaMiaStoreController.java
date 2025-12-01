package org.mammamia.member.query.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.member.query.api.dto.GetMyMammaMiaStoreRequest;
import org.mammamia.member.query.api.dto.GetMyMammaMiaStoreResponses;
import org.mammamia.member.query.executor.GetMyMammaMiaStoreExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/member")
@RequiredArgsConstructor
public class GetMyMammaMiaStoreController {

    private final GetMyMammaMiaStoreExecutor getMyMammamiaStoreExecutor;

    @GetMapping("/mamma-mia-store")
    public ResponseEntity<GetMyMammaMiaStoreResponses> list(
        @MemberId Long memberId,
        GetMyMammaMiaStoreRequest request
    ) {
        GetMyMammaMiaStoreResponses response = getMyMammamiaStoreExecutor.execute(memberId, request);
        return ResponseEntity.ok(response);
    }
}
