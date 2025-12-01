package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.NotFoundException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.store.command.domain.type.FacilityCode;
import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStore;
import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStoreHour;
import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStoreImage;
import org.mammamia.store.query.domain.entity.ReadOnlyChallengeApplicationStoreMenu;
import org.mammamia.store.query.domain.repository.QuerydslReadOnlyChallengeApplicationStoreFacilityRepository;
import org.mammamia.store.query.domain.repository.QuerydslReadOnlyChallengeApplicationStoreHourRepository;
import org.mammamia.store.query.domain.repository.QuerydslReadOnlyStationRepository;
import org.mammamia.store.query.domain.repository.ReadOnlyChallengeApplicationStoreRepository;
import org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput;
import org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput.GetUnderReviewChallengeStoreDetailOutputBusinessHour;
import org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput.GetUnderReviewChallengeStoreDetailOutputStation;
import org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput.GetUnderReviewChallengeStoreDetailOutputFacility;
import org.mammamia.store.query.domain.service.dto.GetUnderReviewChallengeStoreDetailOutput.GetUnderReviewChallengeStoreDetailOutputMenu;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetUnderReviewChallengeStoreDetailService {

    private final ReadOnlyChallengeApplicationStoreRepository readOnlyChallengeApplicationStoreRepository;
    private final QuerydslReadOnlyChallengeApplicationStoreFacilityRepository querydslReadOnlyChallengeApplicationStoreFacilityRepository;
    private final QuerydslReadOnlyChallengeApplicationStoreHourRepository querydslReadOnlyChallengeApplicationStoreHourRepository;
    private final QuerydslReadOnlyStationRepository querydslReadOnlyStationRepository;

    public GetUnderReviewChallengeStoreDetailOutput get(Long memberId, Long reviewStoreId) {
        ReadOnlyChallengeApplicationStore readOnlyChallengeApplicationStore = readOnlyChallengeApplicationStoreRepository.findByIdAndMemberId(reviewStoreId, memberId)
            .orElseThrow(() -> new NotFoundException(ErrorCode.STORE_NOT_FOUND));

        List<ReadOnlyChallengeApplicationStoreImage> storeImages = readOnlyChallengeApplicationStore.getImages();
        List<ReadOnlyChallengeApplicationStoreHour> storeHours = readOnlyChallengeApplicationStore.getHours();
        List<ReadOnlyChallengeApplicationStoreMenu> storeMenus = readOnlyChallengeApplicationStore.getStoreMenus();

        Set<FacilityCode> facilityCodes = querydslReadOnlyChallengeApplicationStoreFacilityRepository.findFacilityCodesByReviewStoreId(reviewStoreId);

        final boolean isStoreOpen = querydslReadOnlyChallengeApplicationStoreHourRepository.isChallengeApplicationStoreOpen(reviewStoreId);

        return GetUnderReviewChallengeStoreDetailOutput.of(
            readOnlyChallengeApplicationStore.getId(),
            readOnlyChallengeApplicationStore.getLatestApplicationStatus(),
            readOnlyChallengeApplicationStore.getName(),
            readOnlyChallengeApplicationStore.getComment(),
            readOnlyChallengeApplicationStore.getReadOnlyCategory().getName(),
            readOnlyChallengeApplicationStore.getAddress(),
            readOnlyChallengeApplicationStore.getLatitude(),
            readOnlyChallengeApplicationStore.getLongitude(),
            storeImages.stream().map(ReadOnlyChallengeApplicationStoreImage::getImageUrl).toList(),
            storeHours.stream()
                .map(readOnlyChallengeApplicationStoreHour -> GetUnderReviewChallengeStoreDetailOutputBusinessHour.of(readOnlyChallengeApplicationStoreHour, !isStoreOpen))
                .toList(),
            GetUnderReviewChallengeStoreDetailOutputFacility.of(facilityCodes),
            storeMenus.stream().map(GetUnderReviewChallengeStoreDetailOutputMenu::of).toList(),
            GetUnderReviewChallengeStoreDetailOutputStation.of(
                readOnlyChallengeApplicationStore.getReadOnlyNearestStation().getName(),
                querydslReadOnlyStationRepository.findDistanceStationToReviewStore(
                    readOnlyChallengeApplicationStore.getReadOnlyNearestStation().getId(),
                    readOnlyChallengeApplicationStore.getId()
                )
            )
        );
    }
}
