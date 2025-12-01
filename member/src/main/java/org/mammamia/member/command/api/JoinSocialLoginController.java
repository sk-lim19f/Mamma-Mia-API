package org.mammamia.member.command.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.api.dto.JoinSocialLoginRequest;
import org.mammamia.member.command.api.dto.JoinSocialLoginResponse;
import org.mammamia.member.command.executor.JoinSocialLoginExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "로그인")
@RequestMapping("/api/v1/member")
@RestController
@RequiredArgsConstructor
public class JoinSocialLoginController {

    private final JoinSocialLoginExecutor joinSocialLoginExecutor;

    @Operation(summary = "소셜 로그인")
    @PostMapping("/social")
    public ResponseEntity<JoinSocialLoginResponse> join(
        @RequestBody JoinSocialLoginRequest request,
        @RequestHeader("Origin") String origin
    ) {
        JoinSocialLoginResponse response = joinSocialLoginExecutor.execute(request, origin);
        return ResponseEntity.ok(response);
    }
}
