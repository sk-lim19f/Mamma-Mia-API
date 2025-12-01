package org.mammamia.store.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import static org.mammamia.common.util.ImageTypeClassifier.isImage;

@Service
@RequiredArgsConstructor
public class ChallengeStoreImageValidator {

    public void validateImages(List<MultipartFile> images) {
        if (images == null || images.isEmpty()) return;
        images.forEach(this::validateImage);
    }

    private void validateImage(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException(ErrorCode.FILE_NOT_ATTACHED);
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null || fileName.isBlank()) {
            throw new BadRequestException(ErrorCode.FILE_NOT_ATTACHED);
        }

        if (!isImage(fileName)) {
            throw new BadRequestException(ErrorCode.INVALID_FILE_TYPE);
        }
    }
}
