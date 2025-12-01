package org.mammamia.store.command.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.time.LocalTime;

@Getter
@Table(name = "challenge_application_store_hour")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChallengeApplicationStoreHour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "challenge_application_store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_challenge_application_store_hour_store"))
    private ChallengeApplicationStore challengeApplicationStore;

    @Column(name = "day_of_week", nullable = false)
    @Convert(converter = DayOfWeek.EntityEnumConverter.class)
    private DayOfWeek dayOfWeek;

    private LocalTime openTime;
    private LocalTime closeTime;
    private LocalTime breakStart;
    private LocalTime breakEnd;
    private LocalTime lastOrder;

    public ChallengeApplicationStoreHour(ChallengeApplicationStore challengeApplicationStore, DayOfWeek dayOfWeek, LocalTime openTime, LocalTime closeTime, LocalTime breakStart, LocalTime breakEnd, LocalTime lastOrder) {
        this.challengeApplicationStore = challengeApplicationStore;
        this.dayOfWeek = dayOfWeek;
        this.openTime = openTime;
        this.closeTime = closeTime;
        this.breakStart = breakStart;
        this.breakEnd = breakEnd;
        this.lastOrder = lastOrder;
    }
}
