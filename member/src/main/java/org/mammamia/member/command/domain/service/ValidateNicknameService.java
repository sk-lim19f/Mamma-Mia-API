package org.mammamia.member.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.member.command.domain.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ValidateNicknameService {

    private static final int MIN_LENGTH = 2;
    private static final int MAX_LENGTH = 10;
    private static final String NICKNAME_PATTERN = "^[가-힣a-zA-Z0-9]+$";

    private final MemberRepository memberRepository;

    public void validate(String nickname) {
        if (nickname == null || nickname.length() < MIN_LENGTH) {
            throw new BadRequestException(ErrorCode.NICKNAME_MIN_LENGTH);
        }

        if (nickname.length() > MAX_LENGTH) {
            throw new BadRequestException(ErrorCode.NICKNAME_MAX_LENGTH);
        }

        if (!nickname.matches(NICKNAME_PATTERN)) {
            throw new BadRequestException(ErrorCode.NICKNAME_CHARACTER_RULE_VIOLATION);
        }

        if (memberRepository.existsByNickname(nickname)) {
            throw new BadRequestException(ErrorCode.NICKNAME_ALREADY_EXISTS);
        }
    }
}
