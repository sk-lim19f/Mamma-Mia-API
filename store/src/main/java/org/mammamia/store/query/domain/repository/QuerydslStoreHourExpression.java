package org.mammamia.store.query.domain.repository;

import com.querydsl.core.types.dsl.BooleanExpression;
import org.mammamia.store.query.domain.entity.QReadOnlyChallengeApplicationStore;
import org.mammamia.store.query.domain.entity.QReadOnlyChallengeApplicationStoreHour;
import org.mammamia.store.query.domain.entity.QReadOnlyStore;
import org.mammamia.store.query.domain.entity.QReadOnlyStoreHour;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.time.LocalDate;
import java.time.LocalTime;

import static com.querydsl.jpa.JPAExpressions.selectOne;

public class QuerydslStoreHourExpression {

    public static BooleanExpression isOpen(
        QReadOnlyStore store,
        QReadOnlyStoreHour storeHour
    ) {
        DayOfWeek today = DayOfWeek.valueOf(LocalDate.now().getDayOfWeek().name());
        LocalTime now = LocalTime.now();

        BooleanExpression notInBreak = storeHour.breakStart.isNull()
            .or(storeHour.breakEnd.isNull())
            .or(storeHour.breakStart.gt(now))
            .or(storeHour.breakEnd.loe(now));

        BooleanExpression normalOpen = storeHour.openTime.loe(now)
            .and(storeHour.closeTime.gt(now))
            .and(storeHour.closeTime.gt(storeHour.openTime));

        BooleanExpression overnightOpen = storeHour.closeTime.lt(storeHour.openTime)
            .and(storeHour.openTime.loe(now).or(storeHour.closeTime.gt(now)));

        BooleanExpression openNow = (normalOpen.or(overnightOpen)).and(notInBreak);

        return selectOne()
            .from(storeHour)
            .where(
                storeHour.readOnlyStore.eq(store),
                storeHour.dayOfWeek.eq(today),
                openNow
            )
            .exists();
    }

    public static BooleanExpression isOpen(
        QReadOnlyChallengeApplicationStore store,
        QReadOnlyChallengeApplicationStoreHour storeHour
    ) {
        DayOfWeek today = DayOfWeek.valueOf(LocalDate.now().getDayOfWeek().name());
        LocalTime now = LocalTime.now();

        BooleanExpression notInBreak = storeHour.breakStart.isNull()
            .or(storeHour.breakEnd.isNull())
            .or(storeHour.breakStart.gt(now))
            .or(storeHour.breakEnd.loe(now));

        BooleanExpression normalOpen = storeHour.openTime.loe(now)
            .and(storeHour.closeTime.gt(now))
            .and(storeHour.closeTime.gt(storeHour.openTime));

        BooleanExpression overnightOpen = storeHour.closeTime.lt(storeHour.openTime)
            .and(storeHour.openTime.loe(now).or(storeHour.closeTime.gt(now)));

        BooleanExpression openNow = (normalOpen.or(overnightOpen)).and(notInBreak);

        return selectOne()
            .from(storeHour)
            .where(
                storeHour.readOnlyChallengeApplicationStore.eq(store),
                storeHour.dayOfWeek.eq(today),
                openNow
            )
            .exists();
    }
}
