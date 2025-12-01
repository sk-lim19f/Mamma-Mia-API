package org.mammamia.store.command.domain.entity;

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
public class Store extends BaseEntity {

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
    private Category category;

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
    private Station nearestStation;

    @Column(name = "total_like")
    private Integer totalLike = 0;

    @Column(nullable = false)
    private String status;

    private Store(String name, String address, Double latitude, Double longitude, Category category, Station nearestStation, String status) {
        this.name = name;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.category = category;
        this.nearestStation = nearestStation;
        this.status = status;
    }

    public static Store of(
        String name,
        String address,
        Double latitude,
        Double longitude,
        Category category,
        Station nearestStation,
        String status
    ) {
        return new Store(
            name,
            address,
            latitude,
            longitude,
            category,
            nearestStation,
            status
        );
    }

    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<StoreHour> hours = new ArrayList<>();

    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<StoreImage> images = new ArrayList<>();

    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<StoreMenu> storeMenus = new ArrayList<>();

    public StoreHour addHour(
        DayOfWeek dayOfWeek,
        LocalTime openTime,
        LocalTime closeTime,
        LocalTime breakStart,
        LocalTime breakEnd,
        LocalTime lastOrder
    ) {
        StoreHour hour = new StoreHour(this, dayOfWeek, openTime, closeTime, breakStart, breakEnd, lastOrder);
        this.hours.add(hour);
        return hour;
    }

    public StoreImage addImage(String imageUrl) {
        StoreImage image = new StoreImage(this, imageUrl);
        this.images.add(image);
        return image;
    }

    public void addMenu(String name, Integer price, String imageUrl) {
        StoreMenu storeMenu = new StoreMenu(this, name, price, imageUrl);
        this.storeMenus.add(storeMenu);
    }
}
