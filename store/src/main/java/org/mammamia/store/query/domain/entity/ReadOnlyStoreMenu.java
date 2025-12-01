package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.common.config.BaseEntity;

@Getter
@Table(name = "menu")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyStoreMenu extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_menu_store"))
    private ReadOnlyStore readOnlyStore;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private Integer price;

    @Column(columnDefinition = "text")
    private String imageUrl;

    public ReadOnlyStoreMenu(ReadOnlyStore readOnlyStore, String name, Integer price, String imageUrl) {
        this.readOnlyStore = readOnlyStore;
        this.name = name;
        this.price = price;
        this.imageUrl = imageUrl;
    }
}
