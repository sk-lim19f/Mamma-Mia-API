package test.mammamia.test.factory;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.domain.entity.Facility;
import org.mammamia.store.command.domain.repository.FacilityRepository;
import org.springframework.stereotype.Component;
import test.mammamia.test.fixture.FacilityFixture;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FacilityFactory {

    private final FacilityRepository facilityRepository;

    public List<Facility> get() {
        return facilityRepository.saveAll(FacilityFixture.createAll());
    }
}
