package org.mammamia.store.command.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.common.config.BaseEntity;
import org.mammamia.store.query.domain.type.DayOfWeek;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Table(name = "challenge_application_store")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChallengeApplicationStore extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "member_id", nullable = false)
    private Long memberId;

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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nearest_station_id", foreignKey = @ForeignKey(name = "fk_store_station"))
    private Station nearestStation;

    @Column(name = "total_like")
    private Integer totalLike = 0;

    @Column(nullable = false)
    private String status;

    @OneToMany(mappedBy = "challengeApplicationStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ChallengeApplicationStoreHour> hours = new ArrayList<>();

    @OneToMany(mappedBy = "challengeApplicationStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ChallengeApplicationStoreImage> images = new ArrayList<>();

    @OneToMany(mappedBy = "challengeApplicationStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ChallengeApplicationStoreMenu> storeMenus = new ArrayList<>();

    @OneToMany(mappedBy = "challengeApplicationStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ChallengeApplicationStoreFacility> facilities = new ArrayList<>();

    public ChallengeApplicationStore(Long memberId, String name, String comment, String address, Double latitude, Double longitude, Category category, Station nearestStation, Integer totalLike, String status) {
        this.memberId = memberId;
        this.name = name;
        this.comment = comment;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.category = category;
        this.nearestStation = nearestStation;
        this.totalLike = totalLike;
        this.status = status;
    }

    public ChallengeApplicationStoreHour addHour(
        DayOfWeek dayOfWeek,
        LocalTime openTime,
        LocalTime closeTime,
        LocalTime breakStart,
        LocalTime breakEnd,
        LocalTime lastOrder
    ) {
        ChallengeApplicationStoreHour hour = new ChallengeApplicationStoreHour(this, dayOfWeek, openTime, closeTime, breakStart, breakEnd, lastOrder);
        this.hours.add(hour);

        return hour;
    }

    public ChallengeApplicationStoreImage addImage(String imageUrl) {
        int nextOrder = this.images.size() + 1;
        ChallengeApplicationStoreImage image = new ChallengeApplicationStoreImage(this, imageUrl, nextOrder);
        this.images.add(image);

        return image;
    }

    public ChallengeApplicationStoreMenu addMenu(String name, Integer price, String imageUrl) {
        ChallengeApplicationStoreMenu storeMenu = new ChallengeApplicationStoreMenu(this, name, price, imageUrl);
        this.storeMenus.add(storeMenu);

        return storeMenu;
    }

    public ChallengeApplicationStoreFacility addFacility(Facility facility) {
        ChallengeApplicationStoreFacility storeFacility = new ChallengeApplicationStoreFacility(this, facility);
        this.facilities.add(storeFacility);

        return storeFacility;
    }

    public boolean isOwner(Long memberId) {
        return Objects.equals(this.memberId, memberId);
    }

    public void updateComment(String comment) {
        if (comment == null) return;
        this.comment = comment.isBlank() ? null : comment.trim();
    }

    public void clearHours() {
        this.hours.clear();
    }

    public void clearImages() {
        this.images.clear();
    }

    public void clearMenus() {
        this.storeMenus.clear();
    }

    public void clearFacilities() {
        this.facilities.clear();
    }
}
