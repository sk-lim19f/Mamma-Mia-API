package test.mammamia.test.factory;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.entity.Store;
import org.mammamia.store.command.domain.repository.StoreRepository;
import org.mammamia.store.command.domain.type.StoreStatus;
import org.springframework.stereotype.Component;
import test.mammamia.test.fixture.StoreFixture;

@Component
@RequiredArgsConstructor
public class StoreFactory {

    private final StoreRepository storeRepository;
    private final CategoryFactory categoryFactory;
    private final StationFactory stationFactory;

    public Store get(StoreStatus status) {
        Store store = StoreFixture.create(
            categoryFactory.get(),
            stationFactory.get(),
            status.getStatus()
        );

        return storeRepository.save(store);
    }
}
