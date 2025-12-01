package org.mammamia.store.query.api;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.api.dto.GetStoreRankingRequest;
import org.mammamia.store.query.api.dto.GetStoreRankingResponses;
import org.mammamia.store.query.executor.GetStoreRankingExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/store")
@RequiredArgsConstructor
public class GetStoreRankingController {

    private final GetStoreRankingExecutor getStoreRankingExecutor;

    @GetMapping("/rankings")
    public ResponseEntity<GetStoreRankingResponses> list(
        GetStoreRankingRequest request
    ) {
        GetStoreRankingResponses responses = getStoreRankingExecutor.execute(request);
        return ResponseEntity.ok(responses);
    }
}
