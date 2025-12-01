package test.mammamia.test.factory;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.entity.Station;
import org.mammamia.store.command.domain.repository.StationRepository;
import org.springframework.stereotype.Component;
import test.mammamia.test.fixture.StationFixture;

@Component
@RequiredArgsConstructor
public class StationFactory {

    private final StationRepository stationRepository;

    public Station get() {
        return stationRepository.save(StationFixture.create());
    }
}
