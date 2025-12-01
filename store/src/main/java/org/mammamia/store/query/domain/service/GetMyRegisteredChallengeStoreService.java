package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStore;
import org.mammamia.store.query.domain.repository.ReadOnlyChallengeApplicationStoreRepository;
import org.mammamia.store.query.domain.service.dto.GetMyRegisteredChallengeStoreOutput;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetMyRegisteredChallengeStoreService {

    private final ReadOnlyChallengeApplicationStoreRepository readOnlyChallengeApplicationStoreRepository;

    public List<GetMyRegisteredChallengeStoreOutput> list(Long memberId) {
        List<ReadOnlyChallengeApplicationStore> stores = readOnlyChallengeApplicationStoreRepository.findByMemberId(memberId);

        return stores.stream()
            .map(it -> GetMyRegisteredChallengeStoreOutput.of(
                it.getId(),
                it.getName(),
                it.getLatestApplicationStatus(),
                it.getReadOnlyCategory().getName(),
                it.getImages().getFirst().getImageUrl()
            ))
            .toList();
    }
}
