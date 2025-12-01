package org.mammamia.store.command.domain.type;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;

import java.util.Arrays;

import static org.mammamia.common.exception.type.ErrorCode.INVALID_STORE_STATUS;

@Getter
@RequiredArgsConstructor
public enum StoreStatus {

    NORMAL("NORMAL", "MAMMA_MIA"),
    CHALLENGE("CHALLENGE", "CHEER_UP");

    private final String status;
    private final String likeType;

    public static StoreStatus fromStatus(String statusValue) {
        return Arrays.stream(values())
            .filter(e -> e.getStatus().equals(statusValue))
            .findFirst()
            .orElseThrow(() -> new BadRequestException(INVALID_STORE_STATUS));
    }

    public static String toLikeType(String statusValue) {
        return fromStatus(statusValue).getLikeType();
    }
}
