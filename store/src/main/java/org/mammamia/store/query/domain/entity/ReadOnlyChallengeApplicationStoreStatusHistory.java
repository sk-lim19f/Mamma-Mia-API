package org.mammamia.store.query.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.mammamia.common.config.BaseEntity;
import org.mammamia.store.command.domain.type.ChallengeStoreApplicationStatus;

@Getter
@Entity
@Table(name = "challenge_application_store_status_history")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ReadOnlyChallengeApplicationStoreStatusHistory extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "challenge_application_store_id", nullable = false,
        foreignKey = @ForeignKey(name = "fk_challenge_status_store"))
    private ReadOnlyChallengeApplicationStore readOnlyChallengeApplicationStore;

    @Column(nullable = false, length = 30)
    private String status;

    @Column(nullable = false, length = 200)
    private String reason;

    @Column(name = "updated_by", length = 50)
    private String updatedBy;

    public ReadOnlyChallengeApplicationStoreStatusHistory(
        ReadOnlyChallengeApplicationStore readOnlyChallengeApplicationStore,
        String status,
        String reason,
        String updatedBy
    ) {
        this.readOnlyChallengeApplicationStore = readOnlyChallengeApplicationStore;
        this.status = status;
        this.reason = reason;
        this.updatedBy = updatedBy;
    }

    public static ReadOnlyChallengeApplicationStoreStatusHistory pending(
        ReadOnlyChallengeApplicationStore store, String updatedBy
    ) {
        return new ReadOnlyChallengeApplicationStoreStatusHistory(
            store,
            ChallengeStoreApplicationStatus.PENDING.getCode(),
            "신규 등록",
            updatedBy
        );
    }
}
