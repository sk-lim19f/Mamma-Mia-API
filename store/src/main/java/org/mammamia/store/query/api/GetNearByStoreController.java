package org.mammamia.store.query.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.api.dto.GetNearByStoreRequest;
import org.mammamia.store.query.api.dto.GetNearByStoreResponses;
import org.mammamia.store.query.executor.GetNearByStoreExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "메인 페이지")
@RestController
@RequestMapping("/api/v1/store")
@RequiredArgsConstructor
public class GetNearByStoreController {

    private final GetNearByStoreExecutor getNearByStoreExecutor;

    @Operation(summary = "근처 가게 정보")
    @GetMapping("/nearby")
    public ResponseEntity<GetNearByStoreResponses> list(GetNearByStoreRequest request) {
        GetNearByStoreResponses response = getNearByStoreExecutor.execute(request);
        return ResponseEntity.ok(response);
    }
}
