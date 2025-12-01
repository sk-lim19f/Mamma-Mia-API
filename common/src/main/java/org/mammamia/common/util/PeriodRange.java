package org.mammamia.common.util;

import java.time.LocalDate;
import java.time.ZonedDateTime;

public record PeriodRange(
    LocalDate startDate,
    LocalDate endDate,
    ZonedDateTime startDateTime,
    ZonedDateTime endDateTime
) {
}
