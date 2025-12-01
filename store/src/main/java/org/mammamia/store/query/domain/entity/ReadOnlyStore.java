package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.common.config.BaseEntity;
import org.mammamia.store.query.domain.type.DayOfWeek;
import org.mammamia.store.query.domain.type.PriceRange;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Table(name = "store")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyStore extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(columnDefinition = "text")
    private String comment;

    @Column(nullable = false, length = 200, columnDefinition = "text")
    private String address;

    private Double latitude;
    private Double longitude;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_category"))
    private ReadOnlyCategory readOnlyCategory;

    @Column(name = "price_range")
    @Convert(converter = PriceRange.EntityEnumConverter.class)
    private PriceRange priceRange;

    @Column(nullable = false)
    private boolean parking = false;

    @Column(nullable = false)
    private boolean takeout = false;

    @Column(nullable = false)
    private boolean delivery = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nearest_station_id", foreignKey = @ForeignKey(name = "fk_store_station"))
    private ReadOnlyStation nearestReadOnlyStation;

    @Column(name = "total_like")
    private Integer totalLike = 0;

    @Column(nullable = false)
    private String status;

    public ReadOnlyStore(String name, String address, Double latitude, Double longitude, ReadOnlyCategory readOnlyCategory, PriceRange priceRange, boolean parking, boolean takeout, boolean delivery, ReadOnlyStation nearestReadOnlyStation, Integer totalLike, String status) {
        this.name = name;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.readOnlyCategory = readOnlyCategory;
        this.priceRange = priceRange;
        this.parking = parking;
        this.takeout = takeout;
        this.delivery = delivery;
        this.nearestReadOnlyStation = nearestReadOnlyStation;
        this.totalLike = totalLike;
        this.status = status;
    }

    @OneToMany(mappedBy = "readOnlyStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ReadOnlyStoreHour> hours = new ArrayList<>();

    @OneToMany(mappedBy = "readOnlyStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ReadOnlyStoreImage> images = new ArrayList<>();

    @OneToMany(mappedBy = "readOnlyStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ReadOnlyStoreMenu> readOnlyStoreMenus = new ArrayList<>();

    public ReadOnlyStoreHour addHour(
        DayOfWeek dayOfWeek,
        LocalTime openTime,
        LocalTime closeTime,
        LocalTime breakStart,
        LocalTime breakEnd,
        LocalTime lastOrder
    ) {
        ReadOnlyStoreHour hour = new ReadOnlyStoreHour(this, dayOfWeek, openTime, closeTime, breakStart, breakEnd, lastOrder);
        this.hours.add(hour);
        return hour;
    }

    public ReadOnlyStoreImage addImage(String imageUrl) {
        ReadOnlyStoreImage image = new ReadOnlyStoreImage(this, imageUrl);
        this.images.add(image);
        return image;
    }

    public void addMenu(String name, Integer price, String imageUrl) {
        ReadOnlyStoreMenu readOnlyStoreMenu = new ReadOnlyStoreMenu(
            this,
            name,
            price,
            imageUrl
        );
        this.readOnlyStoreMenus.add(readOnlyStoreMenu);
    }
}
