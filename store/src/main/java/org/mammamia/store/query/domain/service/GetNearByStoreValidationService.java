package org.mammamia.store.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.store.query.domain.service.dto.GetNearByStoreInput;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetNearByStoreValidationService {
    public void validate(GetNearByStoreInput input) {
        validateMapCoordinates(input.minLatitude(), input.maxLatitude(), input.minLongitude(), input.maxLongitude());
        validateUserCoordinates(input.userLatitude(), input.userLongitude());
    }

    private void validateMapCoordinates(Double minLatitude, Double maxLatitude, Double minLongitude, Double maxLongitude) {
        if (minLatitude == null || maxLatitude == null || minLongitude == null || maxLongitude == null) {
            throw new BadRequestException(ErrorCode.MAP_BLANK_COORDINATES);
        }
    }

    private void validateUserCoordinates(Double userLatitude, Double userLongitude) {
        if (userLatitude == null || userLongitude == null) {
            throw new BadRequestException(ErrorCode.USER_BLANK_COORDINATES);
        }
    }
}
