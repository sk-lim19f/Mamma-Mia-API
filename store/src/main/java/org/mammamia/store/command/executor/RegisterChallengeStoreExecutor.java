package org.mammamia.store.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreRequest;
import org.mammamia.store.command.api.dto.RegisterChallengeStoreResponse;
import org.mammamia.store.command.domain.service.RegisterChallengeStoreService;
import org.mammamia.store.command.domain.service.RegisterChallengeStoreValidator;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreOutput;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
@RequiredArgsConstructor
public class RegisterChallengeStoreExecutor {

    private final RegisterChallengeStoreValidator registerChallengeStoreValidator;
    private final RegisterChallengeStoreService registerChallengeStoreService;

    public RegisterChallengeStoreResponse execute(
        Long memberId,
        RegisterChallengeStoreRequest request,
        List<MultipartFile> storeImages,
        List<MultipartFile> menuImages
    ) {
        registerChallengeStoreValidator.validate(request.toInput(), storeImages, menuImages);
        RegisterChallengeStoreOutput output = registerChallengeStoreService.register(memberId, request.toInput(), storeImages, menuImages);
        return RegisterChallengeStoreResponse.from(output);
    }
}
