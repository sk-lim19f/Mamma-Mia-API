package test.mammamia.test.factory;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreRequest;
import org.springframework.stereotype.Component;
import test.mammamia.test.fixture.ChallengeStoreFixture;

@Component
@RequiredArgsConstructor
public class ChallengeStoreFactory {

    private final CategoryFactory categoryFactory;
    private final StationFactory stationFactory;
    private final FacilityFactory facilityFactory;

    public RegisterChallengeStoreRequest getRequest() {
        stationFactory.get();
        facilityFactory.get();

        return ChallengeStoreFixture.createRegisterChallengeStoreRequest(
            categoryFactory.get().getName()
        );
    }
}
