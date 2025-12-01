package org.mammamia.member.query.api.dto;

import org.mammamia.store.query.domain.service.dto.GetMyBookmarkStoreOutputs;

import java.util.List;

public record GetMyBookmarkStoreResponses(
    List<GetMyBookmarkStoreResponse> items,
    int pageSize
) {
    public static GetMyBookmarkStoreResponses from(
        GetMyBookmarkStoreOutputs outputs
    ) {
        return new GetMyBookmarkStoreResponses(
            GetMyBookmarkStoreResponse.from(outputs.items()),
            outputs.pageSize()
        );
    }
}
