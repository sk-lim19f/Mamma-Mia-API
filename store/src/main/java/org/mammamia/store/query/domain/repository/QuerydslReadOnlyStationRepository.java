package org.mammamia.store.query.domain.repository;

public interface QuerydslReadOnlyStationRepository {

    Double findDistanceUserToStation(Long stationId, double userLatitude, double userLongitude);

    Double findDistanceStationToStore(Long stationId, Long storeId);

    Double findDistanceStationToReviewStore(Long stationId, Long reviewStoreId);
}
