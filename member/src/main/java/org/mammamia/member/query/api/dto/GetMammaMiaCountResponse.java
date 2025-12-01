package org.mammamia.member.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetMammaMiaCountOutput;

public record GetMammaMiaCountResponse(
    Integer mammaMiaCount,
    Integer cheerUpCount
) {
    public static GetMammaMiaCountResponse of(GetMammaMiaCountOutput output) {
        return new GetMammaMiaCountResponse(
            output.mammaMiaCount(),
            output.cheerUpCount()
        );
    }
}
