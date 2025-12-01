package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.type.StoreStatus;
import org.mammamia.store.query.domain.repository.ReadOnlyStoreLikeRepository;
import org.mammamia.store.query.domain.service.dto.GetMammaMiaCountOutput;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetMammaMiaCountService {

    private final ReadOnlyStoreLikeRepository readOnlyStoreLikeRepository;

    public GetMammaMiaCountOutput count(Long memberId) {
        return new GetMammaMiaCountOutput(
            mammaMiaCount(memberId),
            cheerUpCount(memberId)
        );
    }

    private Integer mammaMiaCount(Long memberId) {
        return Optional.ofNullable(
            readOnlyStoreLikeRepository.countByMemberIdAndLikeType(memberId, StoreStatus.NORMAL.getLikeType())
        ).orElse(0);
    }

    private Integer cheerUpCount(Long memberId) {
        return Optional.ofNullable(
            readOnlyStoreLikeRepository.countByMemberIdAndLikeType(memberId, StoreStatus.CHALLENGE.getLikeType())
        ).orElse(0);
    }
}
