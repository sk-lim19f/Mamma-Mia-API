package org.mammamia.store.command.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "station", indexes = {
    @Index(name = "ux_station_name", columnList = "name", unique = true)
})
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Station {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false, unique = true)
    private String name;

    private Double latitude;
    private Double longitude;

    private Station(String name, Double latitude, Double longitude) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public static Station of(
        String name,
        Double latitude,
        Double longitude
    ) {
        return new Station(
            name,
            latitude,
            longitude
        );
    }
}
