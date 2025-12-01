package org.mammamia.member.command.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.mammamia.common.config.BaseEntity;
import org.mammamia.member.command.domain.type.AgreementType;
import org.mammamia.member.command.domain.type.MemberStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
@Table(name = "member")
@Entity
@AllArgsConstructor
public class Member extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "member_id", nullable = false, length = 20, unique = true)
    private String memberId;

    @Column(name = "nickname", nullable = false, length = 20, unique = true)
    private String nickname;

    @Column(columnDefinition = "text")
    private String imageUrl;

    @Column(name = "social_id", nullable = false, length = 255, unique = true)
    private String socialId;

    @Column(name = "social_type", nullable = false, length = 20)
    private String socialType;

    @Column(name = "status", nullable = false, length = 20)
    @Convert(converter = MemberStatus.EntityEnumConverter.class)
    private MemberStatus status = MemberStatus.ACTIVE;

    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Agreement> agreements = new ArrayList<>();

    public void agreeByType(AgreementType type) {
        Agreement existing = agreements.stream()
            .filter(it -> it.getType() == type)
            .findFirst()
            .orElse(null);

        if (existing != null) {
            if (!existing.isAgreed()) existing.agree();
            return;
        }
        agreements.add(Agreement.createAgreed(this, type));
    }

    public void disagreeByType(AgreementType type) {
        Agreement existing = agreements.stream()
            .filter(it -> it.getType() == type)
            .findFirst()
            .orElse(null);
    }

    protected Member() {
    }

    private Member(String memberId, String nickname, String imageUrl, String socialId, String socialType) {
        this.memberId = memberId;
        this.nickname = nickname;
        this.imageUrl = imageUrl;
        this.socialId = socialId;
        this.socialType = socialType;
    }

    public static Member of(String memberId, String nickname, String imageUrl, String socialId, String socialType) {
        return new Member(memberId, nickname, imageUrl, socialId, socialType);
    }

    public void updateNickname(String nickname) {
        this.nickname = nickname;
    }

    public void updateProfileImage(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void deactivate() {
        this.status = MemberStatus.INACTIVE;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return Objects.equals(id, member.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
