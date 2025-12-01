package test.mammamia.test.fixture;

import org.mammamia.store.command.domain.entity.Category;
import org.mammamia.store.command.domain.entity.Station;
import org.mammamia.store.command.domain.entity.Store;

import java.util.UUID;

public class StoreFixture {

    public static Store create(
        Category category,
        Station station,
        String status
    ) {
        return Store.of(
            UUID.randomUUID().toString().substring(0, 12),
            UUID.randomUUID().toString().substring(0, 12),
            37.7760,
            127.0900,
            category,
            station,
            status
        );
    }
}
