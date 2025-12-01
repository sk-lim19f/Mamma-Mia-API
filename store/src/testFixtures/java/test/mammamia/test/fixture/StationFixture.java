package test.mammamia.test.fixture;

import org.mammamia.store.command.domain.entity.Station;

public class StationFixture {

    public static Station create() {
        return Station.of(
            "충무로",
            37.5560,
            126.9800
        );
    }
}
