package org.mammamia.store.query.domain.service.dto;

import org.mammamia.store.query.domain.type.RankType;

import java.util.Map;

public record GetUnifiedRankOutput(
    Long storeId,
    Map<RankType, Integer> ranks
) {
}
