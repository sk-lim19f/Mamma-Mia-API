package test.mammamia.test.fixture;

import org.mammamia.store.command.domain.entity.Facility;
import org.mammamia.store.command.domain.type.FacilityCode;

import java.util.Arrays;
import java.util.List;

public class FacilityFixture {

    public static Facility create(FacilityCode code) {
        return Facility.of(code.getCode(), code.getName());
    }

    public static List<Facility> createAll() {
        return Arrays.stream(FacilityCode.values())
            .map(FacilityFixture::create)
            .toList();
    }
}
