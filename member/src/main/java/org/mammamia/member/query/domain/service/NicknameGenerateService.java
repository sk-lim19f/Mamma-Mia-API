package org.mammamia.member.query.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.query.domain.repository.NicknameAdjectiveRepository;
import org.mammamia.member.query.domain.repository.NicknameNounRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NicknameGenerateService {

    private final NicknameAdjectiveRepository nicknameAdjectiveRepository;
    private final NicknameNounRepository nicknameNounRepository;

    public static String compose(String adjective, String noun) {
        return adjective + noun;
    }

    public String generate() {
        String adjective = pickRandomAdjective();
        String noun = pickRandomNoun();

        return compose(adjective, noun);
    }

    private String pickRandomAdjective() {
        return nicknameAdjectiveRepository.findRandomWord();
    }

    private String pickRandomNoun() {
        return nicknameNounRepository.findRandomWord();
    }
}
