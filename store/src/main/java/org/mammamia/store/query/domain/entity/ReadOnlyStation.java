package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Entity
@Table(name = "station", indexes = {
    @Index(name = "ux_station_name", columnList = "name", unique = true)
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyStation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false, unique = true)
    private String name;

    private Double latitude;
    private Double longitude;

    public ReadOnlyStation(String name, Double latitude, Double longitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
