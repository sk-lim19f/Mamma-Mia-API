package org.mammamia.member.command.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@Table(name = "nickname_adjective")
@Entity
@AllArgsConstructor
public class NicknameAdjective {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "word", nullable = false, length = 20, unique = true)
    private String word;

    protected NicknameAdjective() {
    }
}
