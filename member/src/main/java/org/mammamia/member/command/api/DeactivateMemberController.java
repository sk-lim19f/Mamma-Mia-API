package org.mammamia.member.command.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.member.command.executor.DeactivateMemberExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/v1/member")
@RestController
@RequiredArgsConstructor
public class DeactivateMemberController {

    private final DeactivateMemberExecutor deactivateMemberExecutor;

    @PostMapping(value = "/deactivate")
    public ResponseEntity<Void> deactivate(
        @MemberId Long memberId
    ) {
        deactivateMemberExecutor.execute(memberId);
        return ResponseEntity.ok().build();
    }
}
