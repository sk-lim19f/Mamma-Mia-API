package org.mammamia.store.command.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.mammamia.common.annotation.MemberId;
import org.mammamia.store.command.api.dto.ApplyStoreLikeRequest;
import org.mammamia.store.command.executor.ApplyStoreLikeExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "가게 좋아요 API")
@RestController
@RequestMapping("/api/v1/store")
@RequiredArgsConstructor
public class ApplyStoreLikeController {

    private final ApplyStoreLikeExecutor applyStoreLikeExecutor;

    @Operation(summary = "가게 좋아요 생성")
    @PostMapping("/like")
    public ResponseEntity<Void> apply(
        @RequestBody ApplyStoreLikeRequest request,
        @MemberId Long memberId
    ) {
        applyStoreLikeExecutor.execute(memberId, request);
        return ResponseEntity.ok().build();
    }
}
