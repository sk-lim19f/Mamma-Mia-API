package org.mammamia.member.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.query.api.dto.GetMyRegisteredChallengeStoreResponse;
import org.mammamia.store.query.domain.service.GetMyRegisteredChallengeStoreService;
import org.mammamia.store.query.domain.service.dto.GetMyRegisteredChallengeStoreOutput;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class GetMyRegisteredChallengeStoreExecutor {

    private final GetMyRegisteredChallengeStoreService getMyRegisteredChallengeStoreService;

    public List<GetMyRegisteredChallengeStoreResponse> execute(Long memberId) {
        List<GetMyRegisteredChallengeStoreOutput> outputs = getMyRegisteredChallengeStoreService.list(memberId);

        return outputs.stream()
            .map(GetMyRegisteredChallengeStoreResponse::of)
            .toList();
    }
}
