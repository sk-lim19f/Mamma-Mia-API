package org.mammamia.member.query.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.query.api.dto.GetMammaMiaCountResponse;
import org.mammamia.store.query.domain.service.GetMammaMiaCountService;
import org.mammamia.store.query.domain.service.dto.GetMammaMiaCountOutput;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetMammaMiaCountExecutor {
    private final GetMammaMiaCountService getMammaMiaCountService;

    public GetMammaMiaCountResponse execute(Long memberId) {
        GetMammaMiaCountOutput output = getMammaMiaCountService.count(memberId);
        return GetMammaMiaCountResponse.of(output);
    }
}
