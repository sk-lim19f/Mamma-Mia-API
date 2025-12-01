package org.mammamia.store.command.domain.type;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ChallengeStoreApplicationStatus {

    PENDING("PENDING", "검수 중"),
    REVISION_REQUIRED("REVISION_REQUIRED", "보완 요청"),
    APPROVED("APPROVED", "승인"),
    REJECTED("REJECTED", "반려");

    private final String code;
    private final String name;
}
