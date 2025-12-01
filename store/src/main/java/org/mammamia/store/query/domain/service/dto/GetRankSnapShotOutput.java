package org.mammamia.store.query.domain.service.dto;

import org.mammamia.store.query.domain.type.RankType;

public record GetRankSnapShotOutput(
    Long storeId,
    RankType type,
    Integer rank
) {
}
