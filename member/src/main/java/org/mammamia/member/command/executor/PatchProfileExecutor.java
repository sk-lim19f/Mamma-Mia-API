package org.mammamia.member.command.executor;

import lombok.RequiredArgsConstructor;
import org.mammamia.member.command.api.dto.PatchProfileRequest;
import org.mammamia.member.command.domain.service.RegisterNicknameService;
import org.mammamia.member.command.domain.service.RegisterProfileImageService;
import org.mammamia.member.command.domain.service.ValidateNicknameService;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
@RequiredArgsConstructor
public class PatchProfileExecutor {
    private final RegisterProfileImageService registerProfileImageService;
    private final RegisterNicknameService registerNicknameService;
    private final ValidateNicknameService validateNicknameService;

    public void execute(Long memberId, MultipartFile imageFile, PatchProfileRequest request) {
        if (imageFile != null) {
            registerProfileImageService.update(memberId, imageFile);
        }

        if (request.nickname() != null) {
            validateNicknameService.validate(request.nickname());
            registerNicknameService.update(memberId, request.nickname());
        }
    }
}
