package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.NotFoundException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.common.util.PeriodRange;
import org.mammamia.store.command.domain.repository.StoreLikeRepository;
import org.mammamia.store.command.domain.type.FacilityCode;
import org.mammamia.store.query.domain.entity.*;
import org.mammamia.store.query.domain.repository.*;
import org.mammamia.store.query.domain.service.dto.GetStoreDetailOutput;
import org.mammamia.store.query.domain.service.dto.GetStoreDetailOutput.*;
import org.mammamia.store.query.domain.type.RankType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;

import static org.mammamia.common.util.RankingPeriodUtil.currentMonthKst;
import static org.mammamia.common.util.RankingPeriodUtil.currentWeekKst;
import static org.mammamia.store.query.domain.service.dto.GetStoreDetailOutput.GetStoreDetailOutputBusinessHour.of;
import static org.mammamia.store.query.domain.type.RankType.MONTHLY;
import static org.mammamia.store.query.domain.type.RankType.WEEKLY;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetStoreDetailStoreService {

    private final ReadOnlyStoreRepository readOnlyStoreRepository;
    private final ReadOnlyStoreImageRepository readOnlyStoreImageRepository;
    private final ReadOnlyStoreHourRepository readOnlyStoreHourRepository;
    private final ReadOnlyStoreMenuRepository readOnlyStoreMenuRepository;
    private final ReadOnlyRankingSnapshotRepository readOnlyRankingSnapshotRepository;
    private final QuerydslReadOnlyStoreFacilityRepository querydslReadOnlyStoreFacilityRepository;
    private final QuerydslReadOnlyStoreHourRepository querydslReadOnlyStoreHourRepository;
    private final QuerydslReadOnlyStationRepository querydslReadOnlyStationRepository;
    private final StoreLikeRepository storeLikeRepository;

    public GetStoreDetailOutput get(Long storeId) {
        ReadOnlyStore readOnlyStore = readOnlyStoreRepository.findWithCategoryById(storeId)
            .orElseThrow(() -> new NotFoundException(ErrorCode.STORE_NOT_FOUND));

        List<ReadOnlyStoreImage> images = readOnlyStoreImageRepository.findByReadOnlyStoreId(storeId);
        List<ReadOnlyStoreHour> hours = readOnlyStoreHourRepository.findByReadOnlyStoreId(storeId);
        List<ReadOnlyStoreMenu> menus = readOnlyStoreMenuRepository.findByReadOnlyStoreId(storeId);

        PeriodRange week = currentWeekKst();
        PeriodRange month = currentMonthKst();

        Set<FacilityCode> facilityCodes = querydslReadOnlyStoreFacilityRepository.findFacilityCodesByStoreId(storeId);

        final boolean isStoreOpen = querydslReadOnlyStoreHourRepository.isStoreOpen(readOnlyStore.getId());

        Integer weeklyRank = getRankForPeriod(storeId, WEEKLY, week.startDate(), week.endDate());
        Integer monthlyRank = getRankForPeriod(storeId, MONTHLY, month.startDate(), month.endDate());

        return GetStoreDetailOutput.of(
            readOnlyStore.getId(),
            readOnlyStore.getStatus(),
            readOnlyStore.getName(),
            readOnlyStore.getComment(),
            readOnlyStore.getReadOnlyCategory().getName(),
            readOnlyStore.getAddress(),
            readOnlyStore.getLatitude(),
            readOnlyStore.getLongitude(),
            images.stream().map(ReadOnlyStoreImage::getImageUrl).toList(),
            hours.stream()
                .map(readOnlyStoreHour -> of(readOnlyStoreHour, !isStoreOpen))
                .toList(),
            GetStoreDetailOutputFacility.of(facilityCodes),
            readOnlyStore.getPriceRange(),
            GetStoreDetailOutputLike.of(
                storeLikeRepository.countByStoreId(storeId),
                storeLikeRepository.countByStoreIdAndCreatedAtBetween(
                    storeId,
                    week.startDate().atStartOfDay(),
                    week.endDate().atTime(LocalTime.MAX)
                ),
                storeLikeRepository.countByStoreIdAndCreatedAtBetween(
                    storeId,
                    month.startDate().atStartOfDay(),
                    month.endDate().atTime(LocalTime.MAX))
            ),
            menus.stream().map(GetStoreDetailOutputMenu::of).toList(),
            GetStoreDetailOutputStationDistance.of(
                readOnlyStore.getNearestReadOnlyStation().getName(),
                querydslReadOnlyStationRepository.findDistanceStationToStore(
                    readOnlyStore.getNearestReadOnlyStation().getId(),
                    readOnlyStore.getId()
                )
            ),
            GetStoreDetailOutputRanking.of(weeklyRank, monthlyRank)
        );
    }

    private Integer getRankForPeriod(
        Long storeId,
        RankType type,
        LocalDate start,
        LocalDate end
    ) {
        return readOnlyRankingSnapshotRepository
            .findByStoreIdAndTypeAndPeriodStartAndPeriodEnd(storeId, type, start, end)
            .map(ReadOnlyRankingSnapshot::getRank)
            .orElse(null);
    }
}
