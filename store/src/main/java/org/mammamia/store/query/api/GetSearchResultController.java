package org.mammamia.store.query.api;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.api.dto.GetSearchResultRequest;
import org.mammamia.store.query.api.dto.GetSearchResultResponse;
import org.mammamia.store.query.executor.GetSearchResultExecutor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "검색")
@RestController
@RequestMapping("/api/v1/store")
@RequiredArgsConstructor
public class GetSearchResultController {

    private final GetSearchResultExecutor getSearchResultExecutor;

    @GetMapping("/search")
    public ResponseEntity<GetSearchResultResponse> list(GetSearchResultRequest request) {
        GetSearchResultResponse response = getSearchResultExecutor.execute(request);
        return ResponseEntity.ok(response);
    }
}
