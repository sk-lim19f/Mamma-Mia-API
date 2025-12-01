package org.mammamia.store.query.domain.service.dto;

public record GetUnifiedRankInput(
    Long storeId,
    Integer weeklyRank,
    Integer monthlyRank
) {
}
