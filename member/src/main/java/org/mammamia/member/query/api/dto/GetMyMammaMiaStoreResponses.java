package org.mammamia.member.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetMyMammaMiaStoreOutputs;

import java.util.List;

public record GetMyMammaMiaStoreResponses(
    List<GetMyMammaMiaStoreResponse> items,
    int pageSize
) {
    public static GetMyMammaMiaStoreResponses from(
        GetMyMammaMiaStoreOutputs outputs
    ) {
        return new GetMyMammaMiaStoreResponses(
            GetMyMammaMiaStoreResponse.from(outputs.items()),
            outputs.pageSize()
        );
    }
}
