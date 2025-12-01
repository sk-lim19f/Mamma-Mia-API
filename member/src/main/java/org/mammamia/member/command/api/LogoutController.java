package org.mammamia.member.command.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.member.command.api.dto.LogoutRequest;
import org.mammamia.member.command.executor.LogoutExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "인증")
@RequestMapping("/api/v1/member")
@RestController
@RequiredArgsConstructor
public class LogoutController {

    private final LogoutExecutor logoutExecutor;

    @Operation(summary = "로그아웃")
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(
        @MemberId Long memberId,
        @RequestBody LogoutRequest request
    ) {
        logoutExecutor.execute(memberId, request);
        return ResponseEntity.ok().build();
    }
}
