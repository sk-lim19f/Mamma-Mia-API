package org.mammamia.common.util;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.io.InputStream;

@Component
@Profile("!test")
@RequiredArgsConstructor
public class AwsS3UploadFileUtil implements UploadFileUtil {
    private final S3Client s3Client;

    @Override
    public void upload(String bucketName, String uploadFileName, MultipartFile multipartFile) {
        try {
            FileMimeTypeValidationUtil.validate(multipartFile.getInputStream());

            String contentType = FileMimeTypeResolver.getMimeType(uploadFileName);

            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(uploadFileName)
                .contentType(contentType)
                .contentLength(multipartFile.getSize())
                .build();

            try (InputStream inputStream = multipartFile.getInputStream()) {
                s3Client.putObject(putObjectRequest, RequestBody.fromInputStream(inputStream, multipartFile.getSize()));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to Upload File to S3", e);
        }
    }

    @Override
    public void delete(String bucketName, String uploadFileName) {
        DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
            .bucket(bucketName)
            .key(uploadFileName)
            .build();

        s3Client.deleteObject(deleteObjectRequest);
    }
}
