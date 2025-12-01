package org.mammamia.store.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.store.command.domain.service.dto.PatchChallengeStoreInput;
import org.mammamia.store.command.domain.service.dto.PatchChallengeStoreInput.PatchChallengeStoreInputMenu;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatchChallengeStoreValidator {

    private final ChallengeStoreImageValidator imageValidator;

    public void validate(
        PatchChallengeStoreInput input,
        List<MultipartFile> storeImages,
        List<MultipartFile> menuImages
    ) {
        if (input.storeId() == null) {
            throw new BadRequestException(ErrorCode.INVALID_INPUT_VALUE);
        }

        validateMenus(input, menuImages);

        imageValidator.validateImages(storeImages);
        imageValidator.validateImages(menuImages);
    }

    private void validateMenus(PatchChallengeStoreInput input, List<MultipartFile> menuImages) {
        List<PatchChallengeStoreInputMenu> menus = input.patchChallengeStoreInputMenus();

        if (menus == null || menus.isEmpty()) {
            return;
        }

        if (menuImages == null || menuImages.size() != menus.size()) {
            throw new BadRequestException(ErrorCode.INVALID_MENU_IMAGE_COUNT);
        }

        menus.stream()
            .filter(it ->
                it == null
                    || it.name().isBlank()
                    || it.price() == null
                    || it.price() <= 0
            )
            .findAny()
            .ifPresent(it -> {
                throw new BadRequestException(ErrorCode.INVALID_INPUT_VALUE);
            });
    }
}
