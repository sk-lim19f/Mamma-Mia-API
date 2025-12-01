package org.mammamia.store.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.store.command.api.dto.PatchChallengeStoreRequest;
import org.mammamia.store.command.domain.service.PatchChallengeStoreService;
import org.mammamia.store.command.domain.service.PatchChallengeStoreValidator;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Component
@RequiredArgsConstructor
public class PatchChallengeStoreExecutor {

    private final PatchChallengeStoreValidator patchChallengeStoreValidator;
    private final PatchChallengeStoreService patchChallengeStoreService;

    public void execute(
        Long memberId,
        PatchChallengeStoreRequest request,
        List<MultipartFile> storeImages,
        List<MultipartFile> menuImages
    ) {
        patchChallengeStoreValidator.validate(
            request.toInput(),
            storeImages,
            menuImages
        );

        patchChallengeStoreService.patch(
            memberId,
            request.toInput(),
            storeImages,
            menuImages
        );
    }
}
