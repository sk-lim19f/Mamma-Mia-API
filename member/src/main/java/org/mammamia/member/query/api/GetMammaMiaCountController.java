package org.mammamia.member.query.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.member.query.api.dto.GetMammaMiaCountResponse;
import org.mammamia.member.query.executor.GetMammaMiaCountExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/member")
@RequiredArgsConstructor
public class GetMammaMiaCountController {

    private final GetMammaMiaCountExecutor getMammaMiaCountExecutor;

    @GetMapping("/likes")
    public ResponseEntity<GetMammaMiaCountResponse> get(@MemberId Long memberId) {
        GetMammaMiaCountResponse response = getMammaMiaCountExecutor.execute(memberId);
        return ResponseEntity.ok(response);
    }
}
