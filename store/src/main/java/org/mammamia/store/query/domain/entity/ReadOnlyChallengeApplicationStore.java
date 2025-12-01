package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.common.config.BaseEntity;

import java.util.ArrayList;
import java.util.List;

@Getter
@Table(name = "challenge_application_store")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyChallengeApplicationStore extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "member_id", nullable = false)
    private Long memberId;

    @Column(nullable = false, length = 200)
    private String name;

    @OneToMany(mappedBy = "readOnlyChallengeApplicationStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ReadOnlyChallengeApplicationStoreHour> hours = new ArrayList<>();

    @Column(nullable = false, length = 200, columnDefinition = "text")
    private String address;

    private Double latitude;
    private Double longitude;

    @OneToMany(mappedBy = "readOnlyChallengeApplicationStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ReadOnlyChallengeApplicationStoreImage> images = new ArrayList<>();
    @OneToMany(mappedBy = "readOnlyChallengeApplicationStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ReadOnlyChallengeApplicationStoreMenu> storeMenus = new ArrayList<>();

    @Column(name = "total_like")
    private Integer totalLike = 0;

    @OneToMany(mappedBy = "readOnlyChallengeApplicationStore", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<ReadOnlyChallengeApplicationStoreFacility> facilities = new ArrayList<>();
    @OneToMany(mappedBy = "readOnlyChallengeApplicationStore", fetch = FetchType.LAZY)
    @OrderBy("createdAt DESC, id DESC")
    private final List<ReadOnlyChallengeApplicationStoreStatusHistory> applicationStatusHistories = new ArrayList<>();
    @Column(columnDefinition = "text")
    private String comment;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_category"))
    private ReadOnlyCategory readOnlyCategory;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nearest_station_id", foreignKey = @ForeignKey(name = "fk_store_station"))
    private ReadOnlyStation readOnlyNearestStation;
    @Column(nullable = false)

    private String status;

    public String getLatestApplicationStatus() {
        if (applicationStatusHistories.isEmpty()) {
            return null;
        }
        return applicationStatusHistories.getFirst().getStatus();
    }
}
