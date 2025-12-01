package org.mammamia.member.command.domain.service;

import lombok.RequiredArgsConstructor;
import org.mammamia.common.config.S3Property;
import org.mammamia.common.exception.BadRequestException;
import org.mammamia.common.exception.type.ErrorCode;
import org.mammamia.common.util.FilePathResolver;
import org.mammamia.common.util.UploadFileUtil;
import org.mammamia.member.command.domain.entity.Member;
import org.mammamia.member.command.domain.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;
import java.util.UUID;

import static org.mammamia.common.util.ImageTypeClassifier.isImage;

@Service
@RequiredArgsConstructor
public class RegisterProfileImageService {

    private final UploadFileUtil uploadFileUtil;
    private final MemberRepository memberRepository;
    private final S3Property s3Property;

    public void update(Long memberId, MultipartFile imageFile) {
        String fileName = Objects.requireNonNull(imageFile.getOriginalFilename());
        if (!isImage(fileName)) {
            throw new BadRequestException(ErrorCode.INVALID_FILE_TYPE);
        }

        String uploadFileName = resolveFilePath() + "/" + UUID.randomUUID() + "." + fileName;
        String imageUrl = s3Property.cloudFrontBaseUrl() + "/" + uploadFileName;

        Member member = memberRepository.retrieveById(memberId);
        member.updateProfileImage(imageUrl);

        uploadFileUtil.upload(
            s3Property.profileImageBucket(),
            uploadFileName,
            imageFile
        );
    }

    private String resolveFilePath() {
        return "profile-image/" + FilePathResolver.resolve();
    }
}
