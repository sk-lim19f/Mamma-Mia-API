package org.mammamia.common.util;

import java.time.*;

public final class RankingPeriodUtil {
    private static final ZoneId KST = ZoneId.of("Asia/Seoul");

    private RankingPeriodUtil() {
    }

    public static PeriodRange currentWeekKst() {
        return currentWeekKst(Clock.system(KST));
    }

    public static PeriodRange currentWeekKst(Clock clock) {
        LocalDate today = LocalDate.now(clock);
        LocalDate monday = today.with(DayOfWeek.MONDAY);
        LocalDate sunday = monday.plusDays(6);

        ZonedDateTime startInclusive = monday.atStartOfDay(KST);
        ZonedDateTime endExclusive = sunday.plusDays(1).atStartOfDay(KST);

        return new PeriodRange(monday, sunday, startInclusive, endExclusive);
    }

    public static PeriodRange currentMonthKst() {
        return currentMonthKst(Clock.system(KST));
    }

    public static PeriodRange currentMonthKst(Clock clock) {
        LocalDate today = LocalDate.now(clock);
        LocalDate firstDay = today.withDayOfMonth(1);
        LocalDate lastDay = today.withDayOfMonth(today.lengthOfMonth());

        ZonedDateTime startInclusive = firstDay.atStartOfDay(KST);
        ZonedDateTime endExclusive = lastDay.plusDays(1).atStartOfDay(KST);

        return new PeriodRange(firstDay, lastDay, startInclusive, endExclusive);
    }

    public static PeriodRange previousMonthKst() {
        return previousMonthKst(Clock.system(KST));
    }

    public static PeriodRange previousMonthKst(Clock clock) {
        LocalDate today = LocalDate.now(clock);
        LocalDate firstDayPrev = today.withDayOfMonth(1).minusMonths(1);
        LocalDate lastDayPrev = firstDayPrev.withDayOfMonth(firstDayPrev.lengthOfMonth());

        ZonedDateTime startInclusive = firstDayPrev.atStartOfDay(KST);
        ZonedDateTime endExclusive = lastDayPrev.plusDays(1).atStartOfDay(KST);

        return new PeriodRange(firstDayPrev, lastDayPrev, startInclusive, endExclusive);
    }
}
