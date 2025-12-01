package org.mammamia.member.command.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.mammamia.common.config.BaseEntity;
import org.mammamia.member.command.domain.type.AgreementType;

@Getter
@Entity
@Table(
    name = "agreement",
    indexes = {
        @Index(name = "agreement_member_id_idx", columnList = "member_id")
    },
    uniqueConstraints = {
        @UniqueConstraint(
            name = "agreement_member_id_type_key",
            columnNames = {"member_id", "type"}
        )
    }
)
@AllArgsConstructor
public class Agreement extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Convert(converter = AgreementType.EntityEnumConverter.class)
    @Column(name = "type", nullable = false, length = 50)
    private AgreementType type;

    @Column(name = "is_agreed", nullable = false)
    private boolean isAgreed;

    protected Agreement() {
    }

    private Agreement(Member member, AgreementType type, boolean isAgreed) {
        this.member = member;
        this.type = type;
        this.isAgreed = isAgreed;
    }

    public static Agreement createAgreed(Member member, AgreementType type) {
        return new Agreement(member, type, true);
    }

    public static Agreement createNotAgreed(Member member, AgreementType type) {
        return new Agreement(member, type, false);
    }

    public boolean isAgreed() {
        return isAgreed;
    }

    public void agree() {
        this.isAgreed = true;
    }

    public void disagree() {
        this.isAgreed = false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Agreement that)) return false;
        return id != null && id.equals(that.id);
    }

    @Override
    public int hashCode() {
        return 31;
    }
}
