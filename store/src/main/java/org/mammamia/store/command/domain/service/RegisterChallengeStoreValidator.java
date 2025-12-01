package org.mammamia.store.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.store.command.domain.service.dto.RegisterChallengeStoreInput;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RegisterChallengeStoreValidator {

    private final ChallengeStoreImageValidator imageValidator;

    public void validate(
        RegisterChallengeStoreInput input,
        List<MultipartFile> storeImages,
        List<MultipartFile> menuImages
    ) {
        validateBasicFields(input);
        imageValidator.validateImages(storeImages);
        imageValidator.validateImages(menuImages);
    }

    private void validateBasicFields(RegisterChallengeStoreInput input) {
        if (input.name().isBlank() || input.address().isBlank() || input.category().isBlank()) {
            throw new BadRequestException(ErrorCode.INVALID_INPUT_VALUE);
        }

        if (input.latitude() < -90 || input.latitude() > 90
            || input.longitude() < -180 || input.longitude() > 180) {
            throw new BadRequestException(ErrorCode.INVALID_INPUT_COORDINATES_VALUE);
        }

        if (input.registerChallengeStoreInputMenus() == null
            || input.registerChallengeStoreInputMenus().isEmpty()) {
            throw new BadRequestException(ErrorCode.INVALID_INPUT_VALUE);
        }

        boolean invalidMenu = input.registerChallengeStoreInputMenus().stream()
            .anyMatch(it ->
                it == null
                    || it.name().isBlank()
                    || it.price() == null
                    || it.price() <= 0
            );

        if (invalidMenu) {
            throw new BadRequestException(ErrorCode.INVALID_INPUT_VALUE);
        }

        if (input.facilities() == null) {
            throw new BadRequestException(ErrorCode.INVALID_INPUT_VALUE);
        }

        if (input.registerChallengeStoreInputBusinessHours() == null) {
            throw new BadRequestException(ErrorCode.INVALID_INPUT_VALUE);
        }
    }
}
