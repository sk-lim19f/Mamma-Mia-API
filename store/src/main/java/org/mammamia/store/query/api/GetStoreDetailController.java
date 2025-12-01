package org.mammamia.store.query.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.api.dto.GetStoreDetailResponse;
import org.mammamia.store.query.executor.GetStoreDetailExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "메인 페이지")
@RestController
@RequestMapping("/api/v1/store")
@RequiredArgsConstructor
public class GetStoreDetailController {

    private final GetStoreDetailExecutor getStoreDetailExecutor;

    @Operation(summary = "가게 상세 정보")
    @GetMapping("/detail/{storeId}")
    public ResponseEntity<GetStoreDetailResponse> get(@PathVariable Long storeId) {
        GetStoreDetailResponse response = getStoreDetailExecutor.execute(storeId);
        return ResponseEntity.ok(response);
    }
}
