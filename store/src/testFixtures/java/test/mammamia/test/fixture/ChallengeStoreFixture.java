package test.mammamia.test.fixture;

import org.mammamia.store.command.api.dto.RegisterChallengeStoreRequest;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreRequest.RegisterChallengeStoreRequestBusinessHour;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreRequest.RegisterChallengeStoreRequestFacility;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreRequest.RegisterChallengeStoreRequestMenu;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.util.Arrays;
import java.util.List;

import static java.util.UUID.randomUUID;
import static java.util.concurrent.ThreadLocalRandom.current;

public class ChallengeStoreFixture {

    public static RegisterChallengeStoreRequest createRegisterChallengeStoreRequest(
        String category
    ) {
        return new RegisterChallengeStoreRequest(
            randomUUID().toString().substring(0, 12),
            randomUUID().toString().substring(0, 12),
            category,
            randomUUID().toString().substring(0, 12),
            37.7760,
            127.0900,
            createRegisterChallengeStoreRequestMenu(),
            createRegisterChallengeStoreRequestFacility(),
            createRegisterChallengeStoreRequestBusinessHour()
        );
    }

    private static List<RegisterChallengeStoreRequestMenu> createRegisterChallengeStoreRequestMenu() {
        return List.of(
            new RegisterChallengeStoreRequestMenu(
                randomUUID().toString().substring(0, 12),
                current().nextInt(1000, 100000)
            )
        );
    }

    private static RegisterChallengeStoreRequestFacility createRegisterChallengeStoreRequestFacility() {
        return new RegisterChallengeStoreRequestFacility(
            current().nextBoolean(),
            current().nextBoolean(),
            current().nextBoolean(),
            current().nextBoolean(),
            current().nextBoolean(),
            current().nextBoolean()
        );
    }

    private static List<RegisterChallengeStoreRequestBusinessHour> createRegisterChallengeStoreRequestBusinessHour() {
        return Arrays.stream(DayOfWeek.values())
            .map(day -> {
                String[] modes = {"CLOSED", "OPEN_24H", "OPEN_RANGE"};
                String mode = modes[current().nextInt(modes.length)];

                boolean hasBreak = current().nextBoolean();
                boolean closesNextDay = current().nextBoolean();

                String openTime = null;
                String closeTime = null;
                String breakStart = null;
                String breakEnd = null;
                String lastOrder = null;

                if ("OPEN_RANGE".equals(mode)) {
                    int openHour = current().nextInt(6, 15);
                    int closeHour = current().nextInt(18, 23);
                    int loHour = current().nextInt(16, 23);

                    openTime = String.format("%02d:%02d", openHour, current().nextBoolean() ? 0 : 23);
                    closeTime = String.format("%02d:%02d", closeHour, current().nextBoolean() ? 0 : 23);
                    lastOrder = String.format("%02d:%02d", loHour, current().nextBoolean() ? 0 : 23);
                }

                if (hasBreak && "OPEN_RANGE".equals(mode)) {
                    int bsHour = current().nextInt(14, 18);
                    int beHour = current().nextInt(15, 19);

                    breakStart = String.format("%02d:%02d", bsHour, current().nextBoolean() ? 0 : 23);
                    breakEnd = String.format("%02d:%02d", beHour, current().nextBoolean() ? 0 : 23);
                }

                return new RegisterChallengeStoreRequestBusinessHour(
                    day,
                    mode,
                    hasBreak,
                    openTime,
                    closeTime,
                    closesNextDay,
                    breakStart,
                    breakEnd,
                    lastOrder
                );
            })
            .toList();
    }
}
