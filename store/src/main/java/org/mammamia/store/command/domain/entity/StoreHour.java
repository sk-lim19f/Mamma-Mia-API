package org.mammamia.store.command.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.time.LocalTime;

@Getter
@Table(name = "store_hour")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StoreHour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_hour_store"))
    private Store store;

    @Column(name = "day_of_week", nullable = false)
    @Convert(converter = DayOfWeek.EntityEnumConverter.class)
    private DayOfWeek dayOfWeek;

    private LocalTime openTime;
    private LocalTime closeTime;
    private LocalTime breakStart;
    private LocalTime breakEnd;
    private LocalTime lastOrder;

    public StoreHour(Store store, DayOfWeek dayOfWeek, LocalTime openTime, LocalTime closeTime, LocalTime breakStart, LocalTime breakEnd, LocalTime lastOrder) {
        this.store = store;
        this.dayOfWeek = dayOfWeek;
        this.openTime = openTime;
        this.closeTime = closeTime;
        this.breakStart = breakStart;
        this.breakEnd = breakEnd;
        this.lastOrder = lastOrder;
    }
}
