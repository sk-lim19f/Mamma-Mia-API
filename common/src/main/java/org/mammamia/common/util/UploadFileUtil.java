package org.mammamia.common.util;

import org.springframework.web.multipart.MultipartFile;

public interface UploadFileUtil {
    void upload(String bucketName, String uploadFileName, MultipartFile multipartFile);

    void delete(String bucketName, String uploadFileName);
}
