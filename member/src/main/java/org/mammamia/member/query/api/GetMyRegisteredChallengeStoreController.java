package org.mammamia.member.query.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.member.query.api.dto.GetMyRegisteredChallengeStoreResponse;
import org.mammamia.member.query.executor.GetMyRegisteredChallengeStoreExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/member")
@RequiredArgsConstructor
public class GetMyRegisteredChallengeStoreController {

    private final GetMyRegisteredChallengeStoreExecutor getMyRegisteredChallengeStoreExecutor;

    @GetMapping("/challenge-store")
    public ResponseEntity<List<GetMyRegisteredChallengeStoreResponse>> list(@MemberId Long memberId) {
        List<GetMyRegisteredChallengeStoreResponse> response = getMyRegisteredChallengeStoreExecutor.execute(memberId);
        return ResponseEntity.ok(response);
    }
}
