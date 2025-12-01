package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.time.LocalTime;

@Getter
@Table(name = "store_hour")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyStoreHour {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_hour_store"))
    private ReadOnlyStore readOnlyStore;

    @Column(name = "day_of_week", nullable = false)
    @Convert(converter = DayOfWeek.EntityEnumConverter.class)
    private DayOfWeek dayOfWeek;

    private LocalTime openTime;
    private LocalTime closeTime;
    private LocalTime breakStart;
    private LocalTime breakEnd;
    private LocalTime lastOrder;

    public ReadOnlyStoreHour(ReadOnlyStore readOnlyStore, DayOfWeek dayOfWeek, LocalTime openTime, LocalTime closeTime, LocalTime breakStart, LocalTime breakEnd, LocalTime lastOrder) {
        this.readOnlyStore = readOnlyStore;
        this.dayOfWeek = dayOfWeek;
        this.openTime = openTime;
        this.closeTime = closeTime;
        this.breakStart = breakStart;
        this.breakEnd = breakEnd;
        this.lastOrder = lastOrder;
    }
}
