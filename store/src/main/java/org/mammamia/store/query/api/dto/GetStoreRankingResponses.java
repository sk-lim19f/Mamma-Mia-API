package org.mammamia.store.query.api.dto;

import java.util.List;

public record GetStoreRankingResponses(
    List<GetStoreRankingResponse> stores
) {
}
