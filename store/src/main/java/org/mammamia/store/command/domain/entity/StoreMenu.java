package org.mammamia.store.command.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.common.config.BaseEntity;

@Getter
@Table(name = "menu")
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StoreMenu extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_menu_store"))
    private Store store;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private Integer price;

    @Column(nullable = false, columnDefinition = "text")
    private String imageUrl;

    public StoreMenu(Store store, String name, Integer price, String imageUrl) {
        this.store = store;
        this.name = name;
        this.price = price;
        this.imageUrl = imageUrl;
    }
}
