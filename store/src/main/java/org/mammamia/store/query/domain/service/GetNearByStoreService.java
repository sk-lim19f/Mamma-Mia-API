package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.query.domain.repository.QuerydslReadOnlyStoreRepository;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreInput;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreOutput;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreOutputs;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.mammamia.common.util.PageSizeNormalizerUtil.normalize;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class GetNearByStoreService {

    private final GetNearByStoreValidationService getNearByStoreValidationService;
    private final QuerydslReadOnlyStoreRepository querydslReadOnlyStoreRepository;

    public GetNearByStoreOutputs get(GetNearByStoreInput input) {
        getNearByStoreValidationService.validate(input);

        int pageSize = normalize(input.size());
        int limit = pageSize + 1;

        double minLat = Math.min(input.minLatitude(), input.maxLatitude());
        double maxLat = Math.max(input.minLatitude(), input.maxLatitude());
        double minLng = Math.min(input.minLongitude(), input.maxLongitude());
        double maxLng = Math.max(input.minLongitude(), input.maxLongitude());

        List<GetNearByStoreOutput> items = queryNearByStores(
            input,
            minLat,
            maxLat,
            minLng,
            maxLng,
            limit
        );
        return new GetNearByStoreOutputs(items, pageSize);
    }

    private List<GetNearByStoreOutput> queryNearByStores(
        GetNearByStoreInput input,
        double minLat,
        double maxLat,
        double minLng,
        double maxLng,
        int limitSize
    ) {
        return querydslReadOnlyStoreRepository.findByDistanceWithinBounds(
            input,
            minLat,
            maxLat,
            minLng,
            maxLng,
            limitSize
        );
    }
}
