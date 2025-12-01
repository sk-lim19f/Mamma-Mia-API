package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "store_image",
    indexes = @Index(name = "idx_store_image_store_sort", columnList = "store_id, sort_order"))
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyStoreImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_store_image_store"))
    private ReadOnlyStore readOnlyStore;

    @Column(nullable = false, columnDefinition = "text")
    private String imageUrl;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder = 1;

    public ReadOnlyStoreImage(ReadOnlyStore readOnlyStore, String imageUrl) {
        this.readOnlyStore = readOnlyStore;
        this.imageUrl = imageUrl;
    }
}
